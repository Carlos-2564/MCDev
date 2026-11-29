package com.maidsurvivalai.survival;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.SurvivalConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemHandlerHelper;

import java.util.function.Predicate;

/**
 * Turns "the maiden has no tool" into "the maiden owns a tool".
 *
 * <p>The class never opens a crafting menu. It simulates the vanilla crafting
 * recipes directly from the maiden inventory: logs become planks, planks become
 * sticks, a crafting table is crafted and placed on the ground when the recipe
 * needs the 3x3 grid, and the tool is finally inserted into the backpack and
 * equipped. Everything is consumed out of the same combined inventory wrapper
 * the maiden already uses, so materials stored in the backpack are reused first.</p>
 */
public final class ToolCrafting {

    /** Result of {@link #evaluate(EntityMaid, SurvivalTool)}. */
    public enum Status {
        /** The tool is already somewhere in the inventory. */
        READY,
        /** Enough materials, the tool can be built right now. */
        CRAFTABLE,
        /** Not enough wood: the maiden has to chop some logs first. */
        NEED_WOOD,
        /** Has a pickaxe and enough planks, but no cobblestone. */
        NEED_STONE,
        /** Provisioning is disabled or impossible. */
        BLOCKED
    }

    private static final int TABLE_COST = 4;
    private static final int STICKS_PER_CRAFT = 4;
    private static final int PLANKS_PER_LOG = 4;
    private static final int TABLE_SCAN_RADIUS = 5;
    private static final int PLACE_SCAN_RADIUS = 2;

    public static IItemHandlerModifiable inventory(EntityMaid maid) {
        return (IItemHandlerModifiable) maid.getAvailableInv(true);
    }

    /**
     * The tool the current goal (or the interrupted goal, while gathering) needs.
     */
    public static SurvivalTool pendingTool(EntityMaid maid) {
        SurvivalState state = SurvivalData.get(maid);
        boolean gathering = state.getGoal() == SurvivalGoal.GATHER;
        if (gathering) {
            SurvivalTool remembered = SurvivalTool.byName(state.getPendingTool());
            if (remembered != null) {
                return remembered;
            }
        }
        return SurvivalTool.forGoal(gathering ? state.getPendingGoal() : state.getGoal());
    }

    /**
     * The tool the maiden should try to own right now: the tool her goal needs, or a
     * sword when a monster is close and she is completely unarmed.
     */
    public static SurvivalTool provisionTarget(EntityMaid maid) {
        SurvivalTool tool = pendingTool(maid);
        if (tool != null) {
            return tool;
        }
        if (!SurvivalLogic.hasWeapon(maid.getMainHandItem())
                && SurvivalLogic.hasThreat(maid, SurvivalLogic.THREAT_RADIUS)) {
            return SurvivalTool.SWORD;
        }
        return null;
    }

