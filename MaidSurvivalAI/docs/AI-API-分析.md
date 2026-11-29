# 车万女仆 1.5.3 AI 接口分析（MaidSurvivalAI 前置调研）

本文记录在实现「自主生存」之前，对车万女仆（Touhou Little Maid, 以下简称 TLM）1.5.3 提供的 AI 能力的分析结论。
所有结论均来自对 TLM 1.5.3 jar 的反编译源码与 `javap` 校验，未做任何猜测。

## 1. 调研方法

1. ForgeGradle 会把依赖 jar 重映射为 official 映射，产物位于：
   `~/.gradle/caches/forge_gradle/deobf_dependencies/blank/touhou_little_maid/1.5.3_mapped_official_1.20.1/`
2. 使用 CFR 0.152 反编译该 jar，得到 1817 个 `.java` 文件，方法名与 Minecraft 1.20.1 official 映射一致（例如 `maid.getBrain()`、`MemoryModuleType.WALK_TARGET`）。
3. 关键类再用 `javap` 复核签名，确认可访问性（public / protected / default）。

## 2. 结论速览

| 能力 | TLM 1.5.3 是否已提供 | 使用的接口 |
| --- | --- | --- |
| AI 工具注册 | 已提供 | `ILittleMaid#registerAITool(ToolRegister)` → `ToolRegister#register(ITool)` |
| AI 工具调用 | 已提供 | `ITool#onCall` / `onCallAsync`，由 `LLMCallback` 调度，最多 16 轮工具调用 |
| 外部 AI 服务接入 | 已提供 | `LLMClient`、`LLMSite`、`LLMApiType`、OpenAI 兼容站点等（女仆 AI 聊天面板中配置） |
| 自然语言指令处理 | 已提供 | 女仆 AI 聊天 + 工具调用，工具结果写回对话 |
| 游戏上下文注入 | 已提供 | `ILittleMaid#registerAIMaidContext(GameContextRegister)` → `IMaidContext` |
| 自定义 Brain 行为 | 已提供 | `IMaidTask#createBrainTasks`、`IExtraMaidBrain`、`ExtraMaidBrainManager` |
| 自定义持久化状态 | 已提供 | `ILittleMaid#registerTaskData(TaskDataRegister)` → `TaskDataKey<T>` |

**因此本项目不实现自己的 LLM 层、不实现自己的寻路与农场逻辑，只做「目标决策 + 行为编排 + 少量补充行为」。**

## 3. 关键接口细节

### 3.1 ILittleMaid（`com.github.tartaricacid.touhoulittlemaid.api.ILittleMaid`）

本项目用到的 5 个扩展点：

```java
void addMaidTask(TaskManager manager);
void registerTaskData(TaskDataRegister register);
void registerAITool(ToolRegister register);          // @ApiStatus.AvailableSince("1.5.1")
void registerAIMaidContext(GameContextRegister register);
void addExtraMaidBrain(ExtraMaidBrainManager manager); // 本项目未使用
```

注册顺序由 TLM 的 `CommonSetup#modApiInit` 统一驱动：`ToolRegister.init()`、`GameContextRegister.init()`、`TaskDataRegister.init()` 都会遍历所有 `@LittleMaidExtension` 实例。

### 3.2 IMaidTask / IAttackTask

- `IMaidTask#createBrainTasks(EntityMaid)` 返回 `List<Pair<Integer, BehaviorControl<? super EntityMaid>>>`，数字是优先级（**数字越小优先级越高**），会被并入 `Activity.WORK`。
- `IMaidTask` 默认值：`isEnable=true`、`enableLookAndRandomWalk=true`、`enablePanic=true`、`enableEating=true`，因此吃饭、恐慌由 TLM 自动处理。
- `IAttackTask` 额外要求：`isWeapon(EntityMaid, ItemStack)`。默认 `canAttack` 会排除盔甲架、玩家、有主人的驯服动物、名字以 `MaidNoAttack` 开头的实体以及 TLM 配置的忽略列表。

### 3.3 可复用的行为原语（`entity/ai/brain/task/`）

| 类 | 作用 |
| --- | --- |
| `MaidMoveToPredicateBlockTask` | 在限制区域内螺旋搜索满足谓词的方块，并寻路过去（设置 `WALK_TARGET` 与 `InitEntities.TARGET_POS`） |
| `MaidArriveAtBlockTask` | 到达 `TARGET_POS` 后执行 `BiConsumer<EntityMaid, BlockPos>` 并清理记忆 |
| `MaidMeleeAttack` / `MaidUseShieldTask` | 近战与举盾 |
| `MaidCheckRateTask` | 检查节流基类（默认 20 tick，可 `setMaxCheckRate`） |
| `MaidRunOne` | 按条件启用一组行为 |
| `MaidFarmMoveTask` / `MaidFarmPlantTask` | 农场搜索与种植（需要 `IFarmTask`，代价较高，本项目未采用） |

行为基类 `Behavior` 的 `tryStart` 会在 `start` 后设置 `endTimestamp`，默认持续时间 60 tick；因此即使搜索条件不满足，也不会永久占用某个优先级槽位。

### 3.4 Brain 记忆与传感器

`MaidBrain#getMemoryTypes()` 注册了 `PATH`、`DOORS_TO_CLOSE`、`LOOK_TARGET`、`NEAREST_HOSTILE`、`HURT_BY`、`HURT_BY_ENTITY`、`CANT_REACH_WALK_TARGET_SINCE`、`WALK_TARGET`、`ATTACK_TARGET`、`ATTACK_COOLING_DOWN`、`InitEntities.TARGET_POS`、`InitEntities.MAID_EDIBLE_BLOCK_ACTION`，外加各 `IExtraMaidBrain` 的额外记忆。
经 `javap` 校验，`Brain#setMemory` 内部使用 `computeIfAbsent`，**未注册的记忆类型也能读写**，但为了语义一致，本项目只使用上述已注册记忆。

传感器：
- `MaidNearestLivingEntitySensor` → `NEAREST_LIVING_ENTITIES`、`NEAREST_VISIBLE_LIVING_ENTITIES`
- `MaidHostilesSensor` → 仅苦力怕（8 格）写入 `NEAREST_HOSTILE`
- `SensorType.HURT_BY`、`MaidPickupEntitiesSensor`

注意：`NEAREST_HOSTILE` 只识别苦力怕，所以本项目的「附近威胁」判断改为直接查询 `Monster` 实体并使用 `EntityMaid#canAttack` 过滤，语义与原版攻击列表一致。

### 3.5 AI 工具

```java
public interface ITool<T> {
    String id();
    String summary(EntityMaid maid);
    Parameter parameters(ObjectParameter root, EntityMaid maid);
    Codec<T> codec();
    LLMCallback onCall(String toolId, T args, LLMCallback callback);
    default CompletableFuture<LLMCallback> onCallAsync(String toolId, T args, LLMCallback callback, LLMClient client);
}
```

- 参数描述使用 `ObjectParameter.create().addProperties(name, param[, required])`，`StringParameter#addEnumValues` 会变成 JSON Schema 的 `enum`。
- `LLMCallback#addToolResult(result, toolId)` 把结果写回对话，单轮最多 16 次工具调用。
- 参数非法时使用 `ITool.invalidParam(name, allowedValues, reason)` 生成统一的错误提示。

### 3.6 AI 上下文

```java
void registerCategory(String categoryId, String categorySummary, boolean promptContext);
void registerContext(String categoryId, IMaidContext context); // key 重复会抛异常
```

- `promptContext = true`：内容会直接拼进系统提示词。
- `promptContext = false`：可通过内置工具 `query_game_context` 按需查询。

### 3.7 持久化数据

`TaskDataKey<T>` + `TaskDataRegister#register(ResourceLocation, Codec<T>)`，写盘走 `EntityMaid#setData`，需要同步到客户端时用 `setAndSyncData`。

## 4. 架构决策

```
MaidSurvivalTask (IAttackTask)
├─ 优先级 3  MaidSurvivalRetreatTask       低血量脱离战斗、向远离威胁的可达点移动
├─ 优先级 5  StartAttacking / StopAttackingIfTargetInvalid / SetWalkTarget... / MaidMeleeAttack / MaidUseShieldTask
├─ 优先级 6  MaidSurvivalStrategyTask      每 40 tick 维护目标，按配置轮换并自动换工具
├─ 优先级 7  MaidSurvivalCraftTask         缺少目标所需工具时：装备 → 合成 → 切入补给目标
├─ 优先级 8  MaidMoveToPredicateBlockTask(原木) + 优先级 9 MaidArriveAtBlockTask → harvestTree
├─ 优先级 10 MaidMoveToPredicateBlockTask(矿石) + 优先级 11 MaidArriveAtBlockTask → harvestVein
├─ 优先级 12 MaidMoveToPredicateBlockTask(石头/深板岩，仅补给时) + 优先级 13 → harvestStone
├─ 优先级 14 MaidMoveToPredicateBlockTask(作物/耕地) + 优先级 15 MaidArriveAtBlockTask → harvestCrop
└─ 优先级 16 MaidSurvivalExploreTask       在限制区域内随机探索
```

