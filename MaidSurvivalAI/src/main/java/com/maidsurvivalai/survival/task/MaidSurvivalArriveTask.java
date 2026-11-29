package com.maidsurvivalai.survival.task;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.google.common.collect.ImmutableMap;
import com.maidsurvivalai.survival.SurvivalGoal;
import com.maidsurvivalai.survival.SurvivalLogic;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.behavior.PositionTracker;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.ai.memory.WalkTarget;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;

import java.util.Optional;

/**
 * Single arrival behaviour for every gathering goal.
 * <p>
 * The stock {@code MaidArriveAtBlockTask} starts whenever TARGET_POS is present and always
 * clears TARGET_POS afterwards, so registering one per goal made the highest priority one
 * (wood) swallow the targets of mining, stone gathering and farming. This class dispatches on
 * the block that was actually targeted instead, so a single behaviour can serve all goals.
 */
public class MaidSurvivalArriveTask extends Behavior<EntityMaid> {

    private final double closeEnoughDist;

    public MaidSurvivalArriveTask(double closeEnoughDist) {
        super(ImmutableMap.of(InitEntities.TARGET_POS.get(), MemoryStatus.VALUE_PRESENT));
        this.closeEnoughDist = closeEnoughDist;
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, EntityMaid maid) {
        Optional<PositionTracker> tracker = maid.getBrain().getMemory(InitEntities.TARGET_POS.get());
        if (tracker.isEmpty()) {
            return false;
        }
        Vec3 target = tracker.get().currentPosition();
        if (maid.distanceToSqr(target) <= closeEnoughDist * closeEnoughDist) {
            return true;
        }
        // The walk target was replaced or lost while on the way: drop the stale work target.
        Optional<WalkTarget> walkTarget = maid.getBrain().getMemory(MemoryModuleType.WALK_TARGET);
        if (walkTarget.isEmpty() || !walkTarget.get().getTarget().currentPosition().equals(target)) {
            maid.getBrain().eraseMemory(InitEntities.TARGET_POS.get());
        }
        return false;
    }

    @Override
    protected void start(ServerLevel level, EntityMaid maid, long gameTime) {
        Optional<PositionTracker> tracker = maid.getBrain().getMemory(InitEntities.TARGET_POS.get());
        if (tracker.isEmpty()) {
            return;
        }
        BlockPos target = tracker.get().currentBlockPosition();
        handle(maid, level, target);
        maid.getBrain().eraseMemory(InitEntities.TARGET_POS.get());
        maid.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
    }

    private static void handle(EntityMaid maid, ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.is(BlockTags.LOGS)) {
            MaidSurvivalHarvest.harvestTree(maid, pos);
            return;
        }
        if (state.is(Tags.Blocks.ORES)) {
            MaidSurvivalHarvest.harvestVein(maid, pos);
            return;
        }
        if (state.is(Blocks.STONE) || state.is(Blocks.DEEPSLATE)) {
            MaidSurvivalHarvest.harvestStone(maid, pos);
            return;
        }
        if (SurvivalLogic.isSeedGrass(state)) {
            MaidSurvivalHarvest.harvestGrass(maid, pos);
            return;
        }
        if (SurvivalLogic.goalIs(maid, SurvivalGoal.HARVEST)) {
            // Harvest order: only ripe crops, and only around this block. Nothing is tilled
            // or sown, so ordering a harvest never turns into a planting session.
            MaidSurvivalHarvest.harvestReadyPatch(maid, pos);
            return;
        }
        if (state.getBlock() instanceof CropBlock || state.getBlock() instanceof FarmBlock
                || SurvivalLogic.canTill(state)) {
            // Work a small patch around the target instead of a single block, so the field
            // gets tilled and sowed at a useful rate.
            MaidSurvivalHarvest.harvestFarmPatch(maid, pos);
        }
    }
}