    public static boolean hasTool(EntityMaid maid, SurvivalTool tool) {
        if (tool == null) {
            return true;
        }
        IItemHandler inventory = inventory(maid);
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            if (tool.matches(inventory.getStackInSlot(slot))) {
                return true;
            }
        }
        return false;
    }

    public static Status evaluate(EntityMaid maid, SurvivalTool tool) {
        if (tool == null) {
            return Status.BLOCKED;
        }
        boolean owns = hasTool(maid, tool);
        if (!SurvivalConfig.AUTO_CRAFT_TOOLS.get()) {
            return owns ? Status.READY : Status.BLOCKED;
        }

        boolean tableReady = hasTableNearby(maid) || count(maid, stack -> stack.is(Items.CRAFTING_TABLE)) > 0;
        if (!tableReady && !SurvivalConfig.PLACE_CRAFTING_TABLE.get()) {
            return owns ? Status.READY : Status.BLOCKED;
        }

        int planks = plankUnits(maid);
        int sticks = count(maid, stack -> stack.is(Items.STICK));
        int plankCost = (sticks >= tool.stickCount() ? 0 : 2) + (tableReady ? 0 : TABLE_COST);
        int tier = chooseTier(maid, tool);
        int current = bestTier(maid, tool);

        if (owns && !wantsUpgrade(maid, tool, tier, current)) {
            return Status.READY;
        }
        if (tier != SurvivalTool.TIER_WOOD) {
            return planks >= plankCost ? Status.CRAFTABLE : Status.NEED_WOOD;
        }
        if (owns && stoneUpgradeWanted(maid, tool, current)) {
            return planks >= plankCost ? Status.NEED_STONE : Status.NEED_WOOD;
        }
        if (planks >= plankCost + tool.materialCount()) {
            return Status.CRAFTABLE;
        }
        // Out of wood, but a pickaxe and enough planks for the grid are available:
        // mining cobblestone is cheaper than walking to another tree.
        if (tool != SurvivalTool.PICKAXE && hasTool(maid, SurvivalTool.PICKAXE) && planks >= plankCost) {
            return Status.NEED_STONE;
        }
        return Status.NEED_WOOD;
    }

    /**
     * Puts the best tier of this tool family she owns into her hands, so an iron
     * pickaxe handed over by the owner is used instead of the wooden one.
     */
    public static boolean equipBest(EntityMaid maid, SurvivalTool tool) {
        int best = bestTier(maid, tool);
        if (best < 0) {
            return SurvivalLogic.ensureTool(maid, tool::matches);
        }
        Item wanted = tool.item(best);
        if (maid.getMainHandItem().is(wanted)) {
            return true;
        }
        IItemHandlerModifiable inventory = inventory(maid);
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            ItemStack stack = inventory.getStackInSlot(slot);
            if (stack.isEmpty() || !stack.is(wanted)) {
                continue;
            }
            ItemStack taken = inventory.extractItem(slot, stack.getCount(), false);
            ItemStack previous = maid.getMainHandItem().copy();
            if (!previous.isEmpty()) {
                give(maid, previous);
            }
            maid.setItemInHand(InteractionHand.MAIN_HAND, taken);
            SurvivalLogic.log(maid, "equipped better " + tool.getId() + ": " + taken.getHoverName().getString());
            return true;
        }
        return SurvivalLogic.ensureTool(maid, tool::matches);
    }

    /**
     * A better pickaxe material is sitting in her backpack:
     * spend it, so a stone pickaxe becomes iron and later diamond.
     */
    private static boolean wantsUpgrade(EntityMaid maid, SurvivalTool tool, int tier, int current) {
        if (current < 0) {
            return false;
        }
        if (tool == SurvivalTool.PICKAXE
                && SurvivalConfig.UPGRADE_PICKAXE.get()
                && tier > current) {
            return true;
        }
        return stoneUpgradeWanted(maid, tool, current);
    }

    /**
     * A wooden pickaxe cannot harvest iron or anything better, so upgrading it to stone
     * is always worth the three cobblestone it costs.
     */
    private static boolean stoneUpgradeWanted(EntityMaid maid, SurvivalTool tool, int current) {
        return tool == SurvivalTool.PICKAXE
                && current >= SurvivalTool.TIER_WOOD
                && current < SurvivalTool.TIER_STONE
                && SurvivalConfig.MINE_ORES.get()
                && stoneReachable(maid, tool);
    }

    public static boolean needsWood(EntityMaid maid) {
        SurvivalTool tool = pendingTool(maid);
        return tool != null && evaluate(maid, tool) == Status.NEED_WOOD;
    }

    public static boolean needsStone(EntityMaid maid) {
        SurvivalTool tool = pendingTool(maid);
        return tool != null && evaluate(maid, tool) == Status.NEED_STONE;
    }

    /**
     * Builds the tool and equips it. Returns true when the maiden ends up with the
     * tool in her hands.
     */
    public static boolean tryCraft(EntityMaid maid, SurvivalTool tool) {
        if (tool == null) {
            return false;
        }
        Status status = evaluate(maid, tool);
        if (status == Status.READY) {
            return equipBest(maid, tool);
        }
        if (status != Status.CRAFTABLE) {
            return false;
        }
        if (!(maid.level() instanceof ServerLevel level)) {
            return false;
        }
        // Make room first: planks, sticks and the old tool have to go somewhere, and a
        // completely full backpack would push the crafted tool out on the ground.
        if (!InventoryCleanup.hasFreeSlot(maid)) {
            InventoryCleanup.tryFree(maid, level);
        }

        int tier = chooseTier(maid, tool);
        boolean tableReady = hasTableNearby(maid) || count(maid, stack -> stack.is(Items.CRAFTING_TABLE)) > 0;
        int sticks = count(maid, stack -> stack.is(Items.STICK));
        int neededPlanks = (tableReady ? 0 : TABLE_COST)
                + (sticks >= tool.stickCount() ? 0 : 2)
                + (tier == SurvivalTool.TIER_WOOD ? tool.materialCount() : 0);
        if (!ensurePlanks(maid, level, neededPlanks)) {
            return false;
        }
        if (!ensureTable(maid)) {
            return false;
        }
        if (!ensureSticks(maid, tool)) {
            return false;
        }
        if (!consumeMaterial(maid, tool, tier)) {
            return false;
        }

        ItemStack crafted = new ItemStack(tool.item(tier));
        // Replace whatever she holds: the old item goes back into the backpack (or to
        // the ground when it is full) so an upgrade really ends up in her hand.
        ItemStack previous = maid.getMainHandItem().copy();
        if (!previous.isEmpty()) {
            give(maid, previous);
        }
        maid.setItemInHand(InteractionHand.MAIN_HAND, crafted);
        SurvivalLogic.log(maid, "crafted " + crafted.getHoverName().getString() + " and equipped it");
        return tool.matches(maid.getMainHandItem());
    }

    /**
     * Human readable provisioning state, used by the status AI tool.
     */
    public static String describe(EntityMaid maid) {
        SurvivalTool tool = pendingTool(maid);
        if (tool == null) {
            return "none";
        }
        return tool.getId() + ": " + evaluate(maid, tool).name().toLowerCase(java.util.Locale.ROOT);
    }

    // ------------------------------------------------------------------
    // material helpers
    // ------------------------------------------------------------------

    public static int count(EntityMaid maid, Predicate<ItemStack> filter) {
        IItemHandler inventory = inventory(maid);
        int total = 0;
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            ItemStack stack = inventory.getStackInSlot(slot);
            if (!stack.isEmpty() && filter.test(stack)) {
                total += stack.getCount();
            }
        }
        return total;
    }

    private static int plankUnits(EntityMaid maid) {
        return count(maid, stack -> stack.is(ItemTags.PLANKS))
                + count(maid, stack -> stack.is(ItemTags.LOGS)) * PLANKS_PER_LOG;
    }

    public static int chooseTier(EntityMaid maid, SurvivalTool tool) {
        int need = tool.materialCount();
        if (count(maid, stack -> stack.is(Items.DIAMOND)) >= need) {
            return SurvivalTool.TIER_DIAMOND;
        }
        if (count(maid, stack -> stack.is(Items.IRON_INGOT)) >= need) {
            return SurvivalTool.TIER_IRON;
        }
        if (count(maid, stack -> stack.is(ItemTags.STONE_TOOL_MATERIALS)) >= need) {
            return SurvivalTool.TIER_STONE;
        }
        return SurvivalTool.TIER_WOOD;
    }

    /**
     * Best tier of the given tool family found in the inventory, or -1 when absent.
     */
    public static int bestTier(EntityMaid maid, SurvivalTool tool) {
        int best = -1;
        IItemHandler inventory = inventory(maid);
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            ItemStack stack = inventory.getStackInSlot(slot);
            if (stack.isEmpty()) {
                continue;
            }
            for (int tier = SurvivalTool.TIER_DIAMOND; tier >= SurvivalTool.TIER_WOOD; tier--) {
                if (stack.is(tool.item(tier))) {
                    best = Math.max(best, tier);
                    break;
                }
            }
        }
        return best;
    }

    /**
     * True when the three cobblestone (or a better material) for the upgrade are
     * already in the backpack, or when exposed stone is close enough to be mined.
     * Without this guard a maid standing on grass would hunt for stone forever.
     */
    private static boolean stoneReachable(EntityMaid maid, SurvivalTool tool) {
        if (count(maid, stack -> stack.is(ItemTags.STONE_TOOL_MATERIALS)) >= tool.materialCount()) {
            return true;
        }
        BlockPos center = maid.blockPosition();
        BlockPos from = center.offset(-8, -6, -8);
        BlockPos to = center.offset(8, 2, 8);
        for (BlockPos pos : BlockPos.betweenClosed(from, to)) {
            BlockState state = maid.level().getBlockState(pos);
            if (state.is(Blocks.STONE) || state.is(Blocks.DEEPSLATE)) {
                return true;
            }
        }
        return false;
    }

    private static boolean consumeMaterial(EntityMaid maid, SurvivalTool tool, int tier) {
        int amount = tool.materialCount();
        return switch (tier) {
            case SurvivalTool.TIER_DIAMOND -> take(maid, stack -> stack.is(Items.DIAMOND), amount);
            case SurvivalTool.TIER_IRON -> take(maid, stack -> stack.is(Items.IRON_INGOT), amount);
            case SurvivalTool.TIER_STONE -> take(maid, stack -> stack.is(ItemTags.STONE_TOOL_MATERIALS), amount);
            default -> take(maid, stack -> stack.is(ItemTags.PLANKS), amount);
        };
    }

    private static boolean ensureSticks(EntityMaid maid, SurvivalTool tool) {
        while (count(maid, stack -> stack.is(Items.STICK)) < tool.stickCount()) {
            if (!take(maid, stack -> stack.is(ItemTags.PLANKS), 2)) {
                return false;
            }
            give(maid, new ItemStack(Items.STICK, STICKS_PER_CRAFT));
        }
        return true;
    }

    private static boolean ensurePlanks(EntityMaid maid, ServerLevel level, int target) {
        int guard = 0;
        while (count(maid, stack -> stack.is(ItemTags.PLANKS)) < target) {
            if (guard++ > 16) {
                return false;
            }
            IItemHandlerModifiable inventory = inventory(maid);
            int slot = findSlot(inventory, stack -> stack.is(ItemTags.LOGS));
            if (slot < 0) {
                return false;
            }
            ItemStack log = inventory.getStackInSlot(slot);
            ItemStack planks = planksFrom(level, log);
            if (planks.isEmpty()) {
                return false;
            }
            inventory.extractItem(slot, 1, false);
            give(maid, planks);
        }
        return true;
    }

    /**
     * Finds the plank item a given log crafts into by asking the recipe manager,
     * so modded wood types work without a hardcoded table.
     */
    private static ItemStack planksFrom(ServerLevel level, ItemStack log) {
        for (CraftingRecipe recipe : level.getRecipeManager().getAllRecipesFor(RecipeType.CRAFTING)) {
            if (!(recipe instanceof ShapelessRecipe)) {
                continue;
            }
            NonNullList<Ingredient> ingredients = recipe.getIngredients();
            if (ingredients.size() != 1 || !ingredients.get(0).test(log)) {
                continue;
            }
            ItemStack result = recipe.getResultItem(level.registryAccess());
            if (!result.isEmpty() && result.is(ItemTags.PLANKS)) {
                return result.copy();
            }
        }
        return ItemStack.EMPTY;
    }

    private static boolean take(EntityMaid maid, Predicate<ItemStack> filter, int amount) {
        IItemHandlerModifiable inventory = inventory(maid);
        if (count(maid, filter) < amount) {
            return false;
        }
        int remaining = amount;
        for (int slot = 0; slot < inventory.getSlots() && remaining > 0; slot++) {
            ItemStack stack = inventory.getStackInSlot(slot);
            if (stack.isEmpty() || !filter.test(stack)) {
                continue;
            }
            int taken = Math.min(stack.getCount(), remaining);
            inventory.extractItem(slot, taken, false);
            remaining -= taken;
        }
        return remaining == 0;
    }

    private static void give(EntityMaid maid, ItemStack stack) {
        if (stack.isEmpty()) {
            return;
        }
        ItemStack leftover = ItemHandlerHelper.insertItemStacked(maid.getAvailableInv(false), stack, false);
        if (!leftover.isEmpty() && maid.level() instanceof ServerLevel level) {
            SurvivalLogic.log(maid, "backpack full, dropped " + leftover.getCount() + "x "
                    + leftover.getHoverName().getString() + " on the ground");
            Block.popResource(level, maid.blockPosition(), leftover);
        }
    }

    private static int findSlot(IItemHandler inventory, Predicate<ItemStack> filter) {
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            ItemStack stack = inventory.getStackInSlot(slot);
            if (!stack.isEmpty() && filter.test(stack)) {
                return slot;
            }
        }
        return -1;
    }

    // ------------------------------------------------------------------
    // crafting table handling
    // ------------------------------------------------------------------

    private static boolean hasTableNearby(EntityMaid maid) {
        if (!(maid.level() instanceof ServerLevel level)) {
            return false;
        }
        BlockPos base = maid.blockPosition();
        for (BlockPos pos : BlockPos.betweenClosed(
                base.offset(-TABLE_SCAN_RADIUS, -2, -TABLE_SCAN_RADIUS),
                base.offset(TABLE_SCAN_RADIUS, 2, TABLE_SCAN_RADIUS))) {
            if (level.getBlockState(pos).is(Blocks.CRAFTING_TABLE)) {
                return true;
            }
        }
        return false;
    }

    private static boolean ensureTable(EntityMaid maid) {
        if (hasTableNearby(maid)) {
            return true;
        }
        if (!SurvivalConfig.PLACE_CRAFTING_TABLE.get()) {
            return false;
        }
        IItemHandlerModifiable inventory = inventory(maid);
        int slot = findSlot(inventory, stack -> stack.is(Items.CRAFTING_TABLE));
        if (slot < 0) {
            if (!craftTableItem(maid)) {
                return false;
            }
            slot = findSlot(inventory, stack -> stack.is(Items.CRAFTING_TABLE));
            if (slot < 0) {
                return false;
            }
        }
        if (!(maid.level() instanceof ServerLevel level)) {
            return false;
        }
        BlockPos pos = findPlacePos(level, maid);
        if (pos == null) {
            return false;
        }
        ItemStack table = inventory.getStackInSlot(slot);
        if (table.isEmpty() || !maid.placeItemBlock(pos, table.copy())) {
            return false;
        }
        inventory.extractItem(slot, 1, false);
        SurvivalLogic.log(maid, "placed a crafting table at " + pos.toShortString());
        return true;
    }

    private static boolean craftTableItem(EntityMaid maid) {
        if (!take(maid, stack -> stack.is(ItemTags.PLANKS), TABLE_COST)) {
            return false;
        }
        give(maid, new ItemStack(Items.CRAFTING_TABLE));
        return true;
    }

    private static BlockPos findPlacePos(ServerLevel level, EntityMaid maid) {
        BlockPos base = maid.blockPosition();
        for (BlockPos pos : BlockPos.betweenClosed(
                base.offset(-PLACE_SCAN_RADIUS, -1, -PLACE_SCAN_RADIUS),
                base.offset(PLACE_SCAN_RADIUS, 1, PLACE_SCAN_RADIUS))) {
            if (pos.equals(base) || pos.equals(base.above())) {
                continue;
            }
            if (!level.getBlockState(pos).canBeReplaced()) {
                continue;
            }
            BlockPos below = pos.below();
            if (!level.getBlockState(below).isFaceSturdy(level, below, Direction.UP)) {
                continue;
            }
            return pos.immutable();
        }
        return null;
    }

    private ToolCrafting() {
    }
}