- 目标状态（`SurvivalGoal` + `forced` + `startedAt`）存在 `TaskDataKey` 中，重进存档不丢失。
- 所有移动都要求 `maid.isWithinRestriction(pos)`，因此女仆不会跑出家园/工作范围。
- 破坏方块统一走 `EntityMaid#dropResourcesToMaidInv`（tool 感知掉落，直接进背包），不产生地面掉落物。
- 与 LLM 的接口：`query_survival_status`（查询状态）、`set_survival_goal`（设置/恢复目标）、两个上下文分类（`survival_status`、`survival_threat`）。

## 4.5 到达任务只能有一个（采矿修复记录）

审查采矿链路时发现一个结构性缺陷：`MaidArriveAtBlockTask` 的启动条件只有「`TARGET_POS` 存在」＋到达 2 格内，而它的 `start()` **无论回调是否真的处理了目标，都会 `eraseMemory(TARGET_POS)` 与 `eraseMemory(WALK_TARGET)`**。

原本每个目标各挂一个到达任务（9 砍树 / 11 挖矿 / 13 采石 / 15 农场），于是优先级最高的砍树到达任务会在矿石目标上先触发，`harvestTree()` 发现不是原木直接返回，但目标记忆已经被清空 → 挖矿/采石/种田的到达任务永远拿不到目标，表现为「走到矿边停一下又走回来」死循环。农场卡住也部分源于此。

修复：删除四个原版到达任务，改为单个 `MaidSurvivalArriveTask`，在同一处按目标方块类型分发到 `harvestTree` / `harvestVein` / `harvestStone` / `harvestCrop`。这样目标只在其真正被处理时清除，且不存在优先级互相吞噬。

同时加固的采矿细节：

| 隐患 | 处理 |
|---|---|
| 镐在中途耐久耗尽，后续矿石用空手 `destroyBlock` 破坏且无掉落 | `breakBlock()` 先判 `tool.isCorrectToolForDrops(state)`，不满足就跳过该方块 |
| 采石用 `instanceof PickaxeItem` 判定，模组镐/工具能力物品不认 | 改为 `itemStack.isCorrectToolForDrops(stoneState)`，与矿石搜索口径一致 |
| 矿脉 BFS 顺着矿脉挖进岩浆，或把掉落物烧掉 | BFS 入队前跳过 `Blocks.LAVA`，并在开始前检查 `maid.isInLava()` |
| 保护区/领地插件禁止破坏时，会无限锁定同一方块 | 搜索谓词加 `maid.canDestroyBlock(pos)`，不可破坏的方块不进入候选 |
## 4.6 手动复位入口（潜行右键）

`set_survival_goal(auto)` 只能通过 LLM 工具调用触发，没配站点时无法复位，因此补了一个本地入口：`com.maidsurvivalai.event.MaidInteractHandler` 监听车万女仆的 `InteractMaidEvent`（Forge 总线，`@Cancelable`）。

- 触发条件：服务端、`player.isShiftKeyDown()`、主手物品为空、女仆当前任务为 `MaidSurvivalTask`。
- 复位内容：`forced=false`、`goal=IDLE`、`startedAt=0`、清空 `pendingGoal/pendingTool`，然后同步 TaskData 并清除 `WALK_TARGET` 与 `InitEntities.TARGET_POS`，让策略任务立刻重新挑目标。
- 取消事件即可阻止原版 GUI 打开（TLM 的 `EntityMaid#mobInteract` 里 `MinecraftForge.EVENT_BUS.post(event)` 为真就直接返回 SUCCESS）。
- 其它交互（手持物品、驯服、非本任务）直接放行，保持原版行为。
## 5. 自制工具（self provisioning）设计

需求：目标需要斧/镐/锄，但手上和背包里都没有时，女仆要能自己采集材料或使用背包里的材料把工具造出来，而不是站着不动。

### 5.1 决策入口

`MaidSurvivalCraftTask`（优先级 7，每 20 tick 检查一次）是唯一入口，决策链如下：

```
provisionTarget(maid)                      // 目标需要的工具；无武器且有威胁时回退到剑
  ├─ null                → 什么都不做
  ├─ evaluate == READY   → TaskEquipUtil 把工具从背包换到主手（不进入补给）
  ├─ evaluate == CRAFTABLE → ToolCrafting#tryCraft，成功后恢复原目标
  ├─ evaluate == NEED_WOOD / NEED_STONE → 写入 pendingGoal + pendingTool，切到 SurvivalGoal.GATHER
  └─ evaluate == BLOCKED → 放弃，避免死循环
```

`SurvivalGoal.GATHER` 是内部目标：不参与 `pickNextGoal` 轮换、AI 工具枚举值里被过滤掉、策略任务不会因为「目标到期」把它切走；补给有 2×`goalDurationTicks` 的超时保护。

### 5.2 材料与配方计算

`ToolCrafting` 不打开任何合成界面，直接按原版配方形状模拟 3x3 合成：

| 步骤 | 计算方式 |
| --- | --- |
| 木板 | `plankUnits = 木板数 + 原木数 × 4`；原木→木板通过 `RecipeManager#getAllRecipesFor(RecipeType.CRAFTING)` 反查单材料 `ShapelessRecipe`，结果需在 `ItemTags.PLANKS` 中（因此支持模组木材） |
| 木棍 | 2 木板 → 4 木棍（`ensureSticks`） |
| 工作台 | 附近 5 格内已有工作台则免；否则 4 木板合成 1 个工作台，`EntityMaid#placeItemBlock` 放下后手动 `extractItem(slot, 1)` 扣数量（TLM 的放置不会消耗物品） |
| 材料等级 | 钻石 ≥ 需求 → 钻石；铁锭 → 铁；`ItemTags.STONE_TOOL_MATERIALS`（圆石等）→ 石；否则木 |
| 成品 | `ItemHandlerHelper#insertItemStacked(getAvailableInv(false))` 放进背包，再由 `TaskEquipUtil` 装备 |

### 5.3 采集闭环

`NEED_WOOD` → 砍树行为在 `GATHER` 目标下放宽为「不需要斧」：直接徒手破坏原木（`MaidSurvivalHarvest#harvestTree`，走 `level.destroyBlock`，掉落照常进背包）。
`NEED_STONE` → 采石行为（优先级 12/13）只在 `GATHER + needsStone + 手持镐` 时启用，BFS 采集 `STONE` / `DEEPSLATE` 最多 8 格，攒够 3 个圆石后合成石制工具。

完整链路：徒手原木 → 木板 → 木棍 → 工作台 → 木镐 → 圆石 → 石镐/石斧/石锄，材料够时可直接跳级（背包里有铁锭/钻石会用更高等级）。

### 5.4 采挖与升级的两个守卫

- 挖矿谓词额外要求 `maid.getMainHandItem().isCorrectToolForDrops(state)`，木镐不会去挖铁矿、金矿、红石矿、钻石矿、绿宝石矿，否则方块被破坏却不掉落任何物品。
- `ToolCrafting.stoneReachable()`：木镐升级石镐前先确认背包里已有 3 个 `ItemTags.STONE_TOOL_MATERIALS`，或 `blockPosition()` 周围 (-8,-6,-8)~(8,2,8) 内存在石头/深板岩；否则保持木镐继续工作，不会为了升级而在没有石头的地方反复搜索。

### 5.5 工具升级（材料驱动）

`ToolCrafting#wantsUpgrade()` 决定「手里已经有工具时要不要换一档」，两条独立路径：

1. 木镐 → 石镐（挖矿守卫）：`stoneUpgradeWanted()`，条件为镐族、当前档位 `< TIER_STONE`、`mineOres` 开启、`stoneReachable()`（背包有 3 个圆石类材料，或周围 (-8,-6,-8)~(8,2,8) 内有石头/深板岩）。木镐挖铁矿等不掉落，这一档升级总是值得。
2. 石镐 → 铁镐 / 铁镐 → 钻石镐（材料驱动）：受 `[crafting] upgradePickaxe` 控制，条件是 `chooseTier()` 找到的最优档位严格高于 `bestTier()`（当前拥有的最高档），即背包里已经躺着 3 个铁锭或 3 个钻石。升级走同一条合成路径：`ensurePlanks` → `ensureTable` → `ensureSticks` → `consumeMaterial(tier)`，成品直接换到主手，旧镐回背包。

一个容易漏掉的细节：`evaluate()` 返回 `READY` 时（例如玩家手动把铁镐塞进背包而主手仍是木镐），`tryCraft()` 现在调用 `equipBest()` 而不是 `SurvivalLogic.ensureTool()`。`ensureTool()` 只判断「主手是否属于该工具族」，木镐也满足 `ItemTags.PICKAXES`，会把铁镐永远留在背包里；`equipBest()` 改成按档位取最高那件并换手。

材料都从背包真实扣除：`consumeMaterial()` 按档位取 `Items.DIAMOND` / `Items.IRON_INGOT` / `ItemTags.STONE_TOOL_MATERIALS` / `ItemTags.PLANKS`。没有熔炉逻辑，所以铁锭必须由玩家提供或来自战利品——她不会自己把铁矿石烧成锭。

