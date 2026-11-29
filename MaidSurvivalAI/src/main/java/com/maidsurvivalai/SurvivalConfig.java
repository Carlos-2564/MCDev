package com.maidsurvivalai;

import net.minecraftforge.common.ForgeConfigSpec;

/**
 * Common configuration of MaidSurvivalAI.
 *
 * <p>All values are read at runtime by the maid brain. Installing the mod does not
 * change any existing maid until the player switches a maid to the
 * "Autonomous survival" task.</p>
 */
public final class SurvivalConfig {

    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.BooleanValue ENABLED;
    public static final ForgeConfigSpec.BooleanValue CHOP_TREES;
    public static final ForgeConfigSpec.BooleanValue MINE_ORES;
    public static final ForgeConfigSpec.BooleanValue MINE_SHAFTS;
    public static final ForgeConfigSpec.BooleanValue FARM_CROPS;
    public static final ForgeConfigSpec.BooleanValue TILL_ONLY_WHEN_ORDERED;
    public static final ForgeConfigSpec.BooleanValue TILL_WITHOUT_SEEDS;
    public static final ForgeConfigSpec.BooleanValue BUILD_HOUSES;
    public static final ForgeConfigSpec.BooleanValue BUILD_GATHERS_MATERIALS;
    public static final ForgeConfigSpec.BooleanValue EXPLORE;
    public static final ForgeConfigSpec.BooleanValue GATHER_SEEDS;
    public static final ForgeConfigSpec.BooleanValue FIGHT_HOSTILES;
    public static final ForgeConfigSpec.BooleanValue RANGED_WEAPONS;
    public static final ForgeConfigSpec.BooleanValue PLACE_TORCHES;
    public static final ForgeConfigSpec.BooleanValue EXTINGUISH_WITH_BUCKET;
    public static final ForgeConfigSpec.BooleanValue AUTO_CRAFT_TOOLS;
    public static final ForgeConfigSpec.BooleanValue PLACE_CRAFTING_TABLE;
    public static final ForgeConfigSpec.BooleanValue UPGRADE_PICKAXE;
    public static final ForgeConfigSpec.IntValue RETREAT_HEALTH_PERCENT;
    public static final ForgeConfigSpec.IntValue GOAL_DURATION_TICKS;
    public static final ForgeConfigSpec.IntValue TREE_HEIGHT;
    public static final ForgeConfigSpec.IntValue VEIN_SIZE;
    public static final ForgeConfigSpec.IntValue SHAFT_DEPTH;
    public static final ForgeConfigSpec.IntValue EXPLORE_RADIUS;
    public static final ForgeConfigSpec.IntValue FARM_PATCH_RADIUS;
    public static final ForgeConfigSpec.IntValue COMBAT_GIVE_UP_TICKS;
    public static final ForgeConfigSpec.IntValue COMBAT_IGNORE_TICKS;
    public static final ForgeConfigSpec.IntValue WORK_RANGE;
    public static final ForgeConfigSpec.BooleanValue DEBUG_LOG;
    public static final ForgeConfigSpec.BooleanValue INVENTORY_CLEANUP;
    public static final ForgeConfigSpec.IntValue CLEANUP_THRESHOLD;
    public static final ForgeConfigSpec.BooleanValue GIVE_JUNK_TO_OWNER;
    public static final ForgeConfigSpec.BooleanValue TASK_LOCK;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();

        builder.comment("Master switches of the autonomous survival brain.").push("general");
        ENABLED = builder
                .comment("Master switch. When false the maiden never decides new survival goals",
                        "and only keeps the vanilla Touhou Little Maid behaviours.")
                .define("enabled", true);
        DEBUG_LOG = builder
                .comment("Write every goal change to the game log.")
                .define("debugLog", false);
        builder.pop();

        builder.comment("Activities the maiden is allowed to perform.").push("activities");
        CHOP_TREES = builder.comment("Look for trees and chop the log blocks.").define("chopTrees", true);
        MINE_ORES = builder.comment("Look for ore veins and mine them.").define("mineOres", true);
        MINE_SHAFTS = builder
                .comment("When the owner explicitly orders mining, let the maiden dig a staircase shaft",
                        "to look for ores. Automatic goal rotation never digs shafts.")
                .define("mineShafts", true);
        FARM_CROPS = builder.comment("Open ground and sow crops. Ripe crops are only collected by the separate harvest order.").define("farmCrops", true);
        TILL_ONLY_WHEN_ORDERED = builder
                .comment("Only turn dirt or grass into new farmland when the farming order was explicit.",
                        "During the automatic rotation she reuses farmland that already exists, like",
                        "shaft mining only happens on an explicit ore order.")
                .define("tillOnlyWhenOrdered", true);
        TILL_WITHOUT_SEEDS = builder
                .comment("On an explicit farm order she may hoe the ground before she has seeds:",
                        "one patch is prepared, then she goes to cut grass for seeds and sows afterwards.")
                .define("tillWithoutSeeds", true);
        BUILD_HOUSES = builder
                .comment("Allow the build order: raise a small 5x5 hut out of the planks, cobblestone",
                        "or logs she carries. Only runs on an explicit order, never during the rotation.")
                .define("buildHouses", true);
        BUILD_GATHERS_MATERIALS = builder
                .comment("When a build order runs out of blocks she chops trees (or mines stone with a",
                        "pickaxe) to get more instead of standing around waiting for the player.")
                .define("buildGathersMaterials", true);
        EXPLORE = builder.comment("Walk to random reachable points around the maiden.").define("explore", true);
        GATHER_SEEDS = builder
                .comment("When the farming goal has no seeds left, cut grass and ferns to find some.")
                .define("gatherSeeds", true);
        FIGHT_HOSTILES = builder
                .comment("Engage hostile monsters when a weapon is available.")
                .define("fightHostiles", true);
        RANGED_WEAPONS = builder
                .comment("Fight with a bow or a crossbow when she carries one and has ammunition,",
                        "instead of only walking into melee range.")
                .define("rangedWeapons", true);
        PLACE_TORCHES = builder
                .comment("While she digs a mining shaft, put a torch on the tunnel wall when it gets",
                        "dark and she carries torches.")
                .define("placeTorches", true);
        EXTINGUISH_WITH_BUCKET = builder
                .comment("Put herself out with a water bucket (it turns into an empty bucket) when she",
                        "is on fire. Touhou Little Maid own extinguisher item keeps working as well.")
                .define("extinguishWithBucket", true);
        builder.pop();

