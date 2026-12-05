<div align="center">

# MaidSurvivalAI

A Minecraft Forge mod that gives the maids of Touhou Little Maid the ability to **survive on their own**.

[![English](https://img.shields.io/badge/Language-English-2f81f7?style=flat-square)](README.md)
[![简体中文](https://img.shields.io/badge/Language-%E7%AE%80%E4%BD%93%E4%B8%AD%E6%96%87-e63946?style=flat-square)](README_zh.md)

</div>

> Download: https://github.com/Carlos-2564/MCDev/releases

Under the **Self-Survival** task a maid rotates her goals on her own: chop trees → mine → farm → explore. She picks up a weapon when hostile mobs show up, and withdraws first when her health gets low. Every behavior reuses Touhou Little Maid's own Brain / pathfinding / combat systems — nothing that already exists is re-implemented.

- Minecraft 1.20.1
- Forge 47.4.28 (Forge ≥ 47.4.28 required)
- Touhou Little Maid 1.5.3 (hard dependency, ≥ 1.5.3 required)
- Mod ID: `maidsurvivalai`
- Package: `com.maidsurvivalai`

## Features

| Capability | Description |
| --- | --- |
| Chop trees | Finds nearby logs, walks up to the tree and fells the whole trunk at once (8 blocks high at most by default); drops go straight into her inventory. |
| Mine ores | Finds nearby ores, walks up to the vein and mines the entire vein in a chain (12 blocks at most by default). |
| Stairwell mining | **Only when you explicitly order mining** (the AI tool `set_survival_goal` with `ore`, or the forced goal after a sneak right-click) does she dig a stairwell shaft down to look for ores; the automatic rotation never digs, and if nothing can be found she waits in place. |
| Farm | When explicitly ordered she tills new ground and plants seeds; **even without seeds she first tills a small patch**, then cuts grass to get seeds and plants (`tillWithoutSeeds`). The `farm` goal inside the automatic rotation only plants on existing farmland and never tills; mature crops belong to `harvest`. |
| Sow only (`sow`) | Plants **only on existing empty farmland** and never turns dirt into new farmland; handy when you do not want the field to keep growing. Without seeds she goes to cut grass for them. |
| Harvest (`harvest`) | Only when the goal is explicitly set to `harvest` does she go and harvest mature crops: she puts the produce in her inventory and leaves the crops in the ground reset to seedlings (so the same field can be harvested again), and she does **not** till, plant or spend seeds. It is not part of the automatic rotation, so she never goes harvesting on her own. |
| Build a house (`build`) | **Only when you explicitly order a build** does she use the planks / cobblestone / logs in her inventory to build a 5×5, three-block-high flat-roofed hut with a doorway; the automatic rotation never builds. She finds flat ground herself, positions herself, places blocks one by one, and stops to wait for you to supply materials when she runs out. |
| Explore | Wanders to random reachable points inside her home / work range. |
| Combat | When a hostile mob is nearby and she holds a weapon, she fights back with the vanilla melee AI. |
| Ranged combat | When holding a bow/crossbow and carrying arrows (a crossbow may also use off-hand fireworks) she keeps her distance and shoots: repositioning, strafing, drawing the bow, with arrows consumed by vanilla rules; without ammo she falls back to melee. |
| Torch lighting | While digging a stairwell, if the tunnel gets dark (light level < 9) and she has torches in her inventory, she places one on the tunnel wall before continuing. |
| Putting herself out | When she is on fire and has a water bucket, she douses herself with it (the bucket becomes empty); when holding Touhou Little Maid's fire extinguisher she also goes to save her owner and nearby pets. |
| Retreat | When health drops below a threshold (30% by default) and threats remain nearby, she leaves combat and withdraws to a distance. |
| Combat give-up timeout | She will not stalemate forever on a target she cannot reach: if for `combatGiveUpTicks` in a row she cannot see the target, cannot close to melee, the target leaves her work range, or it flies too far away, she drops the target and will not pick it again for a while. |
| Auto tool switch | Before executing a goal she automatically moves an axe, pickaxe, hoe or weapon from her inventory to her main hand. |
| Self-crafted tools | When the tool a goal needs is neither in hand nor in the inventory, she works out the materials herself: punch logs by hand → planks → crafting table → wooden pickaxe → mine cobblestone → stone tools. She crafts directly when the materials suffice, and gathers first when they do not. |
| Pickaxe upgrades | A wooden pickaxe automatically upgrades to stone; when iron ingots / diamonds are in her inventory the stone pickaxe upgrades to iron and the iron pickaxe to diamond (`upgradePickaxe`), and the highest-tier pickaxe is kept in hand. |
| Tilling and planting | With a hoe in hand and seeds in her inventory, she tills dirt / grass blocks into farmland and plants immediately; on reaching a point she tills / replants a whole patch around it (radius 2, i.e. 5×5, configurable), harvesting existing mature crops before replanting. |
| Return after resupply | While crafting tools she temporarily switches to the internal `gather` goal and automatically returns to her previous goal afterwards, so the original goal is never lost. |
| Cutting grass for seeds | When the farm goal has no seeds, she cuts grass, tall grass and ferns to recover wheat seeds from the drops; cutting grass does not consume hoe durability. |
| Inventory cleanup | When her inventory gets full she hands junk such as cobblestone, dirt, gravel and tuff **to her owner** (within 24 blocks); only when the owner is away or also full does it drop on the ground. Ores / tools / weapons / food / logs / planks / **seeds are never thrown away**. |
| Goal rotation | Each goal lasts 600 ticks (30 seconds) by default, then she automatically switches to the next enabled goal. |
| Natural-language control | Through Touhou Little Maid's AI chat you can query her status or set her goal in natural language (an LLM must be configured). |
| Task lock | On by default: the AI can no longer use the vanilla `switch_work_task` to move her away from "Self-Survival" (switching manually in the GUI is unaffected). |
| Work range | On startup her work range is expanded from Touhou Little Maid's 12 to 32 blocks (`[tuning] workRange`), so gathering, farming and exploring can go further; 0 keeps the vanilla value. |

## Installation

1. Install Minecraft 1.20.1 + Forge 47.4.28 (or a higher 47.x).
2. Put **Touhou Little Maid 1.5.3** and `maidsurvivalai-1.0.0.jar` into `.minecraft/mods/`.
3. Launch the game. If you reach the main menu, the installation worked; the log will contain `Maid Survival AI initialized.`

## Usage

### 1. Put the maid into Self-Survival mode

Open the maid GUI by interacting with her → go to the **Tasks** page → select **"Self-Survival"** (the icon is an iron axe).

After the switch she starts acting automatically during her work hours (`Work` activity). Note:

- She only works during **work hours**; during rest time she rests according to the vanilla schedule.
- Her searching and movement are limited to her **home / work range** — she will not run far away.
- To keep her in one area, bring her "home" first and constrain her with the work range.

### 2. Back to automatic mode (sneak + right-click)

After pinning her goal with the AI (for example to make her focus on chopping trees), you can hand control back to her by **sneaking (Shift) and right-clicking her with an empty hand**: the chat bar reports "restored automatic survival mode", she picks a new goal within 2 seconds and goes back to the `chop trees → mine → farm → explore` rotation.

This is a local reset channel that does not depend on any large language model; it runs on the server side and works in single player and on servers (it only applies to the maid's owner, with an empty main hand, and does not interfere with feeding, equipping, taming or other interactions).

If the AI previously switched her to "Idle" or another task, this also **re-attaches the Self-Survival task** — no need to open the GUI.

### 3. The `/msai` command (deterministic reset)

If you prefer not to sneak right-click, use the command (it targets the nearest maid within 16 blocks that belongs to you):

| Command | Effect |
| --- | --- |
| `/msai auto` | Switch back to the Self-Survival task + clear the forced goal, restoring the automatic rotation. |
| `/msai status` | Print the current goal, health, inventory, tool plan and the **current work-task UID**. |
| `/msai goal ore` | Switch back to the task and force the goal to `ore` (also `wood` / `farm` / `sow` / `harvest` / `explore` / `build` / `idle` / `auto`). |
| `/msai lock` | Lock: the AI may not move this maid from Self-Survival to another task (this is the default). |
| `/msai unlock` | Unlock: let the AI call the vanilla task switch again (use it when you really want her to do another job). |

### 4. Task lock: keeping the AI from switching her away

A model that mistakenly calls `switch_work_task` replaces her whole work task (most often with "Idle"), and every Self-Survival behavior stops with it. **Task lock** is therefore enabled by default:

- While the maid is on the Self-Survival task, any AI call to `switch_work_task` that targets another task is **rejected** and returns a hint telling the model to call `set_survival_goal` instead — usually the model corrects itself within the same turn.
- The lock **only intercepts AI tool calls**: switching tasks manually in the maid GUI, feeding, changing clothes and `/msai auto` all work as before and are never blocked.
- `/msai unlock` temporarily allows it (for example when you do want the AI to send her fishing), and `/msai lock` locks it again; `/msai status` shows the current lock state.
- The config option `[routing] taskLock` is the global master switch; with it off the lock mechanism is disabled entirely.

How it is implemented: Touhou Little Maid registers its built-in tools first and then walks the extensions, and `ToolRegister#register` does a plain `put`, so this mod registers a wrapper under the same tool id (`switch_work_task`) and delegates everything else to the original implementation.

### 5. Goals and status

Goals rotate in a fixed order: `chop trees → mine → farm → explore`, and goals disabled in the config are skipped. The current goal is stored in the maid's persistent data, so it survives quitting and rejoining the game.

`sow` (plant only), `harvest` (harvest mature crops only) are **not in the rotation sequence** and can only be set through `/msai goal sow`, `/msai goal harvest`, the AI tool `set_survival_goal` or the hint after a sneak right-click; `gather` (resupplying herself with tools) is an internal goal that players cannot set.

### 6. Natural-language control (optional)

This project plugs into Touhou Little Maid's native AI chat system to reach a large language model and does not implement an LLM layer of its own. A working LLM endpoint and model must be configured in Touhou Little Maid's AI settings first.

Registered AI tools:

| Tool | Parameters | Effect |
| --- | --- | --- |
| `query_survival_status` | none | Returns the current goal, health, hunger, main-hand item, whether she has seeds, nearby threats, etc. |
| `set_survival_goal` | `goal` (`wood` / `ore` / `farm` / `sow` / `harvest` / `explore` / `build` / `idle` / `auto`), `entity_id` (optional) | Forces the survival goal; `auto` restores the automatic rotation. The call automatically re-attaches the Self-Survival task to the maid. |

> ⚠️ **Things to know when giving the AI orders**: Touhou Little Maid also has a native tool `switch_work_task`, which switches the **work task itself**. In earlier versions a model hearing "go mining" would misuse it to switch the maid to "Idle", stopping Self-Survival completely. There are now four layers of protection:
>
> 1. **Task lock (hard block)**: this mod overrides `switch_work_task` under the same tool id, so while the maid is on Self-Survival and locked, an AI attempt to move her to another task is refused outright with a hint to "use `set_survival_goal` instead", which the model usually follows within the same turn;
> 2. The prompt context of `survival_status` now includes routing rules (when the work task is Self-Survival, gathering instructions must use `set_survival_goal`, not `switch_work_task`);
> 3. The tool description of `set_survival_goal` states the same rule, and **executing it automatically re-attaches the Self-Survival task**;
> 4. If she was switched away anyway (for example after you unlocked it manually), `/msai auto` or a sneak right-click resets everything in one step.

### 7. Connecting a large language model such as DeepSeek

Touhou Little Maid 1.5.3 ships full AI chat support; this mod only adds two entries to its tool table. To enable it:

1. In `Mods → Touhou Little Maid → Config → AI` on the main screen (or the AI config under `config/touhou_little_maid/`) make sure `llmEnabled = true`.
2. Site config file: `config/touhou_little_maid/sites/llm.json`. A default site is written on first launch, and it contains `deepseek`:
   - `url`: `https://api.deepseek.com/chat/completions`
   - `models`: `deepseek-v4-flash`, `deepseek-v4-pro`
   - Fill in your own `secretKey` (requested from the DeepSeek console) and set `enabled = true`
3. In game, walk within 12 blocks of the maid (`maidCanChatDistance`) and **press the chat key T while looking at her** to open the AI chat screen; voice input defaults to the X key.
4. After editing the site file, run `/tlm ai_chat reload` in game to reload; `/tlm ai_chat tool` lists the registered tools (you should see `query_survival_status` and `set_survival_goal`), and `/tlm ai_chat context` shows the context categories.

Registered AI context categories:

- `survival_status` (added to the prompt automatically): `survival_goal`, `survival_summary`, `survival_tool_plan`
- `survival_threat` (queried on demand through `query_game_context`): `nearby_monster`, `combat_readiness`

Example conversations: "What are you doing right now?", "Go chop some trees", "Are there monsters nearby?", "Don't fight, go home and stay there", "Go mining" (she digs her own stairwell shaft down).

### 8. Ordering her to mine: she digs her own stairwell

Once the goal is forced to `ore`, if no ore is exposed inside her work range she digs a stairwell shaft down:

- Each step digs two blocks (one at foot height in front + one below it), producing stairs she can walk up and down, and she **never digs a 1×1 vertical shaft** (she could not climb out and would take fall damage).
- A shaft runs at most `shaftDepth` steps in one direction (24 by default), then she turns to another direction; if all four directions are unsafe she stops and (with `debugLog`) logs the reason.
- Ores exposed by the dug-out space are mined immediately — once she is deep, the maid's "restricted area" is a 3D distance, so the regular ore search cannot find them.
- **She does not dig a shaft when there is an ore right next to her**: before starting she checks for ore within 5 blocks that her current pickaxe can harvest and that she can walk to; if there is one she mines it, and only starts digging when nothing is reachable.
- Lava, water, bedrock or a missing solid footing (a cave underneath) makes her change direction automatically; she will not mindlessly mine blocks the pickaxe cannot drop.
- While the shaft is being dug Touhou Little Maid's "home mode" restriction is lifted temporarily (otherwise leaving the work point by more than "work range + 4" blocks would teleport her back), and it is restored as soon as the mining order ends; a manual reset (sneak right-click / `/msai auto`) restores it immediately.
- **The automatic rotation never digs a shaft**: it only starts when she is commanded (`forced`) with the `ore` goal, which matches the "wait in place when no ore is found" design of Self-Survival.
- Turning off `[activities] mineShafts` disables the behavior completely.

### 9. The three farm goals: farm / sow / harvest

| Goal | Till bare dirt | Plant on empty farmland | Harvest mature crops | Cut grass for seeds |
|---|---|---|---|---|
| `farm` (explicit order) | ✅ | ✅ | ❌ | ✅ |
| `farm` (automatic rotation) | ❌ | ✅ | ❌ | ✅ |
| `sow` | ❌ | ✅ | ❌ | ✅ |
| `harvest` | ❌ | ❌ | ✅ (leaves stubble) | ❌ |

- Saying "farm the land" → use `farm`: when **explicitly ordered** it tills new ground and plants (the field grows); when the automatic rotation reaches farm it only plants on existing farmland and does not till;
- Saying "plant only, do not expand" → use `sow`: plants only on existing empty farmland;
- Saying "harvest the crops" → use `harvest`: harvest only, and the stubble makes the field harvestable again later;
- `sow` and `harvest` are not part of the automatic rotation; the rotation is only chop trees → mine → farm (only planting, no tilling) → explore.

To freeze the field size: order `sow`; to keep it growing: order `farm`.

### 10. Ordering a harvest (harvest only, no planting)

With the goal set to `harvest` she does exactly one thing: find **already mature** crops, put the produce into her inventory, and reset the crops to seedlings in the ground.

- She does not till, does not plant, does not spend seeds, and does not run off to cut grass for seeds (`farm` does not harvest mature crops either, so the two never overlap);
- On reaching a point she harvests the mature crops in the whole patch around her (`farmPatchRadius`, 5×5 by default);
- The stubble stays, so the same field can be harvested again later;
- The goal is not in the automatic rotation, so she never harvests on her own — only when you explicitly order it.

Three ways to order it:

```
/msai goal harvest
```

- Press T within 12 blocks of her and say: "keep self-survival, set the goal to harvest, only harvest mature crops";
- `harvest` shares `[activities] farmCrops` with `farm` and has no separate switch.

The division of labor is now: `harvest` only harvests (leaving stubble), `farm` only tills and plants — the two do not overlap. For "harvest and then replant", order `harvest` → `farm` in sequence.

### 11. Ordering her to build a house (build)

She only builds when the goal is set to `build` (`/msai goal build`, or "build a small house" in AI chat). The goal is not in the automatic rotation, so she never breaks ground on her own.

- Fixed blueprint: **5×5 floor, three-block-high walls, flat roof, one two-block-high doorway in the middle of the front**, 63 blocks in total;
- Materials come **only from her inventory**: planks → cobblestone / stone / stone bricks / deepslate bricks → logs (whatever is available, mixing is fine); when she runs out she **goes to chop trees for logs herself** (and mines stone if she carries a pickaxe) — turn off `buildGathersMaterials` if you do not want her wandering; the foundation is remembered in her own data (not the "home"), and a foundation more than 64 blocks away is abandoned automatically and a new site is picked near her;
- Site selection: within 8 blocks of her, 25 solid columns of ground, four layers of clear space, and inside her home / work range; if nothing is found the reason is written to the log;
- Progress is not stored as a counter: every pass she scans the blueprint for the first block that is "still air", so **pausing halfway, rejoining the world or coming back with more materials all resume the same build**;
- She will not wall herself in (when the next block is exactly at her head or feet she walks out through the doorway first);
- Changing the goal, `/msai auto` or `/msai goal <other goal>` all **forget the old foundation**, and the next `build` picks a new site.

To move the site: `/msai auto` and then `/msai goal build`. To check progress: the `build site` line in `/msai status` shows the coordinates and the number of remaining blocks.

## Configuration

Config file: `.minecraft/config/maidsurvivalai-common.toml` (created on first launch).

```toml
[general]
    # Master switch
    enabled = true
    # Emit debug logs (turn on when diagnosing problems)
    debugLog = false

[activities]
    chopTrees = true
    mineOres = true
    farmCrops = true
    # Only an explicitly ordered farm turns dirt/grass into new farmland
    tillOnlyWhenOrdered = true
    # When farming is explicitly ordered, till a small patch even without seeds (grass is cut for seeds afterwards)
    tillWithoutSeeds = true
    explore = true
    fightHostiles = true
    # Shoot from range when a bow/crossbow and ammo are available
    rangedWeapons = true
    # Place torches for light while digging a tunnel
    placeTorches = true
    # Put herself out with a water bucket when on fire (the bucket becomes empty)
    extinguishWithBucket = true
    # Cut grass to collect seeds when there are none
    gatherSeeds = true
    # Allow digging a stairwell shaft when ordered to mine
    mineShafts = true
    # Allow building a 5×5 hut when ordered to build
    buildHouses = true
    # Chop trees / mine stone for more materials when building materials run out
    buildGathersMaterials = true

[crafting]
    # Gather materials and craft the tool a goal needs when it is missing
    autoCraftTools = true
    # 3x3 tool recipes need a crafting table; allow crafting and placing one when there is none nearby
    placeCraftingTable = true
    # Upgrade the pickaxe to a higher tier when better materials are in the inventory (stone → iron → diamond)
    upgradePickaxe = true

[inventory]
    # Tidy junk (cobblestone/dirt/gravel, ...) when the inventory gets full, to make room for ores and tools
    inventoryCleanup = true
    # Clean up once inventory usage exceeds this percentage
    cleanupThresholdPercent = 85
    # Hand junk to the owner instead of dropping it (only when the owner is within 24 blocks and has free slots)
    giveJunkToOwner = true

[routing]
    # Reject AI calls to the vanilla switch_work_task that move the maid off Self-Survival (manual GUI switching is unaffected)
    taskLock = true

[tuning]
    # Retreat when health percentage falls below this value
    retreatHealthPercent = 30
    # Duration of each goal in ticks (20 ticks = 1 second)
    goalDurationTicks = 600
    # Maximum tree height chopped in one go
    treeHeight = 8
    # Maximum number of blocks mined from one vein
    veinSize = 12
    # Exploration radius
    exploreRadius = 16
    # Maximum steps per direction in a stairwell shaft
    shaftDepth = 24
    # Radius of the patch tilled/planted after arriving (0 = single block, 2 = 5x5)
    farmPatchRadius = 2
    # How long combat may make no progress before the target is dropped (20 ticks = 1 second)
    combatGiveUpTicks = 100
    # Ticks during which a dropped target is not picked again
    combatIgnoreTicks = 200
    # Override Touhou Little Maid's work range (default 12): higher means a larger area, 0 = keep the vanilla value
    workRange = 32
```

Changes take effect after restarting the game (or reloading the world).

## Troubleshooting

| Symptom | What to check |
| --- | --- |
| "Self-Survival" is missing from the task list | Make sure Touhou Little Maid is ≥ 1.5.3 and the mod is loaded (the log shows `Maid Survival AI initialized.`) |
| The maid stands still | She may be in her rest hours; check that it is work time, that the work range is not too small, and that she has the matching tool |
| The field keeps growing / you want to freeze it | `farm` in the automatic rotation no longer tills new ground; if it still grows you are on an *explicitly ordered* `farm` (forced), so use `/msai auto` to return to automatic mode or switch to `sow` |
| In automatic mode she has a hoe and seeds but does not till | By design: tilling needs an explicit order (`farm` through `set_survival_goal` or `/msai goal farm`). The rotation only plants on existing farmland; `tillOnlyWhenOrdered = false` restores the old behavior |
| Mature crops are in the field but she does not harvest | By design: `farm` only tills and plants. Order `/msai goal harvest` to harvest (leaving stubble), or `harvest` → `farm` to harvest and then replant |
| Asked her to harvest but she also planted | That was the `farm` goal (harvest + replant); set the goal to `harvest` to harvest only |
| Only chops trees, never mines | She needs a pickaxe in her inventory (with `autoCraftTools` on she crafts one); or `mineOres` is off; or there is no ore nearby |
| Stands still when she has no tools | Check whether `crafting.autoCraftTools` is off; whether the work range has **neither trees nor stone** (tools need logs and cobblestone); whether the inventory is full |
| Walks to an ore, pauses, then leaves / paces back and forth | Older versions had several arrive tasks clearing each other's goal; this is now a single dispatching arrive task — make sure you run the newest jar from `build/libs` |
| A crafting table appeared on the ground | 3x3 recipes need a crafting table. With `crafting.placeCraftingTable` off she only crafts when a table is already within 5 blocks |
| Ordered mining but she waits in place / does not dig down | Stairwell mining only runs when **commanded**: set the goal to `ore` through `set_survival_goal` with `forced`, and check `[activities] mineShafts = true`. The automatic rotation never digs, by design |
| Digs two steps then changes direction / stops | Water, lava or bedrock ahead, or no solid footing below (a cave underneath); she turns around automatically and stops when all four directions are unsafe |
| Does not dig a shaft on dirt or grass | Older versions required the tool to "match" the block, and a pickaxe does not match dirt. Current versions only enforce the tool for blocks that need one (ores, stone, ...); soft blocks can be dug with a pickaxe — make sure you run the newest jar |
| Teleported back to the work point halfway through a shaft | Touhou Little Maid's home mode teleports her back when she is more than "work range + 4" blocks from the work point. Current versions lift that restriction while the shaft is being dug and restore it when the order ends; if it still happens, check that you run the newest jar with `[activities] mineShafts = true` |
| Walks to the water's edge, or even into the water, while farming | Water blocks count as "replaceable", so older versions treated farmland under water as plantable. Current versions require the block above to be replaceable **and not a liquid** — make sure you run the newest jar |
| Crafted a wooden pickaxe but does not mine stone | Stone tools need cobblestone; check that stone/deepslate is exposed inside the work range and that `mineOres` or the resupply routine is not being interrupted for long by higher-priority behavior (combat/retreat) |
| Does not fight | She needs a weapon (an item with an attack attribute) in hand or in her inventory; check `fightHostiles`; and whether the target is excluded by Touhou Little Maid's attack-ignore rules |
| Climbs out after a few blocks of shaft, digs elsewhere | Older versions disabled home mode while digging, so the follow behavior dragged her back to the surface when she was "more than work range - 2 blocks from the owner"; current versions widen the follow radius underground and pause the distant ore search once digging starts (she only mines newly exposed ores). Make sure you run the newest jar; with `debugLog = true` the log shows consecutive `dug shaft step at ...` lines |
| Want a larger activity range | `[tuning] workRange` (32 by default, 0 = keep Touhou Little Maid's value) overrides `MaidWorkRange` on startup; restart the game after changing it |
| Has a bow/crossbow but still charges into melee | Ranged combat needs **arrows** in the inventory (a crossbow may use off-hand fireworks), `[activities] rangedWeapons` must be `true`, and the target must come within slightly more than her weapon range |
| The tunnel is still dark and no torches are placed | Check `[activities] placeTorches = true` and that she actually carries torches; sections at light ≥ 9 are skipped by design so torches are not wasted |
| On fire she only runs and does not put it out | She needs a **WATER_BUCKET** in her inventory (the bucket becomes empty), and `[activities] extinguishWithBucket = true`; with Touhou Little Maid's fire extinguisher in hand she uses the vanilla extinguishing behavior |
| Freezes on a mob she cannot reach / keeps shooting at something far away | There is now a give-up timeout: if for `[tuning] combatGiveUpTicks` (100 ticks ≈ 5 s by default) she cannot see the target, cannot close to melee, the target leaves her work range, or it is more than 20 blocks away, she drops it; `combatIgnoreTicks` decides how long before she may pick it again. If it still happens, check that you run the newest jar |
| Keeps retreating | Health below the threshold with a threat nearby is normal behavior; lower `retreatHealthPercent` or heal the maid first |
| Broken blocks leave no drops | Drops go straight into her inventory, and only fall on the ground when it is full |
| Inventory full and items keep dropping on the ground | Check `[inventory] inventoryCleanup = true`. She cleans junk (cobblestone, dirt, gravel, tuff, ...) at `cleanupThresholdPercent` and prefers putting it into your inventory (`giveJunkToOwner`); it hits the ground only when you are not within 24 blocks or your inventory is full too. Ores, tools, weapons, food, logs, planks and seeds are never thrown away |
| A freshly crafted tool lies on the ground | Her inventory had no free slot and you were not nearby to take the junk; enable `inventoryCleanup` and lower `cleanupThresholdPercent` |
| She picks her own dropped junk back up | Older versions had no pickup guard. Current versions mark dropped junk so she ignores it (players can still pick it up) — make sure you run the newest jar |
| Said "go mining" but she switched to "Idle" | The model misused the vanilla `switch_work_task`. Current versions lock that tool by default, reject the switch and steer the model to `set_survival_goal`; if you ran `/msai unlock`, lock it again with `/msai lock`, or reset with `/msai auto` |
| The AI replies "cannot switch task" or "locked" | That is the task lock working: she must stay on Self-Survival. To move her to another vanilla task, run `/msai unlock` first or switch in the maid GUI |
| After locking, the AI still switched her away | Check `[routing] taskLock = true` and whether another mod also registers `switch_work_task` (the later registration wins). `/tlm ai_chat tool` lists the tools |
| Digging a shaft she climbs out every two blocks and digs two more elsewhere | Older versions restored home mode every 40 seconds, after which `SchedulePos` pulled her toward the work point, so each cycle dug a single step. Now home mode stays lifted as long as the mining order is active, until `/msai auto` or a new goal |
| Ordered farming but she just stands there (no seeds) | Older versions refused to till without seeds. An explicit order now tills a small patch first (`[activities] tillWithoutSeeds`) and then looks for seeds in grass; with no grass she wanders inside her work range |
| The house has no door, a solid roof, or a wall one block short | That was a bug from the wrong blueprint argument order in older versions (`isShell(dx, y, dz)` should be `isShell(dx, dz, y)`), fixed in current versions |
| Ordered a build but she stands still | The log contains `could not find a flat 5x5 spot to build on`: no spot within 8 blocks has 25 solid, level columns — clear an area or move somewhere else |
| After moving, a build order sends her back to the old place | An old foundation more than 64 blocks away is abandoned automatically (`too far away now, looking for a new one` in `debugLog`); if it is closer, run `/msai auto` and then `/msai goal build` to forget it |
| The house stopped halfway | First check `buildGathersMaterials`: when `true` she goes to chop logs for more materials; she really stops only when there are no trees/stone nearby, or she has no tool and cannot chop. Supply materials and she continues without losing progress |
| Her house blocks the way | Changing goals only forgets the old foundation, it does **not** tear down placed blocks; you have to remove them yourself |
| `/msai` says it cannot find a maid | The command only affects the nearest maid within 16 blocks that belongs to you; walk closer first |
| Want her to switch goals immediately | Use the AI tool `set_survival_goal`, or lower `goalDurationTicks` |
| The AI tools do not work | Touhou Little Maid's AI chat needs an LLM site and model configured; the tool list is only visible while AI is enabled |

With `debugLog = true` the log contains behavior records prefixed `[MaidSurvivalAI]` (goal switches, retreat targets, explore targets, number of brain behaviors, ...).

## Building from source

```bat
cd D:\MCDev\MaidSurvivalAI
gradlew.bat build
```

Artifact: `build/libs/maidsurvivalai-1.0.0.jar`.

- Depends on `libs/touhou_little_maid-1.5.3.jar` (referenced through `flatDir` and deobfuscated to official mappings at compile time).
- Requires JDK 17 (`build.gradle` uses `java.toolchain.languageVersion = 17`).

### Local build notes (directory-permission workaround)

On this particular machine the ACL of `D:\MCDev\MaidSurvivalAI` and its subdirectories only grants the current user "write" permission, not "delete". Gradle therefore fails when cleaning the default `build/` directory with an error like:

```
java.io.IOException: Unable to delete directory '...\build\tmp\compileJava\compileTransaction\stash-dir'
```

The project root therefore ships `build-local.init.gradle`, which redirects build output to `gradle-build/` and `gradle-cache/`, both fully controlled by the current user:

```bat
gradlew.bat build -I build-local.init.gradle --project-cache-dir gradle-cache
```

After the build, copy `gradle-build/libs/maidsurvivalai-1.0.0.jar` to `build/libs/`.
On a machine with normal permissions (or in an administrator shell) plain `gradlew.bat build` is enough; the artifact still lands in `build/libs/` and the init script is not needed.

## Project layout

```
├── MaidSurvivalAI.java              Mod entry point, registers the configuration
├── MaidSurvivalAIExtension.java     @LittleMaidExtension: task, data, AI tools and context registration
├── SurvivalConfig.java              Configuration entries
├── survival/
│   ├── SurvivalGoal.java                Survival goal enum
│   ├── SurvivalState.java               Goal state (Codec serialization)
│   ├── SurvivalData.java                TaskDataKey persistence wrapper
│   ├── SurvivalLogic.java               Stateless decision helpers (tools, threats, retreat checks)
│   ├── SurvivalTool.java                Tool families (axe/pickaxe/hoe/shovel/sword) and recipe shapes
│   ├── ToolCrafting.java                Self-crafted tools: material counting, recipe simulation, crafting table placement
│   ├── InventoryCleanup.java            Inventory cleanup: hand junk to the owner / drop as fallback, mark drops so they are not picked back up
│   ├── CombatTracker.java               Drops an attack target when the fight cannot progress (left the area, no line of sight, melee cannot close)
│   ├── HouseBlueprint.java              Hut geometry for the build order (5x5 footprint, three wall layers, flat roof); progress is read back from the world
│   └── task/
│       ├── MaidSurvivalStrategyTask.java     Goal rotation and automatic tool switching
│       ├── MaidSurvivalCraftTask.java        Plans resupply when a tool is missing and restores the previous goal
│       ├── MaidSurvivalRetreatTask.java      Low-health retreat
│       ├── MaidSurvivalExploreTask.java      Exploration inside the range
│       ├── MaidSurvivalArriveTask.java       Unified arrive dispatch (chop/mine/gather/plant)
│       ├── MaidSurvivalDigShaftTask.java     Digs the stairwell shaft when ordered to mine
│       ├── MaidSurvivalHarvest.java          Concrete chop / mine / quarry / harvest-and-replant actions
│       ├── MaidSurvivalMoveTask.java         Move behaviour with the horizontal block search capped once the work range is widened
│       ├── MaidSurvivalBowShootTask.java     Bow-only ranged attack behaviour; crossbows stay with the stock crossbow behaviour
│       ├── MaidSurvivalBuildTask.java        Raises the hut from HouseBlueprint one block per check, only while the build order is held
│       └── MaidSurvivalExtinguishTask.java   Puts herself out with a carried water bucket (the bucket becomes an empty bucket)
├── event/MaidInteractHandler.java   Sneak + right-click to restore automatic mode
├── event/PickupGuard.java           Stops the maid from picking her own dropped junk back up
├── event/CombatWatchHandler.java    Drives the combat watcher once per tick for maids on the survival task
├── event/HomeModeGuard.java         Restores the home mode restriction if she leaves the survival task while a shaft has it disabled
├── event/MaidWorkRangeSetup.java    Widens the work area by overriding the maid work range config value
├── command/MaidSurvivalCommand.java /msai command: reset / status / goal / lock
├── task/MaidSurvivalTask.java       The Self-Survival task: assembles all Brain behaviors
└── ai/
    ├── SurvivalStatusTool.java          AI tool: query status
    ├── SurvivalGoalTool.java            AI tool: set goal
    ├── LockedWorkTaskTool.java          Overrides switch_work_task: refuses to move the maid away when locked
    └── SurvivalContexts.java            AI context categories and entries

src/main/resources/
├── META-INF/mods.toml               Mod metadata: dependencies and display name
├── pack.mcmeta                      Resource pack descriptor
└── assets/maidsurvivalai/lang/      en_us.json / zh_cn.json language entries
```

The design notes and the survey of the Touhou Little Maid 1.5.3 API are in `MaidSurvivalAI/docs/AI-API-分析.md`.

## Known limitations

- Building has a single blueprint (5×5, three blocks high, flat roof, one doorway): no windows, no sloped roof, no interior; materials are taken planks → cobblestone family → logs and may be mixed;
- If she stands exactly where the next block goes, she walks out through the doorway first and never walls herself in;
- The maid's YSM model, skin and appearance are not touched — those settings belong entirely to YSM.
- Combat only uses melee weapons and shields; she does not actively use bows, crossbows or tridents.
- She does not feed herself (eating is handled by Touhou Little Maid's vanilla work-meal behavior).
- Seeds from cutting grass are random drops, so she may need to sweep the grass for a while; with no grass and no seeds she waits for the goal to rotate.
- "Hand junk to the owner" only works in the same dimension, within 24 blocks and with free slots in your inventory; otherwise the junk is dropped on the ground.
- Self-crafted tools cover the vanilla wood/stone/iron/diamond recipes (axe, pickaxe, hoe, shovel, sword) only; she does not craft modded tools and does not use recipes that need a GUI, such as the furnace or anvil.
- A crafting table placed automatically is not picked up again — it is a consumable investment.
- She only mines ores that the **current pickaxe can drop**: with a wooden pickaxe she skips iron, gold, redstone, diamond and emerald ore, so nothing is mined without a drop.
- The wooden → stone pickaxe upgrade only starts when "3 cobblestone-family materials are already in the inventory" or "stone/deepslate is visible within 8 blocks", which avoids an endless stone hunt on a pure plains.
- Iron ingots and diamonds are not produced: upgrading to an iron pickaxe requires **3 iron ingots already in the inventory** (she has no furnace smelting logic), and the same applies to diamond; put iron or diamonds in her inventory and she switches by herself.
- Only the pickaxe is upgraded automatically; axe, hoe, shovel and sword stay at the tier they were made at, but better tools you give her are always held first.
- The stairwell only descends in steps, never as a vertical shaft; every step checks lava/water/bedrock and the foothold, and she prefers turning to risking a fall.
- Touhou Little Maid's "home mode" restriction is lifted temporarily while the stairwell is being dug and restored when the order ends; if she is switched to another task mid-dig, a fallback guard restores the restriction within about 5 seconds.
- Space dug out by the stairwell is never backfilled; deep down, drops go straight into her inventory and fall on the ground when it is full.
- The task lock only covers the AI's `switch_work_task` calls; it does not stop the player from switching tasks manually, nor other mods calling `EntityMaid#setTask` directly.
- If another mod also registers a tool with the id `switch_work_task`, the registration that comes later overrides this mod's wrapper.
- Once a stairwell starts descending the "search distant ores" behavior is paused and only newly exposed ores are mined; it resumes when the goal changes or the order ends.
- `[tuning] workRange` overrides Touhou Little Maid's own `MaidWorkRange` (writing it into TLM's config file); only 0 keeps the original value completely.
- Exploration is "random reachable points inside the range", not long-distance map exploration.
- There is no dedicated logic for avoiding lava, cliffs and other dangerous terrain (vanilla pathfinding is relied upon).