非镐子工具（斧、锄、铲、剑）没有材料驱动升级分支：`wantsUpgrade()` 的第二个判断只对 `SurvivalTool.PICKAXE` 生效。但 `equipBest()` 对所有工具族生效，因此玩家塞给她一把钻石斧，她也会把斧头换成那一把。
### 5.6 农场行为的目标判定

`SurvivalLogic.isFarmTarget()` 接受三类方块：成熟作物、上方可替换的耕地（需背包里有种子）、以及「锄头 + 种子都在手上」时可开垦的泥土/草方块/砂土/缠根泥土。到达后统一交给 `MaidSurvivalHarvest#harvestCrop()`：成熟作物用锄头破坏（掉落进背包），耕地走 `plantSeed()`，裸露土壤走 `tillAndPlant()`——用 `BlockState#getToolModifiedState(context, ToolActions.HOE_TILL, false)` 模拟锄头开垦（`UseOnContext` 的玩家参数为 `null`，因为女仆不是 `Player`），扣 1 点耐久后立即播种。

### 5.7 为什么不用 `IFarmTask`

`IFarmTask` 需要同时实现整套 `IMaidTask` 接口（图标、声音、GUI、条件描述等十多个方法）才能被 `TaskManager` 接受，而 `MaidFarmMoveTask`/`MaidFarmPlantTask` 的构造器要求传入 `IFarmTask`。为复用它们必须新增一个「任务」，代价远大于直接复用 `MaidMoveToPredicateBlockTask` + `MaidArriveAtBlockTask`。因此作物收获改为在 `MaidSurvivalHarvest#harvestCrop` 中直接实现（成熟作物收获并重置年龄、空耕地补种），行为原语仍然复用 TLM 的移动/到达实现。

## 6. 阶梯井采矿（被指挥时才启用）

需求来源：玩家明确下达「挖矿」指令时，如果工作范围里没有露天的矿，女仆应当自己往地下挖阶梯井找矿；而自主轮换（非强制）时不应挖井，找不到矿就原地等待。

实现：`survival/task/MaidSurvivalDigShaftTask.java`（`extends MaidCheckRateTask`，`setMaxCheckRate(20)`，注册在 `Pair.of(17, ...)`）。

### 6.1 为什么不能只依赖原版矿石搜索

`EntityMaid#isWithinRestriction(BlockPos)` 的实现是 `getRestrictCenter().distSqr((Vec3i) pos) < radius²`，即**三维**距离。而 `MaidMoveToBlockTask#searchForDestination()` 的候选格筛选里包含 `maid.isWithinRestriction(pos)`，所以一旦竖井挖得比限制半径更深，普通「搜索露天矿石」的行为就再也找不到这些矿。因此竖井任务必须在新空间暴露出来的同一 tick 内自己把矿采掉（`mineExposedOres()` 对挖开两格的 6 邻域调用 `MaidSurvivalHarvest#harvestVein`），而不是指望原版搜索。

### 6.2 启用条件（精确门控）

`checkExtraStartConditions` 必须全部满足：

1. 父类节流通过（`MaidCheckRateTask` 每 20~40 tick 放行一次）；
2. `enabled`、`mineOres`、`mineShafts` 三个配置都开；
3. **`goalIs(maid, SurvivalGoal.ORE)` 且 `state(maid).isForced()`** —— 只有玩家指挥时才挖，自动轮换即使轮到 `ore` 也不挖；
4. 不在岩浆/水里、不在骑乘、不在睡觉；
5. `y > minBuildHeight + 2`；
6. 主手（或背包里）有一把镐（`SurvivalLogic.ensurePickaxe`）。

### 6.3 每步的几何与安全检查

一次激活挖「台阶」而不是「竖直井」：

- `feet = maid.blockPosition()`，`ahead = feet.relative(dir)`，`step = ahead.below()`，`floor = step.below()`；
- `canOpen(ahead)` 与 `canOpen(step)`：空气直接放行；岩浆/水/基岩拒绝；`getDestroySpeed(level, pos) < 0`（不可破坏方块）拒绝；否则要求 `maid.canDestroyBlock(pos)`；
- `floor` 必须 `isFaceSturdy(level, floor, Direction.UP)` —— 否则下面是洞穴，她会掉进去；
- 两格流体状态必须为空，且 `hasLavaAround()` 检查 6 邻域没有岩浆；
- 破两格后校验确实变成空气，再采掉暴露的矿，最后 `setMemory(WALK_TARGET, new WalkTarget(Vec3.atBottomCenterOf(step), 0.55F, 0))` 让她走进台阶。

不挖 1x1 直井的原因：女仆没有爬梯子的能力，直井下去就上不来，且会持续掉落伤害。

### 6.4 方向轮换与失败处理

`start()` 会对 `direction` 依次尝试 4 个水平方向（每次失败就 `getClockWise()` 转向）：

- 某个方向连续挖成 `SHAFT_DEPTH`（默认 24）步后换向；
- 4 个方向都不安全 → `SurvivalLogic.log(maid, "no safe direction left to dig a mining shaft")` 后停手，不会卡住优先级槽位（`canStillUse()` 返回 false，行为在第一个 tick 结束）。

### 6.5 与原版到达任务的关系

`MaidSurvivalArriveTask`（唯一的分发式到达任务）只处理「搜索行为设置过 `TARGET_POS`」的情况：砍树/挖矿/采石/农场。阶梯井不走 `TARGET_POS`，而是自己写 `WALK_TARGET`，因此两者不冲突——竖井只在 `WALK_TARGET` 为空（说明她确实无事可走）时启动。
### 6.6 身边有矿时直接挖（避开行为竞争）

矿石搜索（`MaidMoveToPredicateBlockTask`）的节流是 120 tick，而阶梯井的节流是 20 tick；在她刚挖完一处矿、`TARGET_POS` / `WALK_TARGET` 被清空的那个瞬间，阶梯井有概率先抢到这一 tick，导致「矿就在旁边却先挖了一步台阶」。为避免这种竞争，`checkExtraStartConditions` 里增加了一道守卫 `oreNearby(level, maid)`：

- 扫描以她为中心 11×7×11（水平半径 5、垂直 ±3）的方块；
- 只接受 `Tags.Blocks.ORES`、当前主手 `isCorrectToolForDrops`、`maid.canDestroyBlock` 且 `maid.canPathReach` 为真的矿石；
- 只要存在这样一个「本来就能直接挖」的矿，本 tick 就不开挖，把机会让给优先级更靠前的矿石搜索与到达任务。

这样，阶梯井只在「附近确实没有她够得着的矿」时才启动；`canPathReach` 只对附近真正的矿石方块调用，开销可接受（守卫在 20 tick 节流后才执行一次）。
## 7. AI 工具路由：别让 switch_work_task 顶掉自主生存

### 7.1 现象

用自然语言说「去挖矿」，女仆的任务从「自主生存」变成了「空闲」，之后完全不再采集。
这是**任务被换掉**，不是目标被设错：车万女仆原生的 `switch_work_task` 改的是 `IMaidTask`，
自主生存的所有 Brain 行为都挂在 `maidsurvivalai:survival` 这个任务上，任务一换，行为全部消失。

### 7.2 为什么模型会选错

`switch_work_task` 是 TLM 内置工具，语义就是「切换工作任务」，且其 `task_id` 参数把
`TaskManager.getTaskIndex()` 里**所有**任务连同 `getMaidActionSummary()` 一起列给模型。
模型听到「挖矿」时既可能选 `set_survival_goal`，也可能选 `switch_work_task`；
后者在下拉里找不到挖矿任务时，容易退化成 `touhou_little_maid:idle`。

### 7.3 三层修复

1. **提示词上下文**：`SurvivalContexts.TaskRoutingContext`（key `survival_task_routing`）随
   `survival_status` 分类注入系统提示词，明确写「工作任务是 maidsurvivalai:survival 时，
   采集类指令调用 `set_survival_goal`，不要调用 `switch_work_task`；否则任务被换掉、AI 关闭」。
   任务不是自主生存时，这条上下文反过来告诉模型「切到 maidsurvivalai:survival 才能开启生存行为」。
2. **工具自愈**：`set_survival_goal.onCall` 第一行调用 `SurvivalLogic.ensureSurvivalTask(maid)`，
   即使模型先把她切走、后调目标工具，也能把任务挂回来；工具说明与参数描述同时写明这条路由规则。
3. **确定性复位通道**：
   - `/msai auto|status|goal <goal>`（`MaidSurvivalCommand`，Forge `RegisterCommandsEvent`，
     作用于 16 格内最近的自己的女仆）；
   - 潜行 + 空手右键：条件从「必须已经在自主生存任务」放宽为「在自主生存任务**或**存在生存数据」，
     因此被切成空闲后依然可以一键复位（同时 `ensureSurvivalTask`）。

### 7.4 顺带修掉的一处文案

`MaidSurvivalTask.getMaidActionSummary()` 的返回值会被 `switch_work_task` 的 `task_id`
描述直接展示给模型（格式 `- survival: <summary>`），所以把它改成了自描述的说明：
「Autonomous survival: … Keep this task for mining or gathering orders and use set_survival_goal
to choose her focus.」——等于在对手工具的描述里给自己投了一票。
## 8. 背包管理（背包满时的行为）

