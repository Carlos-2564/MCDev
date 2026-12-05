<div align="center">

# 女仆自主生存 AI (MaidSurvivalAI)

让《车万女仆》（Touhou Little Maid）中的女仆拥有**自主生存**能力的 Minecraft Forge 模组。

[![English](https://img.shields.io/badge/Language-English-2f81f7?style=flat-square)](README.md)
[![简体中文](https://img.shields.io/badge/Language-%E7%AE%80%E4%BD%93%E4%B8%AD%E6%96%87-e63946?style=flat-square)](README_zh.md)

</div>

> 下载：https://github.com/Carlos-2564/MCDev/releases

女仆会在「自主生存」任务下自行轮换目标：砍树 → 挖矿 → 种田 → 探索，遇到敌对生物会拿起武器战斗，血量过低会先撤退。所有行为复用《车万女仆》原版的 Brain / 寻路 / 战斗机制，不重复实现已有系统。

- Minecraft 1.20.1
- Forge 47.4.28（要求 Forge ≥ 47.4.28）
- 车万女仆（Touhou Little Maid）1.5.3（硬依赖，要求 ≥ 1.5.3）
- Mod ID：`maidsurvivalai`
- 包名：`com.maidsurvivalai`

## 功能

| 能力 | 说明 |
| --- | --- |
| 砍树 | 搜索附近原木，走到树旁后整根树干一起砍（默认最高 8 格），掉落直接进背包 |
| 挖矿 | 搜索附近矿石，走到矿脉旁后连锁采集整条矿脉（默认最多 12 格） |
| 阶梯井采矿 | **仅当你明确下达挖矿指令**（AI 工具 `set_survival_goal` 的 `ore`，或潜行右键后的强制目标）才会自己挖阶梯井往下找矿；自动轮换时不会挖，找不到矿就原地等待 |
| 种田 | 明确下令时开垦新地并播种；**没有种子也会先把一小片地开垦好**，然后去打草找种子再播（`tillWithoutSeeds`）。自动轮换里的 farm 只往已有耕地播种、不开垦；成熟作物归 `harvest` 管 |
| 只播种（sow） | 只在**已有的空耕地**上播种，绝不把泥土变成新耕地；适合不想让田继续扩大的情况。没种子时会去割草找种子 |
| 收获指令 | 只有你把目标明确设成 `harvest` 时才专门去收成熟作物：收完把作物留在地里回到幼苗期（可反复收），**不翻地、不播种、不消耗种子**；它不在自动轮换里，平时不会自己去抢收 |
| 建造房屋（build） | **只在你明确下令建造时**用她背包里的木板/圆石/原木盖一间 5×5、三格高、带门洞的平顶小屋；自动轮换绝不盖房。她会自己找平地、走位、逐格放置，缺材料就停下来等你补充 |
| 探索 | 在家园/工作范围内随机寻找可达点游走 |
| 战斗 | 附近有敌对生物且手持武器时，使用原版近战 AI 反击 |
| 远程战斗 | 手持弓/弩且背包里有箭（弩也可用副手烟花）时保持距离射击：走位、侧移、蓄力，箭矢按原版规则消耗；没有弹药就改回近战 |
| 火把照明 | 挖阶梯井时如果矿道变暗（亮度 < 9）且背包里有火把，就在隧道壁上插一支再继续挖 |
| 着火自救 | 身上着火且背包里有水桶时，用水桶把自己浇灭（水桶变成空桶）；手持车万女仆灭火器时也会去救主人和附近宠物 |
| 撤退 | 血量低于阈值（默认 30%）且附近仍有威胁时，脱离战斗并向远处撤离 |
| 战斗超时放弃 | 追不上的目标不会一直僵持：连续 `combatGiveUpTicks` 看不见目标、近战贴不上去、目标跑出工作范围或飞太远时，丢掉目标并在一段时间内不再选它 |
| 自动换工具 | 执行目标前从背包自动取出斧、镐、锄或武器到主手 |
| 自制工具 | 目标需要的工具既不在手上也不在背包时，自己算材料：先用手砍原木 → 木板 → 工作台 → 木镐 → 挖圆石 → 石制工具；材料够就直接合成，不够就先采集 |
| 镐子升级 | 木镐自动升石镐；背包里有铁锭/钻石时，石镐继续升铁镐、铁镐升钻石镐（`upgradePickaxe`），并把高一档的镐子拿在手上 |
| 开垦与播种 | 手持锄头、背包里有种子时，把泥土/草方块锄成耕地并立刻播种；到达一个点会把周围一片（默认半径 2，即 5×5，可调）一起开垦/补种，已有成熟作物先收再补种 |
| 补给后回归 | 为造工具临时切换到内部目标「补给（gather）」，工具完成后自动切回原来的目标，不会把原目标弄丢 |
| 打草找种子 | 种田目标却没有种子时，会去割草、高草与蕨类，靠掉落把小麦种子补回来；割草不消耗锄头耐久 |
| 背包整理 | 背包快满时把圆石、泥土、沙砾、凝灰岩等杂物**交给主人**（24 格内），主人不在或他也满了才掉在地上；矿石/工具/武器/食物/原木/木板/**种子永不丢弃** |
| 目标轮换 | 每个目标默认持续 600 tick（30 秒），到期自动切换下一个已启用的目标 |
| 自然语言控制 | 通过车万女仆的 AI 聊天，用自然语言查询状态或指定目标（需要配置 LLM） |
| 任务锁定 | 默认开启：AI 不能再用原版 `switch_work_task` 把她从「自主生存」切走（手动 GUI 切换不受影响） |
| 工作范围 | 启动时把车万女仆的工作范围从 12 格扩到 32 格（`[tuning] workRange`），采集、种田、探索都能走得更远；0 = 保持原版 |

## 安装

1. 安装 Minecraft 1.20.1 + Forge 47.4.28（或更高的 47.x）。
2. 把 **车万女仆 1.5.3** 与 `maidsurvivalai-1.0.0.jar` 一起放进 `.minecraft/mods/`。
3. 启动游戏，主菜单能正常进入即安装成功；日志中会出现 `Maid Survival AI initialized.`。

## 使用

### 1. 让女仆进入自主生存模式

与女仆交互打开女仆界面 → 切换到「任务」页 → 选择 **「自主生存」**（图标为铁斧）。

切换到该任务后，女仆会在工作时段（`Work` 活动）自动开始行动。注意：

- 女仆只有在**工作时间**才会干活，休息时间会按原版日程休息。
- 女仆的搜索与移动被限制在她的**家园/工作范围**内，不会跑远。
- 想让女仆留在某个区域，请先把她「带回家」并用工作范围限制她。

### 2. 恢复自动模式（潜行右键）

用 AI 把目标锁死之后（比如让她专心砍树），想让她回到自己安排的状态，**潜行（Shift）+ 空手右键她**即可：聊天栏会提示「已恢复自动生存模式」，她会在 2 秒内重新挑一个目标，并恢复 `砍树 → 挖矿 → 种田 → 探索` 的自动轮换。

这是不依赖大模型的本地复位通道，服务端执行，单人/服务器通用（只对女仆主人、主手为空时生效，不影响喂食、装备、驯服等其它交互）。

如果之前被 AI 切到了「空闲」或别的任务，这一步也会**把任务重新挂回「自主生存」**，不需要打开 GUI。

### 3. 命令 `/msai`（确定性复位）

不想用潜行右键，也可以用命令（作用于 16 格内属于你、最近的女仆）：

| 命令 | 作用 |
| --- | --- |
| `/msai auto` | 切回「自主生存」任务 + 清掉强制目标，恢复自动轮换 |
| `/msai status` | 打印当前目标、血量、背包、工具计划，以及**当前工作任务 UID** |
| `/msai goal ore` | 切回任务并强制目标为 `ore`（也可用 `wood`/`farm`/`sow`/`harvest`/`explore`/`build`/`idle`/`auto`） |
| `/msai lock` | 锁定：禁止 AI 把这只女仆从「自主生存」切到别的任务（默认就是锁定的） |
| `/msai unlock` | 解锁：允许 AI 再次调用原版任务切换（想让她真的去干别的活时用） |

### 4. 锁定：不让 AI 把她切走

大模型误调 `switch_work_task` 会把她的工作任务整个换掉（最常见是换成「空闲」），自主生存的所有行为都会随之失效。为此加了**任务锁定**，默认开启：

- 女仆在「自主生存」任务上时，任何 AI 调用 `switch_work_task` 想去别的任务都会被**拒绝**，并返回一条提示，让模型改为调用 `set_survival_goal`——通常同一轮对话里它就会自己纠正。
- 锁定**只拦 AI 工具调用**：你在女仆界面里手动切换任务、喂食、换装、`/msai auto` 都照常，不会被拦。
- `/msai unlock` 可临时放行（比如你就想让 AI 把她调去钓鱼），`/msai lock` 再锁回来；`/msai status` 会显示当前锁定状态。
- 配置项 `[routing] taskLock` 是全局总开关，关掉后锁定机制完全不生效。

实现方式：车万女仆先注册内置工具、再遍历扩展，且 `ToolRegister#register` 是直接 `put`，所以本模组用同一个工具 id（`switch_work_task`）注册了一个包装实现，其余行为全部委托给原版。

### 5. 状态与目标

目标按固定顺序轮换：`砍树 → 挖矿 → 种田 → 探索`，被配置关闭的目标会被跳过。当前目标保存在女仆的持久化数据中，退出重进游戏不会丢失。

`sow`（只播种）、`harvest`（只收成熟作物）**不在轮换序列里**，只能通过 `/msai goal sow`、`/msai goal harvest`、AI 工具 `set_survival_goal` 或潜行右键后的提示来指定；`gather`（补给自己造工具）是内部目标，玩家不可指定。

### 6. AI 自然语言控制（可选）

本项目通过车万女仆原生的 AI 聊天体系接入大语言模型，不额外实现 LLM 层。使用前需要在车万女仆的 AI 设置里配置可用的 LLM 站点与模型。

注册的 AI 工具：

| 工具 | 参数 | 作用 |
| --- | --- | --- |
| `query_survival_status` | 无 | 返回当前目标、血量、饥饿、主手物品、是否有种子、附近威胁等 |
| `set_survival_goal` | `goal`（`wood`/`ore`/`farm`/`sow`/`harvest`/`explore`/`build`/`idle`/`auto`）、`entity_id`（可选） | 强制指定生存目标；`auto` 表示恢复自动轮换。调用时会自动把「自主生存」任务重新挂回女仆 |

> ⚠️ **给 AI 下命令的注意点**：车万女仆还有一个原生工具 `switch_work_task`，它切换的是**工作任务本身**。早期版本里模型听到「去挖矿」会误用它把女仆切成「空闲」，导致自主生存完全停摆。现在做了四层处理：
>
> 1. **任务锁定（硬拦截）**：本模组用同一个工具 id 覆盖了 `switch_work_task`，女仆在自主生存任务上且处于锁定状态时，AI 想把她切到别的任务会被直接拒绝，并收到「改用 `set_survival_goal`」的提示，模型通常在同一轮就会纠正；
> 2. `survival_status` 提示词上下文里增加了路由规则（工作任务是自主生存时，采集类指令必须用 `set_survival_goal`，不要用 `switch_work_task`）；
> 3. `set_survival_goal` 的工具说明里也写明了这条规则，并且**执行时会自动把任务挂回自主生存**；
> 4. 万一还是被切走了（比如你手动解锁过），用 `/msai auto` 或潜行右键一键复位。

### 7. 接入 DeepSeek 等大模型对话

车万女仆 1.5.3 自带完整的 AI 对话能力，本模组只是往它的工具表里加了两个工具。开启步骤：

1. 在主界面 `Mods → 车万女仆 → Config → AI`（或 `config/touhou_little_maid/` 下的 AI 配置）中确认 `llmEnabled = true`。
2. 站点配置文件：`config/touhou_little_maid/sites/llm.json`。首次启动会自动写入默认站点，其中内置 `deepseek`：
   - `url`：`https://api.deepseek.com/chat/completions`
   - `models`：`deepseek-v4-flash`、`deepseek-v4-pro`
   - 填入你自己的 `secretKey`（DeepSeek 控制台申请），`enabled = true`
3. 游戏内走到女仆 12 格内（`maidCanChatDistance`），**看着女仆按聊天键 T**，即可打开 AI 对话界面；语音输入默认 X 键。
4. 改完站点文件后在游戏内执行 `/tlm ai_chat reload` 重载；`/tlm ai_chat tool` 可以列出已注册的工具（应能看到 `query_survival_status` 与 `set_survival_goal`），`/tlm ai_chat context` 查看上下文分类。

注册的 AI 上下文分类：

- `survival_status`（自动加入提示词）：`survival_goal`、`survival_summary`、`survival_tool_plan`
- `survival_threat`（按需查询，通过 `query_game_context`）：`nearby_monster`、`combat_readiness`

示例对话：「你现在在做什么？」「去砍树」「附近有怪物吗？」「别打架，回家待着」「去挖矿（会自己挖阶梯井下矿）」。

### 8. 指挥她挖矿：会自己挖阶梯井

把目标强制设为 `ore` 后，如果工作范围里找不到露天的矿，她会自己往下开阶梯井找矿：

- 每走一步挖两格（身前脚部高度一格 + 下方一格），形成可上下行走的台阶，**不会挖 1x1 垂直井**（那样她爬不出来还会摔伤）。
- 阶梯井单方向最多挖 `shaftDepth` 步（默认 24），然后换一个方向继续；四个方向都不安全就停手并（在 `debugLog` 下）记录原因。
- 挖开的空间暴露出的矿石会立刻被采掉——因为女仆的「限制区域」是三维距离，挖深之后普通矿石搜索找不到这些矿。
- **身边就有能挖的矿时不会挖井**：开挖前会检查周围 5 格内有没有用当前镐就能采、且走得到的矿石；有就直接去挖，只有一处都够不着时才开始下挖。
- 遇到岩浆、水、基岩、无实心落脚面（下面是洞穴）会自动换方向；镐不对应矿物掉落时不会乱挖。
- 挖井期间会临时解除车万女仆的「家模式」限制（否则一旦离开工作点超过「工作范围 + 4 格」就会被传送回去），挖矿命令结束后自动恢复；手动复位（潜行右键 / `/msai auto`）会立即恢复。
- **自动轮换时绝不挖阶梯井**：只有在被指挥（`forced`）且目标为 `ore` 时才会启动，这与「自主生存时找不到矿就原地等」的设计一致。
- 关掉 `[activities] mineShafts` 可完全禁止该行为。

### 9. 三种农活：farm / sow / harvest

| 目标 | 开垦裸土 | 空耕地播种 | 收成熟作物 | 割草找种子 |
|---|---|---|---|---|
| `farm`（明确下令） | ✅ | ✅ | ❌ | ✅ |
| `farm`（自动轮换） | ❌ | ✅ | ❌ | ✅ |
| `sow` | ❌ | ✅ | ❌ | ✅ |
| `harvest` | ❌ | ❌ | ✅（留茬） | ❌ |

- 说「种地」「种田」→ 用 `farm`：**明确下令**时会开垦新地并播种（田会变大）；自动轮换轮到 farm 时只往已有耕地播种，不开垦；
- 说「只种不开垦」「别扩田了，把空地种上」→ 用 `sow`：只在已有空耕地播种；
- 说「收菜」「收成熟作物」→ 用 `harvest`：只收，收完留茬可再收；
- `sow` 与 `harvest` 不在自动轮换里；自动轮换只有 砍树 → 挖矿 → 种田（farm，只播种不开垦）→ 探索。

想把田固定住：下 `sow`；想让它继续扩：下 `farm`。


### 10. 指挥她收获成熟作物（只收不种）

把目标设成 `harvest` 之后，她只做一件事：找**已经成熟**的作物，把产物收进背包，然后把作物重置回幼苗期留在地里。

- 不翻地、不播种、不消耗种子，也不会跑去割草找种子（`farm` 也不会收成熟作物，两边不重复）；
- 一次到达会把周围一片（`farmPatchRadius`，默认 5×5）里的成熟作物一起收掉；
- 收完留茬，所以同一块田过一阵还能再收一次；
- 自动轮换里没有这个目标，所以平时她不会自己抢收，只在你明确下令时才收。

三种下达方式：

```
/msai goal harvest
```

- 对着 12 格内的她按 T 说：「保持自主生存，把目标设成 harvest，只收成熟作物」；
- `harvest` 与 `farm` 共用 `[activities] farmCrops`，没有单独开关。

现在的分工是：`harvest` 只收（留茬），`farm` 只开垦与播种，两者职责不重叠。想「收完再补种」就依次下 `harvest` → `farm`。


### 11. 指挥她盖房子（build）

只有目标被设成 `build` 时才会盖房（`/msai goal build`，或 AI 对话「盖一间小房子」）。自动轮换里没有这个目标，所以平时她绝不会自己动土。

- 蓝图固定：**5×5 地面、三格高墙、平顶、正面中间一个两格高门洞**，共 63 格；
- 材料只用**她背包里的**：木板 → 圆石/石头/石砖/深板岩砖 → 原木（有什么用什么，可以混着盖）；用完了她会**自己去砍树**补原木（背包里有镐子时也会顺手挖石头），不想让她乱跑就关 `buildGathersMaterials`；地基记在她自己的数据里（不是「家」），旧地基离她超过 64 格时会自动放弃并在她附近重新选址；
- 选址：离她 8 格内、25 列地面都是实心方块、四层空间全空、且在家园/工作范围内；找不到平地会在日志里说明；
- 进度不存计数器：她每次扫描蓝图找第一格「还是空气」的位置，所以**中途停手、重进世界、补材料回来都能接着盖**；
- 她不会把自己砌进墙里（下一格正好是她的头/脚位置时，会先走到门口外面）；
- 换目标、`/msai auto`、`/msai goal 其它目标` 都会**忘记旧地基**，下次 `build` 重新选址。

想换地方：先 `/msai auto` 再 `/msai goal build`。想看进度：`/msai status` 里的 `build site` 会显示坐标和剩余方块数。

## 配置

配置文件：`.minecraft/config/maidsurvivalai-common.toml`（首次启动后生成）。

```toml
[general]
    # 总开关
    enabled = true
    # 输出调试日志（排查问题时打开）
    debugLog = false

[activities]
    chopTrees = true
    mineOres = true
    farmCrops = true
    # 只有明确下令的 farm 才把泥土/草方块开垦成新耕地
    tillOnlyWhenOrdered = true
    # 明确下令种田时，没种子也先开垦一小片地（随后会去打草找种子）
    tillWithoutSeeds = true
    explore = true
    fightHostiles = true
    # 有弓/弩且有弹药时远程射击
    rangedWeapons = true
    # 挖矿道时插火把照明
    placeTorches = true
    # 着火时用水桶自救（水桶变成空桶）
    extinguishWithBucket = true
    # 没有种子时去打草收集种子
    gatherSeeds = true
    # 被指挥挖矿时允许开挖阶梯井找矿
    mineShafts = true
    # 被指挥建造时允许盖 5×5 小屋
    buildHouses = true
    # 建造材料用完后自己去砍树/挖石头
    buildGathersMaterials = true

[crafting]
    # 缺少目标所需工具时，自己采集材料并制作
    autoCraftTools = true
    # 3x3 工具配方需要工作台；附近没有时允许自己造一个并放下
    placeCraftingTable = true
    # 背包里有更好的材料时，把镐子换成更高一档（石 → 铁 → 钻石）
    upgradePickaxe = true

[inventory]
    # 背包快满时整理杂物（圆石/泥土/沙砾等），给矿与工具腾位置
    inventoryCleanup = true
    # 背包占用超过该百分比就触发清理
    cleanupThresholdPercent = 85
    # 杂物交给主人而不是丢地上（主人 24 格内且背包有空位时才生效）
    giveJunkToOwner = true

[routing]
    # 拒绝 AI 调用原版 switch_work_task 把女仆从自主生存切走（手动 GUI 不受影响）
    taskLock = true

[tuning]
    # 血量百分比低于该值时撤退
    retreatHealthPercent = 30
    # 每个目标的持续 tick（20 tick = 1 秒）
    goalDurationTicks = 600
    # 单次砍树最大高度
    treeHeight = 8
    # 单次挖矿最大方块数
    veinSize = 12
    # 探索半径
    exploreRadius = 16
    # 阶梯井每个方向最多挖多少步
    shaftDepth = 24
    # 到达后连带开垦/播种的半径（0 = 只做一格，2 = 5x5）
    farmPatchRadius = 2
    # 战斗多久毫无进展就放弃目标（20 tick = 1 秒）
    combatGiveUpTicks = 100
    # 放弃过的目标在这段 tick 内不再被重新选中
    combatIgnoreTicks = 200
    # 覆盖车万女仆的工作范围（默认 12）：数字越大活动范围越大，0 = 保持原版
    workRange = 32
```

修改后需要重启游戏（或重新加载世界）生效。

## 故障排查

| 现象 | 排查方向 |
| --- | --- |
| 任务列表里没有「自主生存」 | 确认车万女仆版本 ≥ 1.5.3、模组已加载（日志有 `Maid Survival AI initialized.`） |
| 女仆站着不动 | 女仆可能处于休息时段；检查是否在工作时间、工作范围是否过小、背包是否有对应工具 |
| 田一直在变大 / 想固定现有田 | 自动轮换里的 farm 已经不再开新地；若仍在扩田，说明当前处于「明确下令」的 farm（forced），用 `/msai auto` 回到自动模式，或改用 `sow` |
| 自动模式下她明明有锄头和种子却不去开荒 | 设定如此：开垦需要明确下令（`set_survival_goal` 的 `farm` 或 `/msai goal farm`）。自动轮换只往已有耕地播种，`tillOnlyWhenOrdered = false` 可恢复旧行为 |
| 田里有熟菜她却不收 | 设定如此：`farm` 只开垦播种。想收就下 `/msai goal harvest`（只收留茬），想收完再种就 `harvest` → `farm` |
| 让她收菜却顺手种上了 | 那个是 `farm` 目标（收 + 补种）；想只收不种请把目标设成 `harvest` |
| 只砍树不挖矿 | 需要背包里有镐（`autoCraftTools` 开启时会自己造）；或 `mineOres` 被关闭；或附近没有矿 |
| 没有工具就一直站着 | 检查 `crafting.autoCraftTools` 是否被关闭；工作范围里是否**既没有树也没有石头**（造工具需要原木与圆石）；背包是否已满 |
| 走到矿边停一下就走 / 原地来回 | 旧版本多个到达任务互相清目标，现已改为单一分发式到达任务，请确认使用的是 `build/libs` 里最新的 jar |
| 地上多了工作台 | 3x3 配方需要工作台。关掉 crafting.placeCraftingTable 后，只有附近 5 格内已有工作台时才会合成工具 |
| 让她挖矿却原地等 / 不往下挖 | 阶梯井只在**被指挥**时启用：通过 `set_survival_goal` 把目标设成 `ore` 并带 `forced`；同时确认 `[activities] mineShafts = true`。自动轮换模式下按设计不会挖井 |
| 挖了两步就换方向 / 停手 | 前方是水、岩浆、基岩，或下方没有实心落脚面（下面是洞穴），她会自动换向；四个方向都不安全就停手 |
| 在泥土、草方块上不挖井 | 旧版本要求「工具必须匹配方块」，而镐对泥土不算匹配。新版本只对需要正确工具的方块（矿石、石头等）做检查，软方块用镐即可挖开；确认使用的是 `build/libs` 里最新的 jar |
| 挖井挖到一半突然被传送回工作点 | 车万女仆的家模式会在离开工作点超过「工作范围 + 4 格」时把她传送回去。新版本挖井期间会临时解除该限制，命令结束后恢复；若仍出现，确认是最新 jar 且 `[activities] mineShafts = true` |
| 种田时跑到水边甚至泡在水里 | 水方块也属于「可替换」，旧版本会把水下的耕地当成可播种。新版本要求上方必须是可替换**且不是液体**的方块；确认使用的是最新 jar |
| 造了木镐却不挖石头 | 石制工具需要圆石；确认工作范围内有石头/深板岩露头，且 `mineOres` 或补给流程未被其它更高优先级行为（战斗/撤退）长期打断 |
| 不战斗 | 需要主手/背包里有武器（带攻击力属性的物品）；`fightHostiles` 是否关闭；目标是否被车万女仆攻击忽略规则排除 |
| 挖阶梯井挖几格就爬上来、换个地方再挖 | 旧版本挖井时关掉了家模式，跟随行为会因「离主人超过工作范围 - 2 格」把她拽回地表；新版本下井后加大跟随判定的半径，并且一旦开始下挖就暂停远处矿石搜索（只挖新露出的矿）。确认用的是最新 jar，且 `debugLog = true` 时日志里能看到连续的 `dug shaft step at ...` |
| 想让她的活动范围更大 | `[tuning] workRange`（默认 32，0 = 保持车万女仆原值）会在启动时覆盖车万女仆的 `MaidWorkRange`，改完要重启游戏 |
| 有弓/弩却还是冲上去近战 | 需要背包里**有箭**（弩也可用副手烟花）才会走远程；另外 `[activities] rangedWeapons` 必须为 `true`，而且目标要进入比她武器射程稍大的范围 |
| 挖矿道里还是漆黑、不插火把 | 确认 `[activities] placeTorches = true`，并且背包里确实有火把；亮度 ≥ 9 的段落按设计不会浪费火把 |
| 着火后只会跑、不会自救 | 需要背包里**有 WATER_BUCKET**（水桶会变成空桶）；`[activities] extinguishWithBucket = true`；手持车万女仆灭火器时走的是原版灭火行为 |
| 她对着够不到的怪僵住 / 一直站在原地射远处的东西 | 现在有超时放弃了：`[tuning] combatGiveUpTicks`（默认 100 tick ≈ 5 秒）内看不见目标、近战贴不上去、目标跑出工作范围或超过 20 格，就会丢掉目标；`combatIgnoreTicks` 决定多久内不再选它。若仍僵持，确认是最新 jar |
| 一直撤退 | 血量低于阈值且附近有威胁，属正常行为；可调低 `retreatHealthPercent` 或先治疗女仆 |
| 破坏方块没有掉落 | 掉落会被直接放进女仆背包；背包满了才会掉在地上 |
| 背包满了、东西一直掉在地上 | 确认 `[inventory] inventoryCleanup = true`。她会按 `cleanupThresholdPercent` 清理圆石、泥土、沙砾、凝灰岩等杂物，并优先塞进你的背包（`giveJunkToOwner`）；你不在 24 格内或你的背包也满了才会掉地上。矿石、工具、武器、食物、原木、木板、种子永远不会被丢 |
| 刚造好的工具出现在地上 | 说明当时背包一个空位都没有，且你不在附近接收杂物；开启 `inventoryCleanup` 并调低 `cleanupThresholdPercent` 可以避免 |
| 她把自己丢的杂物又捡回来 | 旧版本没有拾取守卫。新版本丢出的杂物会被标记，女仆不会捡（玩家仍可捡走）；确认使用的是最新 jar |
| 我说「去挖矿」她却切成「空闲」 | 模型误用了原生 `switch_work_task`。新版本默认锁定该工具，会拒绝切换并引导模型改用 `set_survival_goal`；若你手动 `/msai unlock` 过，用 `/msai lock` 锁回去，或 `/msai auto` 直接复位 |
| AI 回复「不能切换任务」或「已锁定」 | 这是任务锁定在生效：她要留在自主生存上。想让她换成别的原版任务，先 `/msai unlock`，或直接在女仆界面里切换 |
| 锁定后 AI 还是把她切走了 | 确认 `[routing] taskLock = true`，并检查是否有其它模组也注册了 `switch_work_task`（后注册者会覆盖本模组）。可用 `/tlm ai_chat tool` 查看工具列表 |
| 挖阶梯井时挖两格就爬出来、换个地方再挖两格 | 旧版本每 40 秒会「恢复家模式」，随后 `SchedulePos` 把她往工作点带，于是每次只挖一步。现在只要挖矿指令还在，家模式就一直保持解除，挖到 `/msai auto` 或换目标为止 |
| 下令种田她却只站着（背包没种子） | 旧版本没有种子就不开垦。现在明确下令时会先开垦一小片（`[activities] tillWithoutSeeds`），再去打草找种子；找不到草时她会在工作范围里游走等待 |
| 房子没有门、屋顶是实心的、墙矮了一截 | 这是旧版本蓝图参数顺序写错的 bug（`isShell(dx, y, dz)` 应为 `isShell(dx, dz, y)`），新版本已修 |
| 下令建房她却站着不动 | 日志里会有 `could not find a flat 5x5 spot to build on`：附近 8 格内没有 25 列都平整的空地，先清一块地或换个位置 |
| 换地方后下建造令她又跑回原来的地方 | 旧地基离她超过 64 格时会自动换新址（`debugLog` 里是 `too far away now, looking for a new one`）；距离不到 64 格时请先 `/msai auto` 再 `/msai goal build` 清掉旧地基 |
| 房子盖到一半停了 | 先看 `buildGathersMaterials` 是否为 `true`：为真时她会自己去砍树补材料；附近没有树/石头、或者她手上没有工具又砍不动树时才会真的停下来，补材料后继续且进度不用重来 |
| 她盖的房子挡路了 | 换目标只会忘记旧地基，**不会拆**已盖的方块，需要你自己拆 |
| `/msai` 提示找不到女仆 | 命令只作用于 16 格内、属于你、最近的那只女仆；先走近她再执行 |
| 想让女仆立刻换目标 | 用 AI 工具 `set_survival_goal`，或把 `goalDurationTicks` 调小 |
| AI 工具不生效 | 车万女仆的 AI 聊天需要配置 LLM 站点与模型；工具列表只在 AI 已启用时可见 |

开启 `debugLog = true` 后，日志中会出现 `[MaidSurvivalAI]` 前缀的行为记录（目标切换、撤退目标、探索目标、头脑行为数量等）。

## 从源码构建

```bat
cd D:\MCDev\MaidSurvivalAI
gradlew.bat build
```

产物：`build/libs/maidsurvivalai-1.0.0.jar`。

- 依赖 `libs/touhou_little_maid-1.5.3.jar`（通过 `flatDir` 引用并在编译期 deobf 到 official 映射）。
- 需要 JDK 17（`build.gradle` 使用 `java.toolchain.languageVersion = 17`）。

### 本机构建说明（目录权限特例）

当前这台机器上 `D:\MCDev\MaidSurvivalAI` 及其子目录的 ACL 只给当前用户「写入」权限，
没有「删除」权限。Gradle 清理默认 `build/` 目录时会失败，报错类似：

```
java.io.IOException: Unable to delete directory '...\build\tmp\compileJava\compileTransaction\stash-dir'
```

为此项目根目录提供了 `build-local.init.gradle`，把构建输出重定向到当前用户可完全控制的
`gradle-build/` 与 `gradle-cache/`：

```bat
gradlew.bat build -I build-local.init.gradle --project-cache-dir gradle-cache
```

构建完成后把 `gradle-build/libs/maidsurvivalai-1.0.0.jar` 复制到 `build/libs/` 即可。
在权限正常的机器上（或以管理员身份运行命令行）直接执行 `gradlew.bat build` 即可，
产物仍在 `build/libs/`，不需要 init 脚本。

## 目录结构

```
├── MaidSurvivalAI.java              模组入口，注册配置
├── MaidSurvivalAIExtension.java     @LittleMaidExtension：任务、数据、AI 工具与上下文注册
├── SurvivalConfig.java              配置项
├── survival/
│   ├── SurvivalGoal.java                生存目标枚举
│   ├── SurvivalState.java               目标状态（Codec 序列化）
│   ├── SurvivalData.java                TaskDataKey 持久化封装
│   ├── SurvivalLogic.java               无状态决策辅助（工具、威胁、撤退判断）
│   ├── SurvivalTool.java                工具族（斧/镐/锄/锹/剑）与配方形状
│   ├── ToolCrafting.java                自制工具：材料清点、配方模拟、工作台放置
│   ├── InventoryCleanup.java            背包整理：杂物交给主人 / 掉落兜底、登记掉落物防捡回
│   ├── CombatTracker.java               战斗卡住时放弃目标（目标离开范围、长时间看不到、近战追不上）
│   ├── HouseBlueprint.java              建造指令的小屋几何（5×5 地基、三层墙、平屋顶），进度直接回读世界状态
│   └── task/
│       ├── MaidSurvivalStrategyTask.java     目标轮换与自动换工具
│       ├── MaidSurvivalCraftTask.java        缺工具时规划补给并恢复原目标
│       ├── MaidSurvivalRetreatTask.java      低血量撤退
│       ├── MaidSurvivalExploreTask.java      范围内探索
│       ├── MaidSurvivalArriveTask.java       统一到达分发（砍/挖/采/种）
│       ├── MaidSurvivalDigShaftTask.java     被指挥挖矿时开挖阶梯井
│       ├── MaidSurvivalHarvest.java          砍树 / 挖矿 / 采石 / 收获与补种的落地动作
│       ├── MaidSurvivalMoveTask.java         移动行为：工作范围放大后把水平搜索限制在 16 格
│       ├── MaidSurvivalBowShootTask.java     只对弓生效的远程攻击行为，弩仍交给原版弩行为
│       ├── MaidSurvivalBuildTask.java        按 HouseBlueprint 逐块搭房子，仅在持有建造指令时运行
│       └── MaidSurvivalExtinguishTask.java   用随身水桶给自己灭火（桶变成空桶）
├── event/MaidInteractHandler.java   潜行右键恢复自动模式
├── event/PickupGuard.java           阻止女仆把自己丢掉的杂物又捡回来
├── event/CombatWatchHandler.java    对处于自主生存任务的女仆每 tick 驱动一次战斗监视
├── event/HomeModeGuard.java         女仆被切走任务时，把挖矿期间临时关闭的家模式限制补回来
├── event/MaidWorkRangeSetup.java    改写女仆工作范围配置项以扩大工作区
├── command/MaidSurvivalCommand.java /msai 命令：复位 / 状态 / 目标 / 锁定
├── task/MaidSurvivalTask.java       自主生存任务：组装全部 Brain 行为
└── ai/
    ├── SurvivalStatusTool.java          AI 工具：查询状态
    ├── SurvivalGoalTool.java            AI 工具：设置目标
    ├── LockedWorkTaskTool.java          覆盖 switch_work_task：锁定后拒绝把女仆切走
    └── SurvivalContexts.java            AI 上下文分类与条目

src/main/resources/
├── META-INF/mods.toml               模组元数据：依赖与显示名
├── pack.mcmeta                      资源包描述
└── assets/maidsurvivalai/lang/      en_us.json / zh_cn.json 语言条目
```

设计说明与《车万女仆》1.5.3 接口调研见 `MaidSurvivalAI/docs/AI-API-分析.md`。

## 已知限制

- 建造只有一种蓝图（5×5、三格高、平顶、单门洞），不会开窗、不会搭斜屋顶、不会做内饰；材料按 木板 → 圆石系 → 原木 的顺序取用，可以混搭；
- 建房期间如果她自己站进了下一格要放方块的位置，会先走到门外再继续，不会把自己砌进墙里；
- 不修改女仆的 YSM 模型、皮肤与外观，相关设置完全由 YSM 决定。
- 战斗只使用近战武器与盾牌；不会主动使用弓、弩、三叉戟。
- 不会自动喂食（进食由车万女仆的原版工作餐行为处理）。
- 打草得到的种子是概率掉落，可能要在草地来回割一阵才能集齐；没有草也没有种子时她会等目标轮换。
- 「把杂物交给主人」只在同一维度、24 格内、且你的背包有空位时生效；否则退回掉在地上。
- 自制工具覆盖原版木/石/铁/钻石四个等级的工具配方（斧、镐、锄、锹、剑），不会合成模组新增工具，也不会使用熔炉、铁砧等需要界面的配方。
- 自动放置的工作台不会被回收，属于消耗性投入。
- 只会挖「当前镐能够掉落物品」的矿石：手持木镐时跳过铁、金、红石、钻石、绿宝石矿，避免挖掉却不掉落物。
- 木镐升级石镐只在「背包里已有 3 个圆石类材料」或「周围 8 格内能看到石头/深板岩」时才启动，避免在纯草原上无限找石头。
- 铁锭/钻石不会自己生产：升级到铁镐要求背包里**已有 3 个铁锭**（她没有熔炉冶炼逻辑），升钻石同理；把铁锭或钻石放进她背包后她会自己换。
- 只会自动升级镐子；斧、锄、铲、剑做出一把后不再换档，但你给她的更好工具她会优先拿在手上。
- 阶梯井只挖台阶式下降，不挖垂直井；每步都会检查岩浆/水/基岩与落脚面，宁可换向也不冒险。
- 阶梯井期间会临时关闭女仆的「家模式」限制，命令结束后恢复；如果她在挖掘途中被切到其它任务，兜底守卫会在约 5 秒内把限制装回去。
- 阶梯井挖出的空间不会再回填；挖到深处后，掉落物直接进背包，背包满则掉在地上。
- 任务锁定只覆盖 AI 的 `switch_work_task` 调用，不阻止玩家手动切换任务，也不阻止其它模组直接调用 `EntityMaid#setTask`。
- 若另一个模组也以 `switch_work_task` 为 id 注册工具，注册顺序靠后者会覆盖本模组的包装实现。
- 挖阶梯井时一旦开始下挖就会暂停「找远处矿石」，只挖挖开处新露出的矿；换目标或命令结束后恢复。
- `[tuning] workRange` 会覆盖车万女仆自己的 `MaidWorkRange`（写进 TLM 的配置文件），设成 0 才会完全保持原值。
- 探索是「范围内随机可达点」，不是长距离地图探索。
- 未实现自动躲避岩浆/悬崖等危险地形的专门逻辑（依赖原版寻路）。
