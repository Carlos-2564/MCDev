package com.maidsurvivalai.survival.task;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.SurvivalConfig;
import com.maidsurvivalai.survival.SurvivalGoal;
import com.maidsurvivalai.survival.SurvivalLogic;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.items.IItemHandlerModifiable;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;

/**
 * Arrival actions of the gathering behaviours. Everything the maiden breaks is
 * inserted directly into her inventory, reusing the Touhou Little Maid helper
 * instead of spawning item entities on the ground.
 */
public final class MaidSurvivalHarvest {

    /** How many stone blocks one provisioning trip should bring back at most. */
    private static final int STONE_BATCH = 8;

    /**
     * Chops the trunk the maiden walked to, and the log column above it.
     */
    public static void harvestTree(EntityMaid maid, BlockPos pos) {
        if (!(maid.level() instanceof ServerLevel level)) {
            return;
        }
        if (!level.getBlockState(pos).is(BlockTags.LOGS)) {
            return;
        }
        BlockPos.MutableBlockPos cursor = pos.mutable();
        int limit = SurvivalConfig.TREE_HEIGHT.get();
        for (int i = 0; i < limit; i++) {
            if (!level.getBlockState(cursor).is(BlockTags.LOGS)) {
                break;
            }
            breakBlock(maid, level, cursor.immutable());
            cursor.move(0, 1, 0);
        }
    }

    /**
     * Flood fills connected ore blocks, so one visit clears a whole vein.
     */
    public static void harvestVein(EntityMaid maid, BlockPos pos) {
        if (!(maid.level() instanceof ServerLevel level)) {
            return;
        }
        if (!level.getBlockState(pos).is(Tags.Blocks.ORES)) {
            return;
        }
        if (maid.isInLava()) {
            return;
        }
        int limit = SurvivalConfig.VEIN_SIZE.get();
        Set<BlockPos> visited = new HashSet<>();
        Deque<BlockPos> queue = new ArrayDeque<>();
        queue.add(pos.immutable());
        int broken = 0;
        while (!queue.isEmpty() && broken < limit) {
            BlockPos current = queue.poll();
            if (!visited.add(current)) {
                continue;
            }
            if (!level.getBlockState(current).is(Tags.Blocks.ORES)) {
                continue;
            }
            if (!breakBlock(maid, level, current)) {
                continue;
            }
            broken++;
            for (Direction direction : Direction.values()) {
                BlockPos next = current.relative(direction);
                // Never open the vein into lava: the flow would swallow her or the drops.
                if (!level.getBlockState(next).is(Blocks.LAVA)) {
                    queue.add(next);
                }
            }
        }
    }

    /**
     * Mines a small pocket of stone or deepslate, which is what the maiden turns
     * into cobblestone for her first stone tools. Requires a pickaxe: without one
     * the blocks would not drop anything.
     */
    public static void harvestStone(EntityMaid maid, BlockPos pos) {
        if (!(maid.level() instanceof ServerLevel level)) {
            return;
        }
        if (maid.isInLava()) {
            return;
        }
        // Ask the item instead of "instanceof PickaxeItem": that covers modded pickaxes and
        // tool-capable items, and it is the same check the ore search uses.
        if (!maid.getMainHandItem().isCorrectToolForDrops(Blocks.STONE.defaultBlockState())) {
            SurvivalLogic.log(maid, "cannot mine stone without a pickaxe");
            return;
        }
        if (!isStone(level, pos)) {
            return;
        }
        int limit = Math.min(STONE_BATCH, SurvivalConfig.VEIN_SIZE.get());
        Set<BlockPos> visited = new HashSet<>();
        Deque<BlockPos> queue = new ArrayDeque<>();
        queue.add(pos.immutable());
        int broken = 0;
        while (!queue.isEmpty() && broken < limit) {
            BlockPos current = queue.poll();
            if (!visited.add(current) || !isStone(level, current)) {
                continue;
            }
            if (!breakBlock(maid, level, current)) {
                continue;
            }
            broken++;
            for (Direction direction : Direction.values()) {
                BlockPos next = current.relative(direction);
                if (!level.getBlockState(next).is(Blocks.LAVA)) {
                    queue.add(next);
                }
            }
        }
    }

    private static boolean isStone(ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return state.is(Blocks.STONE) || state.is(Blocks.DEEPSLATE);
    }