问题：生存型女仆会在很短时间内把小背包（27 格）塞满圆石、泥土、沙砾与种子。之后所有采集掉落都会因为 `dropResourcesToMaidInv` 插不进去而 `Block.popResource` 掉在地上，5 分钟后消失；合成工具时成品也会因为没位置而落地。

实现：`survival/InventoryCleanup.java` + 策略任务里的周期性调用 + 合成前的强制腾位。

### 7.1 触发条件

`InventoryCleanup.shouldClean(maid)` = `[inventory] inventoryCleanup = true` 且（没有空位 **或** 占用率 ≥ `cleanupThresholdPercent`，默认 85%）。

调用点有两处：

1. `MaidSurvivalStrategyTask#start`（每 40 tick 节流一次）——周期性整理；
2. `ToolCrafting#tryCraft` 在真正合成前——保证木板、木棍、换下的旧工具都有地方放。

### 7.2 丢弃策略

- 只丢 `JUNK` 白名单：圆石、深板岩圆石、深板岩、沙砾、泥土/粗泥/缠根泥土、沙子/红沙、安山岩/闪长岩/花岗岩、凝灰岩、方解石、下界岩、玄武岩、黑石、黏土、燧石；
- 一直丢到 **3 个空位**（`MIN_FREE_SLOTS`）为止；
- 如果背包里全是「不想丢」的东西且一个空位都没有，最多再牺牲 **2 堆**种子（`Tags.Items.SEEDS`），且只牺牲数量大于 `keepSeeds`（默认 16）的种子堆——这是有上限的兜底；
- 矿石、工具、武器、食物、原木、木板、工作台永远不在丢弃名单里。

丢出的物品由 `InventoryCleanup` 自己 `addFreshEntity` 生成 `ItemEntity`，并把 UUID 记进 `GUARDED`，配合 `event/PickupGuard.java` 监听 `MaidPickupEvent.ItemResultPre`：属于清理丢弃物的实体一律 `setCanceled(true)` + `setCanPickup(false)`，所以女仆不会走回去把自己刚丢的杂物捡回来；玩家不受影响（原版拾取路径不触发该事件）。守卫持续 6200 tick（约等于物品 5 分钟的自然消失时间）。

### 7.3 掉落时的日志

`ToolCrafting#give` 在物品插不进背包时会写一条 `backpack full, dropped Nx <item> on the ground`（需 `debugLog`），用于定位「刚造好的工具怎么在地上」。

### 7.4 状态可见性

`SurvivalLogic#describeStatus` 现在附带 `; backpack: 85% full, 0 free slot(s)`，因此 AI 对话里问「你现在背包怎么样」时模型能看到占用率，而不是只看到目标与工具。

## 9. 任务锁定（覆盖内置 `switch_work_task`）

### 9.1 为什么要在工具层拦

第 7 节的三层处理（提示词、工具说明、复位命令）都是「劝」和「补救」，模型只要坚持调用 `switch_work_task`，任务还是会被换掉。真正可靠的拦截点只有一个：让那个工具在女仆处于自主生存任务时**拒绝执行切换**。

### 9.2 覆盖点：注册顺序 + 直接 put

```java
// ToolRegister.init()
register.register(new SwitchWorkTaskTool());          // 内置工具先注册
...
for (ILittleMaid littleMaid : TouhouLittleMaid.EXTENSIONS) {
    littleMaid.registerAITool(register);              // 扩展在之后注册
}
TOOLS = ImmutableMap.copyOf(TOOLS);

public void register(ITool<?> skill) {
    TOOLS.put(skill.id(), skill);                     // 没有重复 id 校验
}
```

因此扩展阶段用同一个 id 注册即可替换内置实现，无需 Mixin。

### 9.3 包装实现（`ai/LockedWorkTaskTool`）

- `id()` 返回 `SwitchWorkTaskTool.TOOL_ID`；`summary` / `parameters` / `codec` / `invocationSummaryComponent` 全部委托给内部持有的 `SwitchWorkTaskTool` 实例，模型看到的参数与枚举值不变。
- `onCall` 只在一种情况下拦截：**目标任务不是 `maidsurvivalai:survival`** 且 `maid.getTask()` 是 `MaidSurvivalTask` 且锁定生效。拦截时返回普通 tool result 文本，明确要求改用 `set_survival_goal`（`ore`/`wood`/`farm`/`explore`/`idle`/`auto`），模型通常在同一轮工具循环里自我纠正。
- 其余情况原样委托，包括切回 `maidsurvivalai:survival` 本身。

### 9.4 锁定状态的存储与开关

- `SurvivalState` 新增 `locked`（默认 `true`，Codec 字段 `locked`），随 TaskData 存档，重进世界仍然有效。
- `SurvivalLogic.isTaskLocked(maid)` = `config taskLock && state.locked`；`setTaskLocked` 会同步到客户端。
- 命令：`/msai lock`、`/msai unlock`，`/msai status` 打印锁定状态。
- 提示词上下文 `survival_task_routing` 会额外注入 `Task switching is LOCKED ...`，减少模型白跑一次工具调用。
- 配置：`[routing] taskLock`（默认 `true`）为全局总开关。

### 9.5 边界与风险

- 只拦 AI 工具调用：玩家在 GUI 里切换任务、其它模组直接调用 `EntityMaid#setTask` 都不受影响。
- 若另一个模组也用 `switch_work_task` 为 id 注册工具，注册顺序靠后者覆盖本模组；可用 `/tlm ai_chat tool` 检查实际生效的工具。
## 10. 实测三个缺陷的修复（泥土下挖 / 传送 / 泡水）

### 10.1 泥土、草方块上挖不了阶梯井

`MaidSurvivalHarvest#breakBlock` 原先无条件要求 `tool.isCorrectToolForDrops(state)`。镐对泥土、草方块、沙子这类方块返回 `false`（它们的 `requiresCorrectToolForDrops()` 是 `false`，任何工具都能掉落），于是台阶的两格都破坏了 0 格，`digStep` 在四个方向全部失败，日志里只会出现一条 `no safe direction left to dig a mining shaft`。

修法：只有 `state.requiresCorrectToolForDrops()` 为真时才检查工具匹配。

```java
if (state.requiresCorrectToolForDrops() && !tool.isCorrectToolForDrops(state)) {
    return false;
}
```

矿石仍然严格要求对应镐（不会出现「挖掉却不掉落」），而软方块用镐即可挖开。

### 10.2 阶梯井挖到一半被传送回工作点

车万女仆 `SchedulePos#tick`（`entity/passive/SchedulePos.java`）：

```java
if (maid.tickCount % 40 == 0) {
    this.restrictTo(maid);
    if (maid.isWithinRestriction()) return;
    if (!maid.canBrainMoving()) return;
    double distanceSqr = maid.getRestrictCenter().distSqr(maid.blockPosition());
    int minTeleportDistance = (int) maid.getRestrictRadius() + 4;
    if (distanceSqr > minTeleportDistance * minTeleportDistance && !this.sameWithRestrictCenter(maid)) {
        this.teleport(maid);            // TeleportHelper.teleportToRestrictCenter，最多重试 10 次
    } else {
        BehaviorUtils.setWalkAndLookTargetMemories(maid, maid.getRestrictCenter(), 0.7f, 3);
    }
}
```

`restrictTo` 只在 `isHomeModeEnable()` 为真时生效，范围取 `MaidConfig.MAID_WORK_RANGE`（默认 12）。也就是说：家模式 + 默认工作范围下，她离开工作点 16 格就会被传送回去，而 `shaftDepth` 默认 24 步——必然触发。

修法（`SurvivalLogic`）：

- `suspendHomeMode(maid)`：在开挖第一步前调用 `maid.setHomeModeEnable(false)`。`EntityMaid#hasRestriction()` 直接返回 `isHomeModeEnable()`，所以关闭后 `isWithinRestriction()` 恒为 `true`，`SchedulePos` 的传送分支再也进不去；同时 `EntityMaid#restrictTo` 由 `SchedulePos` 每 40 tick 覆盖也被一并绕开。
- 状态记录：`SurvivalState#homeModeSuspendedAt`（`home_mode_suspended_at`，随 TaskData 存档），0 表示未挂起。
- `restoreHomeMode(maid)`：由 `MaidSurvivalStrategyTask#start`（每 40 tick）调用，但**只在本次挖矿命令结束时**恢复（`shaftMining(maid)` 为假），因此不会在她挖井途中把她拉回家。
- `forceRestoreHomeMode(maid)`：玩家显式复位（潜行右键、`/msai auto`、`/msai goal auto`）时无条件恢复。
- `event/HomeModeGuard`：`LivingEvent.LivingTickEvent` 兜底，每 100 tick 检查一次，若她已不在自主生存任务（或模组被关闭）就恢复，避免把玩家的家模式永久留成关闭状态。

### 10.3 种田时往水里钻

水方块 `canBeReplaced()` 为 `true`，所以旧的判定（「`FarmBlock` + 上方可替换 + 有种子」）会把水下的耕地当成可播种目标；她会寻路进池塘，再被 core 的 `MaidBreathAirTask` 顶出来，看起来像「去引水却泡在水里」。

修法：`SurvivalLogic#isFarmTarget` 与 `MaidSurvivalHarvest#plantSeed` 都改成