        builder.comment("Self provisioning: build missing tools from gathered or stored materials.").push("crafting");
        AUTO_CRAFT_TOOLS = builder
                .comment("When the goal needs a tool the maiden cannot find, let her gather the materials",
                        "and craft one (wood, stone, iron or diamond tier) instead of giving up.")
                .define("autoCraftTools", true);
        PLACE_CRAFTING_TABLE = builder
                .comment("Allow the maiden to craft a crafting table and place it on the ground",
                        "when no table is close enough for the 3x3 tool recipes.")
                .define("placeCraftingTable", true);
        UPGRADE_PICKAXE = builder
                .comment("Once she owns a pickaxe, let her replace it with a better tier when the materials",
                        "for it are already in her backpack (stone -> iron -> diamond). Iron ingots have",
                        "to be in her backpack: she cannot smelt ore on her own.")
                .define("upgradePickaxe", true);
        builder.pop();

        builder.comment("Backpack housekeeping: keep free slots instead of dropping every new item on the ground.")
                .push("inventory");
        INVENTORY_CLEANUP = builder
                .comment("Throw away junk stacks (cobblestone, dirt, gravel, sand, tuff, ...) when the",
                        "backpack is getting full, so collected ores, crops and crafted tools still fit.")
                .define("inventoryCleanup", true);
        CLEANUP_THRESHOLD = builder
                .comment("Backpack fill percentage (0-100) that triggers a cleanup.")
                .defineInRange("cleanupThresholdPercent", 85, 50, 100);
        GIVE_JUNK_TO_OWNER = builder
                .comment("Hand junk stacks to the owner instead of dropping them on the ground.",
                        "Seeds are never thrown away; when the owner is out of range or full,",
                        "the junk is dropped as a last resort.")
                .define("giveJunkToOwner", true);
        builder.pop();

        builder.comment("Language model routing: keep the AI from replacing the survival work task.")
                .push("routing");
        TASK_LOCK = builder
                .comment("Refuse AI calls of Touhou Little Maid's switch_work_task tool while the maid is",
                        "on the autonomous survival task, so a casual 'go mining' order cannot silently",
                        "turn the survival AI off. Manual switching through the maid GUI still works,",
                        "and /msai unlock disables the lock for one maid.")
                .define("taskLock", true);
        builder.pop();
        builder.comment("Tuning values.").push("tuning");
        RETREAT_HEALTH_PERCENT = builder
                .comment("Health percentage (0-100). Below it the maiden flees instead of fighting.")
                .defineInRange("retreatHealthPercent", 30, 0, 100);
        GOAL_DURATION_TICKS = builder
                .comment("How long one goal is kept before rotating to the next one. 20 ticks = 1 second.")
                .defineInRange("goalDurationTicks", 600, 100, 24000);
        TREE_HEIGHT = builder
                .comment("Maximum amount of log blocks removed above the block the maiden walked to.")
                .defineInRange("treeHeight", 8, 1, 64);
        VEIN_SIZE = builder
                .comment("Maximum amount of connected ore blocks removed from a single vein.")
                .defineInRange("veinSize", 12, 1, 64);
        SHAFT_DEPTH = builder
                .comment("Staircase steps dug towards one direction before turning, when shaft mining.")
                .defineInRange("shaftDepth", 24, 4, 128);
        EXPLORE_RADIUS = builder
                .comment("Radius used when picking a random exploration point.")
                .defineInRange("exploreRadius", 16, 4, 64);
        FARM_PATCH_RADIUS = builder
                .comment("How far around the block she walked to the maiden also tills and sows.",
                        "0 keeps the old one block per visit behaviour, 2 works a 5x5 field.")
                .defineInRange("farmPatchRadius", 2, 0, 4);
        COMBAT_GIVE_UP_TICKS = builder
                .comment("How many ticks a fight may go nowhere before she drops the target.",
                        "Counted when she cannot see it (melee and ranged) or cannot close in (melee).",
                        "20 ticks = 1 second.")
                .defineInRange("combatGiveUpTicks", 100, 20, 600);
        COMBAT_IGNORE_TICKS = builder
                .comment("How long a dropped target is ignored before it can be picked again.")
                .defineInRange("combatIgnoreTicks", 200, 20, 1200);
        WORK_RANGE = builder
                .comment("Overrides Touhou Little Maid's own MaidWorkRange so the maiden searches,",
                        "mines, farms and explores in a wider area. 0 keeps the TLM value.",
                        "Applied once at startup, so a change needs a game restart.")
                .defineInRange("workRange", 32, 0, 64);
        builder.pop();

        SPEC = builder.build();
    }

    private SurvivalConfig() {
    }
}