    /**
     * Works a whole field patch around the block she walked to: tills bare soil and sows
     * seeds on empty farmland. Growing and ripe crops are left alone, harvesting them is
     * the separate {@code harvest} order. Seeds and the hoe limit how much of the patch is
     * actually processed, so a big radius never wastes tool durability.
     */
    public static void harvestFarmPatch(EntityMaid maid, BlockPos center) {
        // The sow order plants on existing farmland only; the farm order may also open ground.
        boolean sowOnly = SurvivalLogic.goalIs(maid, SurvivalGoal.SOW);
        // Decide once per visit whether she may hoe without carrying seeds, so the whole patch
        // is prepared in one go instead of stopping after the first block.
        boolean prepareOnly = !sowOnly && !SurvivalLogic.hasCropSeed(maid)
                && SurvivalLogic.canTillWithoutSeeds(maid);
        forEachPatchBlock(maid, center, pos -> {
            if (maid.level() instanceof ServerLevel level) {
                if (sowOnly) {
                    workSowBlock(maid, level, pos);
                } else {
                    workFarmBlock(maid, level, pos, prepareOnly);
                }
            }
        });
    }

    private static void workSowBlock(EntityMaid maid, ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof FarmBlock && SurvivalLogic.hasCropSeed(maid)) {
            plantSeed(maid, level, pos);
        }
    }

    /**
     * Harvest-only patch used by the {@code harvest} order: ripe crops are collected and
     * the plant is kept in the ground at age 0, so the field can be harvested again. No
     * tilling, no sowing and no seeds are spent here.
     */
    public static void harvestReadyPatch(EntityMaid maid, BlockPos center) {
        if (!(maid.level() instanceof ServerLevel level)) {
            return;
        }
        forEachPatchBlock(maid, center, pos -> harvestReadyCrop(maid, level, pos));
    }

    private static void harvestReadyCrop(EntityMaid maid, ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof CropBlock crop && crop.isMaxAge(state) && maid.canDestroyBlock(pos)) {
            maid.dropResourcesToMaidInv(state, level, pos, level.getBlockEntity(pos), maid, ItemStack.EMPTY);
            level.setBlock(pos, crop.getStateForAge(0), 3);
            level.gameEvent(maid, GameEvent.BLOCK_CHANGE, pos);
            maid.swing(InteractionHand.MAIN_HAND);
            SurvivalLogic.log(maid, "harvested " + state.getBlock().getName().getString() + " at "
                    + pos.toShortString());
        }
    }

    /**
     * Walks the square patch around {@code center} once, honouring the configured radius
     * and arm reach.
     */
    private static void forEachPatchBlock(EntityMaid maid, BlockPos center, Consumer<BlockPos> action) {
        action.accept(center);
        int radius = SurvivalConfig.FARM_PATCH_RADIUS.get();
        if (radius <= 0) {
            return;
        }
        int processed = 1;
        int maxBlocks = (radius * 2 + 1) * (radius * 2 + 1);
        BlockPos.MutableBlockPos cursor = new BlockPos.MutableBlockPos();
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                if (dx == 0 && dz == 0) {
                    continue;
                }
                if (processed >= maxBlocks) {
                    return;
                }
                cursor.setWithOffset(center, dx, 0, dz);
                BlockPos pos = cursor.immutable();
                // Stay within arm reach: hoeing the far corner of a 9x9 field from one spot
                // would look like the maiden is working at range.
                if (maid.distanceToSqr(Vec3.atCenterOf(pos)) > 16.0D) {
                    continue;
                }
                action.accept(pos);
                processed++;
            }
        }
    }

    private static void workFarmBlock(EntityMaid maid, ServerLevel level, BlockPos pos, boolean prepareOnly) {
        BlockState state = level.getBlockState(pos);
        // Anything already growing or grown belongs to the harvest order, not to farming:
        // the farm goal only opens fresh ground and sows seeds.
        if (state.getBlock() instanceof CropBlock) {
            return;
        }
        boolean canTill = SurvivalLogic.mayTill(maid) && SurvivalLogic.canTill(state)
                && maid.getMainHandItem().getItem() instanceof HoeItem;
        if (canTill) {
            BlockState above = level.getBlockState(pos.above());
            if (!above.canBeReplaced() || above.liquid()) {
                return;
            }
            // Without a seed there is nothing to sow. On an explicit farm order she still opens
            // the patch (prepareOnly) so the field is ready when the seeds arrive; otherwise
            // skip it to avoid wasting hoe durability.
            if (!prepareOnly && !SurvivalLogic.hasCropSeed(maid)) {
                return;
            }
            if (!maid.canDestroyBlock(pos)) {
                return;
            }
            tillAndPlant(maid, level, pos, state);
            return;
        }
        if (state.getBlock() instanceof FarmBlock && SurvivalLogic.hasCropSeed(maid)) {
            plantSeed(maid, level, pos);
        }
    }

    /**
     * Cuts grass, tall grass and ferns. Their loot table rolls wheat seeds, which is how
     * the maiden refills her seed stock without harvesting an already planted field.
     */
    public static void harvestGrass(EntityMaid maid, BlockPos pos) {
        if (!(maid.level() instanceof ServerLevel level)) {
            return;
        }
        BlockState state = level.getBlockState(pos);
        if (!SurvivalLogic.isSeedGrass(state)) {
            return;
        }
        // A double plant only rolls seeds from its lower half. Walking to the upper half of
        // tall grass is normal, so redirect the cut to the base instead of wasting the trip.
        if (state.is(Blocks.TALL_GRASS) || state.is(Blocks.LARGE_FERN)) {
            BlockState below = level.getBlockState(pos.below());
            if (below.is(state.getBlock())) {
                pos = pos.below();
                state = below;
            }
        }
        if (!maid.canDestroyBlock(pos)) {
            return;
        }
        // Grass needs no tool at all, so use the loot table without wearing the hoe down.
        maid.dropResourcesToMaidInv(state, level, pos, level.getBlockEntity(pos), maid, ItemStack.EMPTY);
        level.destroyBlock(pos, false, maid);
        maid.swing(InteractionHand.MAIN_HAND);
        SurvivalLogic.log(maid, "cut grass at " + pos.toShortString() + " for seeds");
    }

    /**
     * Hoe the soil into farmland and immediately sow a seed on it.
     */
    private static void tillAndPlant(EntityMaid maid, ServerLevel level, BlockPos pos, BlockState state) {
        BlockHitResult hit = new BlockHitResult(Vec3.atCenterOf(pos), Direction.UP, pos, false);
        // A maid is not a Player, so the context is built without one; the hoe tilling
        // action does not need a player instance.
        UseOnContext context = new UseOnContext(level, null, InteractionHand.MAIN_HAND,
                maid.getMainHandItem(), hit);
        BlockState tilled = state.getToolModifiedState(context, ToolActions.HOE_TILL, false);
        if (tilled == null) {
            return;
        }
        level.setBlock(pos, tilled, 3);
        level.gameEvent(maid, GameEvent.BLOCK_CHANGE, pos);
        maid.swing(InteractionHand.MAIN_HAND);
        maid.getMainHandItem().hurtAndBreak(1, maid, entity -> entity.broadcastBreakEvent(InteractionHand.MAIN_HAND));
        SurvivalLogic.log(maid, "tilled soil at " + pos.toShortString());
        plantSeed(maid, level, pos);
    }

    private static void plantSeed(EntityMaid maid, ServerLevel level, BlockPos farmland) {
        BlockPos cropPos = farmland.above();
        BlockState cropState = level.getBlockState(cropPos);
        // Water is replaceable, so a flooded field would accept a seed and she would swim in.
        if (!cropState.canBeReplaced() || cropState.liquid()) {
            return;
        }
        IItemHandlerModifiable inventory = (IItemHandlerModifiable) maid.getAvailableInv(true);
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            ItemStack seed = inventory.getStackInSlot(slot);
            if (seed.isEmpty() || !(seed.getItem() instanceof BlockItem blockItem)
                    || !(blockItem.getBlock() instanceof CropBlock)) {
                continue;
            }
            if (!maid.placeItemBlock(cropPos, seed)) {
                continue;
            }
            ItemStack remaining = seed.copy();
            remaining.shrink(1);
            inventory.setStackInSlot(slot, remaining.isEmpty() ? ItemStack.EMPTY : remaining);
            maid.swing(InteractionHand.MAIN_HAND);
            return;
        }
    }

    /**
     * Removes one block, sends the tool sensitive drops to the maiden inventory and
     * damages the tool once.
     */
    public static boolean breakBlock(EntityMaid maid, ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.isAir() || !maid.canDestroyBlock(pos)) {
            return false;
        }
        ItemStack tool = maid.getMainHandItem();
        // Hard blocks (ores, stone) must be mined with the right tool, otherwise they would
        // vanish without a drop. Soft blocks such as dirt, grass or sand do not require a
        // specific tool, so a pickaxe must be allowed to open the ground for a shaft.
        if (state.requiresCorrectToolForDrops() && !tool.isCorrectToolForDrops(state)) {
            SurvivalLogic.log(maid, "cannot harvest " + pos.toShortString() + " with the current tool");
            return false;
        }
        maid.dropResourcesToMaidInv(state, level, pos, level.getBlockEntity(pos), maid, tool);
        level.destroyBlock(pos, false, maid);
        if (!tool.isEmpty() && tool.isDamageableItem()) {
            tool.hurtAndBreak(1, maid, entity -> entity.broadcastBreakEvent(InteractionHand.MAIN_HAND));
        }
        return true;
    }

    private MaidSurvivalHarvest() {
    }
}