```java
BlockState above = level.getBlockState(pos.above());
boolean freeAbove = above.canBeReplaced() && !above.liquid();
```

即「上方可替换且不是液体」才算空位。

## 11. 种田与背包的第二轮改进

### 11.1 一次开垦一片

原实现里 `MaidSurvivalArriveTask` 到达目标后只调用 `MaidSurvivalHarvest.harvestCrop`，只处理脚边那一格。现在改成 `harvestFarmPatch(maid, center)`：

- 先处理她走到的中心格；
- 再以 `[tuning] farmPatchRadius`（默认 2 → 5x5）为半径扫描周围格子，逐格调用内部 `workFarmBlock`：
  - 成熟作物 → `harvestMatureCrop`（手持锄头直接 `maid.destroyBlock(pos, true)`，否则用 `dropResourcesToMaidInv` 并把作物年龄重置为 0）；
  - 耕地且上方是可替换的非液体方块、包里还有种子 → `plantSeed`；
  - 可锄的泥土/草方块 → 先确认上方能放作物、手里是锄头、**背包里还有种子**，再 `tillAndPlant`。
- 距离守卫：只处理与女仆距离平方 ≤ 16（即 4 格内）的格子，避免出现隔空操作的观感。
- 没有种子时不会空耗锄头耐久（`hasCropSeed` 前置检查）。

`farmPatchRadius = 0` 可退回「一次一格」。

### 11.2 打草找种子

新增 `SurvivalLogic.isSeedGrass(BlockState)`（短草 `Blocks.GRASS`、高草 `Blocks.TALL_GRASS`、蕨 `Blocks.FERN`、大型蕨 `Blocks.LARGE_FERN`）与 `MaidSurvivalHarvest.harvestGrass`：

- 高草与大型蕨是双格植物，只有**下半部分**的掉落表会滚出种子，所以她站在上半格时会自动把目标改到 `pos.below()`；
- 收割用 `ItemStack.EMPTY` 作为掉落表工具参数，因此**不消耗锄头耐久**（用锄头会走 `hurtAndBreak`）；
- Brain 里新增 `Pair.of(15, new MaidMoveToPredicateBlockTask(0.6F, 2, needsSeeds, isSeedGrass))`，`needsSeeds` = `farmCrops && gatherSeeds && goalIs(FARM) && !hasCropSeed(maid)`。它排在种田移动（14）之后、探索（16）之前，所以只有在「确实没种子」时才跑。

### 11.3 杂物交给主人

`InventoryCleanup.tryFree` 不再丢种子，也不再往地上扔杂物（除非真的没人接）：

- 新配置 `[inventory] giveJunkToOwner`（默认 true）；
- `handToOwner`：主人是 `Player`、同维度、距离 ≤ 24 格时，先用 `ItemHandlerHelper.insertItemStacked(new PlayerMainInvWrapper(player.getInventory()), stack, true)` **模拟**插入；只有完全放得下才真正插入并从背包抽出，避免半途写入导致的复制/丢失；
- 主人不在、跨维度、或他的背包也满 → 退回原来的「丢在地上 + 登记 UUID 防止她自己捡回」；
- 日志改为 `inventory cleanup freed N stack(s) (X handed to the owner, Y dropped), K free slot(s) left`。

原 `keepSeeds` 配置项随「不再牺牲种子」的逻辑一并删除，由 `giveJunkToOwner` 取代。

## 12. 收获与种田分离（harvest 目标）

用户诉求：`farm` 现在的行为是「收成熟作物 + 补种 + 空耕地播种」，他希望**收获成熟作物可以单独下令**，而种田行为保持不变。

### 12.1 为什么不复用 FARM

`farm` 的整条链都以「目标 == FARM」为开关：

- `MaidSurvivalTask` 的 `canFarm` 谓词与 `isFarmTarget`（成熟作物、空耕地、可开垦裸土三类目标混在一起）；
- `MaidSurvivalHarvest.workFarmBlock` 见到成熟作物就收、见到裸土就锄、见到空耕地就播；
- 割草补种（优先级 15）也挂在 `goalIs(FARM)` 上，收完作物顺手就会去找草。

要「只收不种」，必须有一个**独立目标**把「收」这一个动作单独拎出来，而不是在 `farm` 里加布尔开关（那样 `farm` 的行为会被改动，与用户「种田不变」的要求冲突）。

### 12.2 新增 `SurvivalGoal.HARVEST`

```java
IDLE, WOOD, ORE, FARM, EXPLORE, HARVEST, GATHER
```

- 不进 `pickNextGoal` 的轮换数组，因此**自动轮换永远不会选中它**，只有玩家 / AI 显式设定才会进入；
- `isGoalAllowed(HARVEST)` 复用 `[activities] farmCrops`，不新增配置项；
- `SurvivalGoalTool.goalValues()` 与 `/msai` 的 `goalNames()` 都是 `SurvivalGoal.values()` 过滤 `GATHER`，所以无需改枚举值列表，`/msai goal harvest` 与 AI 工具自动支持。

### 12.3 行为层只加一个「收」的入口

`MaidSurvivalTask` 新增优先级 13（低于 12 采石，高于 14 农场）：

```java
Predicate<EntityMaid> canHarvestReady = m -> SurvivalLogic.goalIs(m, SurvivalGoal.HARVEST);
behaviors.add(Pair.of(13, new MaidMoveToPredicateBlockTask(0.6F, 2, canHarvestReady,
        SurvivalLogic::isHarvestTarget)));
```

- `SurvivalLogic.isHarvestTarget` 只认 `CropBlock` 且 `isMaxAge`，不认裸土/空耕地/草方块 —— 因此在这个目标下她不会去开垦、不会去播种；
- 复用 `MaidMoveToPredicateBlockTask` 的搜索与寻路，不重复实现移动逻辑；
- 三个目标（13 收、14 种、15 割草）靠目标判断互斥，不会互相抢目标。

### 12.4 到达后的动作：留茬收获

`MaidSurvivalArriveTask.handle` 在作物分支之前插入分流：

```java
if (SurvivalLogic.goalIs(maid, SurvivalGoal.HARVEST)) {
    MaidSurvivalHarvest.harvestReadyPatch(maid, pos);
    return;
}
```

`harvestReadyPatch` 与 `harvestFarmPatch` 共用新抽出的 `forEachPatchBlock(maid, center, action)`（同一套 `farmPatchRadius` 半径与 4 格臂展限制），区别只在每格做什么：

| | `farm` | `harvest` |
|---|---|---|
| 成熟作物 | 完全跳过（交给 `harvest`） | 一律 `dropResourcesToMaidInv` + `getStateForAge(0)` 留茬 |
| 裸土 | 有锄头 + 有种子才开垦 | 完全跳过 |
| 空耕地 | 有种子才播种 | 完全跳过 |
| 消耗种子 | 是（`shrink(1)`） | 否 |

留茬设计的原因：收获指令通常会被反复下达，如果像 `destroyBlock` 那样把作物连根拔掉，`farmland` 会变成空耕地，下次来收就什么都没有；重置到幼苗期后同一块田能持续产出，也避免了她「收一次就把别人种的田清空」的破坏性观感。

### 12.5 与 farm 的边界

- 想让「收完顺便补种」→ 用 `farm`（行为完全没变）；
- 想「只收不种」→ 用 `harvest`；
- 两者共用 `farmCrops` 开关，且都受 `farmPatchRadius` 影响；
- `harvest` 不触发割草补种（优先级 15 的门控是 `goalIs(FARM)`），所以不会出现「收完菜又跑去割草」。

### 12.6 后续调整：farm 不再收成熟作物

第一版实现保留了「`farm` 也会顺手收成熟作物」，理由是“收完正好补种”。但实测下来这会和 `harvest` 指令重复：下了 `harvest` 之后，`farm` 依然会去抢收，用户看到的就是“说好只收她却还在种”。

因此把 `farm` 的职责收敛到只做两件事：

- `SurvivalLogic.isFarmTarget`：`CropBlock` 一律返回 `false`，只认空耕地与可开垦裸土（`MaidSurvivalHarvest.workFarmBlock` 同样遇到 `CropBlock` 直接 `return`）；
- 删除 `harvestMatureCrop` 与不再被调用的 `harvestCrop`，收获动作只剩 `harvestReadyCrop` 一个入口。

现在的职责边界是硬的：

| 动作 | farm | harvest |
|---|---|---|
| 开垦裸土 | ✅ | ❌ |
| 空耕地播种 | ✅ | ❌ |
| 收成熟作物 | ❌ | ✅ |
| 割草找种子 | ✅（无种子时） | ❌ |

副作用：田里全是成熟作物且当前目标是 `farm` 时，她找不到可播种的空地就会原地等（到 `goalDurationTicks` 后轮到别的目标）。想收就下 `harvest`，想收完接着种就先 `harvest` 再 `farm`。

### 12.7 再拆一层：`sow`（只播种不开垦）

`farm` 收敛后仍然会不断把周边的泥土变成新耕地，用户希望「只种地、别扩田」能和「正常种地」分开下令，于是再新增一个目标：

```java
FARM("farm"), SOW("sow"), EXPLORE("explore"), HARVEST("harvest"), GATHER("gather")
```

三个农活目标的职责变成互斥的三层：

| 目标 | 裸土开垦 | 空耕地播种 | 收成熟作物 | 割草补种 |
|---|---|---|---|---|
| `farm` | ✅ | ✅ | ❌ | ✅ |
| `sow` | ❌ | ✅ | ❌ | ✅ |
| `harvest` | ❌ | ❌ | ✅ | ❌ |

实现要点：

- `SurvivalLogic.isSowTarget` 只接受 `FarmBlock` + 上方可替换非液体 + 背包有种子，`canTill` 那条白名单完全不参与；
- `MaidSurvivalTask` 的种田行为只保留一个（优先级 14），搜索谓词变成
  `goalIs(FARM) || goalIs(SOW)`，目标谓词按当前目标二选一：
  `goalIs(SOW) ? isSowTarget : isFarmTarget`，这样不会出现两个同优先级行为互相抢目标；
- 到达后的整片处理也要分叉：`harvestFarmPatch` 先读
  `boolean sowOnly = SurvivalLogic.goalIs(maid, SurvivalGoal.SOW)`，sow 走
  `workSowBlock`（只 `plantSeed`），farm 走 `workFarmBlock`（锄地 + 播种）。否则她会在 sow 模式下照样把整片裸土锄开；
- 割草补种（优先级 15）的 `needsSeeds` 门控扩成 `goalIs(FARM) || goalIs(SOW)`，两个种田目标共用同一条补给链；
- `isGoalAllowed(SOW)` 复用 `[activities] farmCrops`；`sow` 同样不在轮换数组里（`pickNextGoal` 显式列举目标），只能被显式下达；
- `/msai goal sow` 与 `set_survival_goal(goal="sow")` 无需额外代码：前者用 `SurvivalGoal.values()` 过滤 `GATHER`，后者同理。

## 13. 远程、照明与着火自救（第三轮补齐）

这三项来自「TLM 有、但我没接进来」的对照表。原则同样是不重写原版行为，只补齐门控与缺失的那一小块。

### 13.1 远程：为什么必须让任务实现 `IRangedAttackTask`

`EntityMaid` 里所有射击相关的钩子都以「当前任务是不是 `IRangedAttackTask`」为前提：

- `performRangedAttack(target, factor)`：不是远程任务时直接不干活（`TaskBowAttack`/`TaskCrossBowAttack` 才有实现）；
- `canSee(target)`：是远程任务时走 `rangedTask.canSee(this, target)`；
- `canFireProjectileWeapon(...)`：同样要求远程任务。

所以 `MaidSurvivalTask` 改为 `implements IRangedAttackTask`，并实现两个方法：

- `performRangedAttack`：主手是 `CrossbowItem` 时调用 `shooter.performCrossbowAttack(shooter, 1.6F)`（`EntityMaid implements CrossbowAttackMob`，由原版弩状态机完成蓄力与发射）；否则把调用转给 `TaskManager.findTask(TaskBowAttack.UID)`，复用 TLM 的箭矢挑选、无限弓判定与伤害缩放。
- `canSee`：主手是 `ProjectileWeaponItem` 时，把距离放宽到 `max(8, weapon.getDefaultProjectileRange())`，再叠加 `BehaviorUtils.canSee`；其它情况维持原版实现。

优先级 4 上并列 8 个行为：`MaidExtinguishingTask(0.7F)`、`MaidSurvivalExtinguishTask`、`StartAttacking(canRangedFight)`、`StopAttackingIfTargetInvalid`、`MaidRangedWalkToTarget(0.6F)`、`MaidAttackStrafingTask`、`MaidSurvivalBowShootTask`、`MaidCrossbowAttack`。

两个必要的包装/门控：

- `MaidSurvivalBowShootTask extends MaidShootTargetTask`：原版只检查 `ProjectileWeaponItem`，弩也会被它接管并调用 `BowItem.getPowerForTime`；子类追加「主手必须是 `BowItem`」，把弩让给 `MaidCrossbowAttack`。
- `SurvivalLogic.canRangedFight`：`ENABLED && FIGHT_HOSTILES && RANGED_WEAPONS && !shouldRetreat`，主手是 `ProjectileWeaponItem`，并且 `hasAmmo`（弩看副手烟花，其余看背包里 `getAllSupportedProjectiles()` 是否有货），威胁半径放宽到 `THREAT_RADIUS + 8`。

近战与远程能共存：弓/弩没有 `ATTACK_DAMAGE` 属性，`SurvivalLogic.hasWeapon` 为假，优先级 5 的近战门控自然不会启动。

### 13.2 火把：为什么不用 `MaidTorchMoveTask`

`MaidTorchMoveTask`/`MaidTorchPlaceTask` 都建立在 `MaidMoveToBlockTask.searchForDestination` 上，搜索范围受两件事限制：`maid.isWithinRestriction(pos)`（三维球形工作范围）与非家模式下「距主人 8 格内」。阶梯井挖到深处时这两个条件必然不满足，行为根本搜不到目标。

因此改成在挖井流程里顺手插火把：`MaidSurvivalDigShaftTask.digStep` 挖完两格后调用 `SurvivalLogic.tryPlaceTorch(maid, level, step)`：

1. `PLACE_TORCHES` 打开、背包里有火把；
2. `level.getMaxLocalRawBrightness(feet) < 9` 才动手（已经够亮就不浪费）；
3. 遍历 `Direction.Plane.HORIZONTAL`，找「墙块 `isFaceSturdy(..., Direction.UP)` + 相邻格 `canBeReplaced() && !liquid()` + `Blocks.TORCH.canSurvive(...)`」的位置；
4. `extractItem(slot, 1, false)`、`level.setBlock(pos, torch, 11)`、播放放置音效、`swing`。

### 13.3 着火自救：`extinguishFire()` 而不是 `extinguish()`

MC 1.20.1 的 `Entity` 只有 `extinguishFire()`（内部清零 `remainingFireTicks`，并同步/播放声音），没有 `extinguish()`。所以 `MaidSurvivalExtinguishTask` 的流程是：`isOnFire()` 且背包里有水桶 → 扣 1 个 `WATER_BUCKET` → `maid.extinguishFire()` → 把空桶写回原槽位（单桶时）或塞回背包（满则掉落）。

TLM 自己的 `MaidExtinguishingTask` 只认 `InitItems.EXTINGUISHER` 这件物品，但它会额外去救「着火的宠物」与「着火的 TamableAnimal」，所以两个行为同时挂在优先级 4，谁的条件满足谁生效，互不冲突。

### 13.4 战斗超时放弃（打不动就换目标）

远程接进来之后暴露了一个更早就存在的问题：攻击行为只会「换目标」，不会「放弃目标」。

- `StartAttacking` 的语义是「当前没有目标时挑一个」——记忆里有目标就什么都不做；
- `StopAttackingIfTargetInvalid` 的判定是「目标死了 / 不能再打 / 我该撤退」——目标还活着且仍在威胁半径内，哪怕够不到也不会清。

结果就是：站在工作范围外够不到的僵尸、躲在墙后看不见的骷髅、隔着峡谷射不到的怪，会让她一直挂着 `ATTACK_TARGET` 原地打转，直到 `goalDurationTicks` 把整个目标轮换掉。

修法是一层与行为解耦的看门狗：`event\CombatWatchHandler.java` 在 `LivingEvent.LivingTickEvent` 里对「任务 = 自主生存」的女仆每 tick 调一次 `CombatTracker.tick(maid)`，不占任何优先级槽位，因此近战（5）和远程（4）都能被同一套规则管住。

判定（全部 `SurvivalConfig` 可调，`N = combatGiveUpTicks`，默认 100 tick ≈ 5 秒）：

| 条件 | 适用于 | 说明 |
| --- | --- | --- |
| 目标已死 | 全部 | 兜底 |
| 目标离开家园/工作范围 | 全部 | `maid.isWithinRestriction(target.blockPosition())` 为假 |
| 连续 N tick 看不见 | 全部 | `maid.canSee(target)` 为假；远程任务的 `canSee` 会额外带射程判断 |
| 连续 N tick 没有拉近距离且仍在 3 格外 | 仅近战 | 用 `bestDistanceSqr - 0.05` 作为「有进步」的阈值；3 格内站着打不算停滞 |
| 目标超过 20 格 | 全部 | `THREAT_RADIUS + 8` |

放弃时做的事：清 `ATTACK_TARGET`、`ATTACK_COOLING_DOWN`、`WALK_TARGET`，把目标 UUID 写进该女仆的忽略表（`combatIgnoreTicks`，默认 200 tick ≈ 10 秒），并打日志 `gave up on <name>: <reason>`。

忽略表是必须的：只清记忆的话，下一个 tick 的 `StartAttacking` 会立刻把同一只怪重新选回来，等于没放弃。因此 `MaidSurvivalTask` 里两个 `StartAttacking` 的目标查找器都换成了 `SurvivalLogic::findAttackTarget` → `CombatTracker.findTarget`（= TLM 原生 `IAttackTask.findFirstValidAttackTarget` + 忽略表过滤）。

远程为什么不用「拉不近距离」这条：射手的正常状态就是站着不动输出，距离不变是正常的，用它会把正在打的仗中断掉；远程只受「看不见 / 出范围 / 超出 20 格」约束。

## 14. 自动轮换只播种、不开垦（`tillOnlyWhenOrdered`）

这一条与阶梯井是同一个思路：**会改变地形的动作，只在玩家明确下令时执行**。

原来 `farm` 的行为是「锄裸土 + 播种」，而 `farm` 同时是自动轮换的四个目标之一，于是她会在没人要求的情况下不断把草地变成耕地——田会自己扩散，玩家回到基地发现地貌变了。

现在的分工：

| 触发方式 | 开垦裸土 | 空耕地播种 | 割草找种子 |
| --- | --- | --- | --- |
| 自动轮换轮到的 `farm`（`forced = false`） | ❌ | ✅ | ✅ |
| 明确下令的 `farm`（AI 工具 / `/msai goal farm`，`forced = true`） | ✅ | ✅ | ✅ |
| `sow` | ❌ | ✅ | ✅ |

实现上只有一处判定，`SurvivalLogic.mayTill(maid)`：

```java
return !SurvivalConfig.TILL_ONLY_WHEN_ORDERED.get() || state(maid).isForced();
```

它被两个地方使用，缺一不可：

1. `SurvivalLogic.isFarmTarget` 的裸土分支——决定她**会不会走过去**；
2. `MaidSurvivalHarvest.workFarmBlock` 的 `canTill` 判断——决定她会不会**顺手把 5×5 里的邻居也锄了**。只改第 1 处的话，目标点本身是空耕地，但一次到达会连带把周围一圈草地锄开，等于绕过了门控。

`forced` 的语义与其它目标完全一致：`set_survival_goal`、`/msai goal <x>` 会置 true，`/msai auto`、潜行右键、AI 的 `auto` 会清掉。所以「自动轮换不开垦」不需要新状态字段，也不影响任务锁定（那是另一层）。

状态行（`/msai status`）多了一项 `; tilling: allowed` 或 `; tilling: explicit order only`，方便确认当前处于哪种模式。

副作用（有意为之）：自动轮换轮到 `farm` 而附近没有已耕地时，她找不到目标，会原地等到 `goalDurationTicks` 轮换；想让她开荒就明确下令，这也是「明确下令」这个词的意义。


## 15. 建造房屋（build 目标）

### 15.1 为什么单独做一个目标

盖房子会永久改变地形，属于「只有玩家说了才做」的一类，和阶梯井、开垦同一条原则。因此：

- `SurvivalGoal.BUILD` 不在 `pickNextGoal` 的轮换数组 `{WOOD, ORE, FARM, EXPLORE}` 里；
- `MaidSurvivalBuildTask.checkExtraStartConditions` 额外要求 `SurvivalLogic.state(maid).isForced()`，与 `MaidSurvivalDigShaftTask` 完全一致 —— 自动轮换时这个行为连入口都进不去；
- 配置项 `[activities] buildHouses`（默认 true）可以整项关掉。

### 15.2 世界即进度条

`HouseBlueprint` 只描述「哪些坐标应该是实心方块」，不保存任何已建计数：

```java
public static BlockPos nextMissing(ServerLevel level, BlockPos anchor) {
    for (int y = 0; y < TOTAL_HEIGHT; y++)              // 自底向上
        for (int dz = -HALF; dz <= HALF; dz++)
            for (int dx = -HALF; dx <= HALF; dx++)
                if (isShell(dx, y, dz) && 该格仍是空气) return anchor.offset(dx, y, dz);
    return null;                                        // 盖完了
}
```

好处是：中途被打断、换目标再换回来、退出世界重进、玩家自己补了几块，都不需要额外的恢复逻辑；坏处是每次扫描是 100 次方块查询（5×5×4），但 `setMaxCheckRate(10)` 已经把它压到每 0.5 秒最多一次。

### 15.3 蓝图形状

- `HALF = 2` → 5×5 地面；
- `WALL_HEIGHT = 3` → 三格墙；
- `TOTAL_HEIGHT = 4` → 顶上再一层平屋顶；
- `isShell` 只返回墙与屋顶的坐标，内部留空；门洞是 `dz == -HALF && dx == 0 && y <= 1`（正面中间两格高）；
- 总方块数 `blockCount()` = 63（`remaining()` 用于 `/msai status` 的 `build site: x, y, z (N blocks left)`）。

### 15.4 选址

`findSite` 在 ±8 格内扫描，取最近的一个满足条件的锚点：

1. `maid.isWithinRestriction(anchor)` —— 不越过家园/工作范围；
2. `isFlatSite` —— 25 列地面都是 `isFaceSturdy(level, ground, Direction.UP)` 的实心方块且非液体，而且四层空间全部 `canBeReplaced()`；
3. 与女仆当前站位重叠（`max(|dx|, |dz|) < HALF + 1`）的位置跳过，否则她一开始就站在蓝图里。

选址结果存进 `SurvivalState` 的 `build_x/build_y/build_z`（`NO_SITE = Integer.MIN_VALUE` 作为哨兵），随 TaskData 持久化；因此只要目标仍是 `build`（例如中途去打怪、去补给材料、甚至退出世界重进），回来都**接着盖**同一个地基，而不是重新选一次。

### 15.5 一次只放一格

`start()` 里：取 site → `nextMissing` → 距离超过 5 格就 `BehaviorUtils.setWalkAndLookTargetMemories` 走过去 → 否则取一个建材槽、`maid.canPlaceBlock(target)`、`maid.placeItemBlock(target, material)`、手动 `extractItem(slot, 1, false)`、`swing`。`canStillUse` 返回 `false`，所以这个行为永远只做一件事就退出优先级槽，下一轮（10 tick 后）再做下一格。

这里有一个必须自己扣物品的原因：`EntityMaid.placeItemBlock` 内部用 `new BlockPlaceContext(level, null, hand, stack, hit)`，**player 为 null**，所以原版放置不会消耗玩家物品栏 —— 不手动扣就相当于凭空生成方块。

### 15.6 不会把自己砌进去

如果 `target` 正好等于 `maid.blockPosition()` 或它上面一格，会先走到门口的门外（`anchor.offset(0, 0, -(HALF + 2))`）再继续，避免把方块放进自己身体里。

### 15.7 与其它行为的关系

- 优先级 11，位于挖矿（10）与采石（12）之间；采集类行为的入口都带目标判断，所以 `build` 期间它们不会启动；
- 治疗、撤退、灭火、战斗仍在 3/4/5，安全性不受影响；
- 材料用尽时 `findMaterial` 返回 -1，入口条件不成立 → 她停下来等（不是报错），补上木板/圆石后自动继续。

### 15.8 复位

`SurvivalLogic.resetBuildSite(maid)` 清掉三个坐标并同步；`SurvivalGoalTool`（非 build 目标与 `auto`）、`MaidSurvivalCommand`（`auto` 与 `goal <其它>`）都会调用它。这样「换个目标再回来」会重新选址，而不会对着一个玩家已经拆掉/改建的地点继续补方块。


## 16. 三个实测 bug 的根因与修复

### 16.1 阶梯井「挖两格就爬出来，换个地方再挖两格」

现象是每次只挖一步（= 前方 + 前下方两格）就回到地面，然后在旁边换个方向再来一次。

根因在 `SurvivalLogic.restoreHomeMode`：它原本的逻辑是「挖矿指令还在、且她仍在工作范围球外 → 继续挂起家模式，否则立刻恢复」。而 `EntityMaid.isWithinRestriction` 的判定是 `hasRestriction() ? 距中心 < 半径 : true`，`hasRestriction()` 又等于 `isHomeModeEnable()` —— 家模式关着的时候这个判定恒为 true，于是策略任务每 40 tick 调一次 `restoreHomeMode` 时**总是**走恢复分支。家模式一恢复，`SchedulePos#tick` 就把她往工作点带（每 40 tick 一次），所以她挖一步就被拽回地面。

修复：只要 `shaftMining(maid)` 为真（明确下令挖矿 + `mineShafts` + `mineOres` + 总开关），就**一直保持挂起**，等指令结束（`/msai auto`、换目标、关配置）才恢复。`HomeModeGuard` 仍然负责「她不在自主生存任务上」时兜底装回。

### 16.2 种田「背包里有种子才开垦」

旧逻辑要求 `hasCropSeed` 才允许锄地，理由是「没种子锄了也白锄」。但对玩家来说，下令种田就是「把这块地开出来」，种子可以之后再去打草找。

修复：新增 `[activities] tillWithoutSeeds`（默认 true）。`SurvivalLogic.canTillWithoutSeeds` 的判定是「配置开启 + 明确下令 + 目标是 `farm` + **她周围 6 格内没有空耕地**」。最后一条是关键：开完一小片地就停手，转去打草找种子，否则她会把整片平原都锄成空田。

- 判定结果按 `maid` 缓存 60 tick（`FIELD_CACHE`），因为 `isFarmTarget` 会被搜索对每个候选方块调用一次，不能每次都扫 13×5×13 的区域；
- `harvestFarmPatch` 在**每次到访时只算一次** `prepareOnly`，整片 5×5 一次开完，不会挖一格就去打草；
- `workFarmBlock(maid, level, pos, prepareOnly)` 用这个标志决定「没种子是否也锄」。

### 16.3 建造「房子很怪」

真正的 bug 是参数顺序：`HouseBlueprint.isShell(int dx, int dz, int y)`，而 `nextMissing` 与 `remaining` 都写成 `isShell(dx, y, dz)`（`blockCount` 是对的）。于是：

| 代码里以为的 | 实际判定 |
| --- | --- |
| `y == WALL_HEIGHT` 是屋顶 | 拿 `dz` 去比 3 → **屋顶永远不建** |
| `y == 2` 只是墙 | 拿 `y` 当 `dz` → `|y| == HALF` 成立 → **第 3 层被整片填满（5×5 实心板）** |
| 门洞 `dz == -HALF && y <= 1` | `dz` 位置收到的是 `y` → 门洞条件永假 → **没有门** |

结果就是「墙矮一截、屋里有一块浮板、没有任何门」。修复只需两处调用改成 `isShell(dx, dz, y)`，现在按设计生成 5×5 三格墙 + 平顶 + 门洞，`remaining()` 与 `blockCount()` 也一致了。

顺带加固了两点：

- **走位**：以前直接把 `WALK_TARGET` 设成蓝图方块本身。放到第二层以后，那一格的下面已经是墙，寻路到不了，她就带着一个永远到不了的走位目标干站着。现在 `walkToStandSpot` 会在目标周围找一格「脚下是实心、脚/头是空气、`canPathReach` 成立」的位置站过去；放方块本身不受近战距离限制，所以站着放就行；
- **完工收尾**：以前完成后每 10 tick 打一次 `the house ... is finished` 并且一直站着。现在完成后清掉地基、`forced` 与目标，交回自动轮换。

### 16.4 建造材料用完后自己去补料

旧行为：`MaidSurvivalBuildTask` 的入口条件里写着 `findMaterial(maid) >= 0`，材料一用完这个行为就不再启动，她站在原地等玩家塞材料。玩家看到的就是「缺材料就不建了」。

修法没有新写采集逻辑，而是**复用已有的砍树/采石行为**，只放开它们的门控谓词（`task\MaidSurvivalTask.java`）：

```java
Predicate<EntityMaid> canChop = m -> (goalIs(m, WOOD) && ensureAxe(m))
        || (isGathering(m) && ToolCrafting.needsWood(m))
        || (goalIs(m, BUILD) && BUILD_GATHERS_MATERIALS.get() && CHOP_TREES.get()
            && !MaidSurvivalBuildTask.hasMaterials(m));

Predicate<EntityMaid> canGatherStone = m -> (isGathering(m) && ToolCrafting.needsStone(m) && ensurePickaxe(m))
        || (goalIs(m, BUILD) && BUILD_GATHERS_MATERIALS.get() && MINE_ORES.get()
            && !MaidSurvivalBuildTask.hasMaterials(m) && ensurePickaxe(m));
```

这样形成一个闭环：材料用完 → 优先级 8 的砍树移动激活（原木本来就属于建造材料）→ 统一到达任务 `harvestTree` 收进背包 → `hasMaterials` 变真 → 砍树行为自动让位 → 优先级 11 的建造继续，进度不丢。

为什么放在谓词里而不是新建一个「补料任务」：

- 树的搜索、可达性判断、砍伐、入包全都已经有了，复制一遍只会多一份要维护的代码；
- 优先级顺序天然正确：砍树（8）> 建造（11）> 采石（12）。有树就先砍树（快、原木直接可用），只有砍不到树时才退到采石（要镐子、掉落是圆石）；
- 关掉 `buildGathersMaterials` 就退回旧行为，不影响其它目标。

配置：`[activities] buildGathersMaterials`（默认 `true`）。

## 17. 阶梯井挖几步就上来 + 工作范围扩大

### 17.1 为什么挖几格就爬出来换个地方

现象：下达 `ore` 命令后，她挖两三步就回到地表，走两步再挖新洞。排查后有三个互相叠加的原因，前两个是这次真正的主因：

1. **跟随行为把她拽上去**（主因）。为了不让 `SchedulePos` 把她传送回家，挖井期间会临时关掉家模式；家模式一关，core 层的 `MaidFollowOwnerTask` 就生效了，它的条件是 `!maid.isHomeModeEnable() && maid.canBrainMoving()`，距离阈值是 `(int) maid.getRestrictRadius() - 2`。默认工作范围 12 → 阈值 10，她往下挖超过 10 格（三维距离）就会被判定「离主人太远」，走回主人身边——看起来就是「挖几格爬上来」。
2. **矿石搜索把她引出洞**（次因）。优先级 10 的 `MaidMoveToPredicateBlockTask` 用 `maid.getRestrictRadius()` 作为水平搜索半径，挖开新空间后暴露的矿、以及地表可达的矿都会成为它的目标，而它优先级比阶梯井（17）高，于是她先爬上去采矿，再从新位置重开一个洞。
3. 家模式的周期性恢复（已在上一次修复中解决）：早先 `restoreHomeMode` 每 40 tick 都会被调用一次，一旦判定「在工作范围内」就立刻恢复家模式，然后 `SchedulePos` 又把她往工作点带，形成「挖一步、被拽回去」的循环。现在只要 `shaftMining` 为真就整单挂起，命令结束才恢复。

### 17.2 这次的修法

家模式关闭时 `SchedulePos.restrictTo` 不再运行，所以直接写实体半径不会被覆盖：

```java
public static final int MINING_LEASH = 48;

public static void applyMiningLeash(EntityMaid maid) {
    if (maid.isHomeModeEnable()) {
        return;
    }
    if ((int) maid.getRestrictRadius() == MINING_LEASH) {
        return;
    }
    maid.restrictTo(maid.blockPosition(), MINING_LEASH);
}
```

半径 48 意味着跟随阈值变成 46 格：只要主人还在洞口附近，她挖到 40 格深也不会被拽回去；主人自己走远了，她仍然会跟过去（这是想要的）。

同时用「井顶高度」把矿石搜索在下井后关掉：

```java
private static final Map<UUID, Integer> SHAFT_TOPS = new HashMap<>();

public static void markShaftTop(EntityMaid maid) {
    SHAFT_TOPS.putIfAbsent(maid.getUUID(), maid.blockPosition().getY());
}

public static boolean belowShaftTop(EntityMaid maid) {
    Integer top = SHAFT_TOPS.get(maid.getUUID());
    return top != null && maid.blockPosition().getY() < top;
}
```

- `MaidSurvivalDigShaftTask#digStep` 里第一步调用 `markShaftTop`；
- 优先级 10 的 `canMine` 谓词加上 `&& !SurvivalLogic.belowShaftTop(m)`：**一旦下挖就暂停「找远处矿石」**，改为由 `mineExposedOres` 在每步挖开时清掉 6 邻域的矿；
- `oreNearby` 守卫只在还没下挖时生效，否则会和被暂停的矿石搜索互相卡死（她有矿可挖、但矿石行为被禁用）。

命令结束（换目标 / `/msai auto` / 关配置）时，`restoreHomeMode` 会 `clearShaftTop` 并 `relaxMiningLeash`，把半径恢复到工作范围配置值，避免 48 格泄漏到日常跟随。

### 17.3 工作范围扩大（`workRange`）

为什么不能直接写实体半径：`SchedulePos#tick` 每 40 tick 调一次 `restrictTo(maid)`，而它内部是 `maid.restrictTo(workPos, MaidConfig.MAID_WORK_RANGE)`，会把玩家/模组写进去的半径覆盖掉。所以改为覆盖配置值本身：

```java
public final class MaidWorkRangeSetup {
    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(MaidWorkRangeSetup::applyWorkRange);
    }

    private static void applyWorkRange() {
        int range = SurvivalConfig.WORK_RANGE.get();
        if (range <= 0) {
            return;
        }
        MaidConfig.MAID_WORK_RANGE.set(range);
    }
}
```

- 覆盖后车万女仆自己的工作区、搜索范围、传送阈值（半径 + 4）全部跟着变大；
- 代价：`maid.searchDimension()` 的 AABB 变大（实体传感器每轮多扫一些实体），TLM 自带移动任务的搜索也会变贵；
- 因此本模组的移动行为换成 `MaidSurvivalMoveTask`，把水平搜索上限压在 16 格：

```java
public class MaidSurvivalMoveTask extends MaidMoveToPredicateBlockTask {
    private static final int MAX_HORIZONTAL_SEARCH = 16;

    @Override
    protected int getHorizontalSearchRange(EntityMaid maid) {
        return Math.min(super.getHorizontalSearchRange(maid), MAX_HORIZONTAL_SEARCH);
    }
}
```

- 配置：`[tuning] workRange`（默认 32，范围 0–64，0 = 完全保持 TLM 原值），改完需要重启游戏。

### 17.4 怎么验证

- `debugLog = true` 后日志应连续出现 `dug shaft step at ...`，而不是每隔几行就换坐标；
- `/msai status` 里 `; shaft mining: true`、`; home mode lifted for a shaft: true`；
- 挖到 20 多格深仍在同一口井里；主人走远到 46 格以外她才会放弃挖井跟过来；
- 命令结束后 `; home mode: true` 恢复，跟随阈值回到 `workRange - 2`。
