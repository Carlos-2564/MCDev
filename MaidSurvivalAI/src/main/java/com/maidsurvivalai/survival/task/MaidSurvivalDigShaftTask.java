package com.maidsurvivalai.survival.task;

import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidCheckRateTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.ImmutableMap;
import com.maidsurvivalai.SurvivalConfig;
import com.maidsurvivalai.survival.SurvivalGoal;
import com.maidsurvivalai.survival.SurvivalLogic;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.ai.memory.WalkTarget;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.Tags;

/**
 * Digs a descending staircase shaft to look for ores.
 * <p>
 * This only runs when the owner <b>explicitly ordered</b> mining, i.e. the survival goal is
 * {@link SurvivalGoal#ORE} and it was set manually. Autonomous goal rotation never digs shafts:
 * in that mode the maiden only mines ores that are already exposed and otherwise waits.
 * <p>
 * Every activation carves one staircase step: the block in front of her feet and the block
 * below it, then she walks into the opening and drops one block. Straight vertical shafts are
 * deliberately not used - she cannot climb back out of a 1x1 hole, and would take fall damage.
 */
public class MaidSurvivalDigShaftTask extends MaidCheckRateTask {

    private Direction direction = Direction.NORTH;
    private int steps;

    public MaidSurvivalDigShaftTask() {
        super(ImmutableMap.of(MemoryModuleType.WALK_TARGET, MemoryStatus.VALUE_ABSENT));
        setMaxCheckRate(20);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, EntityMaid maid) {
        if (!super.checkExtraStartConditions(level, maid)) {
            return false;
        }
        if (!SurvivalConfig.ENABLED.get() || !SurvivalConfig.MINE_ORES.get() || !SurvivalConfig.MINE_SHAFTS.get()) {
            return false;
        }
        // The owner must have ordered mining; the autonomous rotation must not dig.
        if (!SurvivalLogic.goalIs(maid, SurvivalGoal.ORE) || !SurvivalLogic.state(maid).isForced()) {
            return false;
        }
        // If a mineable ore is exposed and reachable right around her, mine it instead of
        // opening a shaft. Without this guard the ore search (which only re-checks every
        // 120+ ticks) and the shaft (every ~20 ticks) could race, and she might dig a step
        // while a perfectly good vein is one block away.
        if (!SurvivalLogic.belowShaftTop(maid) && oreNearby(level, maid)) {
            return false;
        }
        if (maid.isInLava() || maid.isInWater() || maid.isPassenger() || maid.isSleeping()) {
            return false;
        }
        if (maid.blockPosition().getY() <= level.getMinBuildHeight() + 2) {
            return false;
        }
        return SurvivalLogic.ensurePickaxe(maid);
    }

    @Override
    protected void start(ServerLevel level, EntityMaid maid, long gameTime) {
        for (int attempt = 0; attempt < 4; attempt++) {
            if (digStep(level, maid, direction)) {
                if (++steps >= SurvivalConfig.SHAFT_DEPTH.get()) {
                    steps = 0;
                    direction = direction.getClockWise();
                }
                return;
            }
            direction = direction.getClockWise();
            steps = 0;
        }
        SurvivalLogic.log(maid, "no safe direction left to dig a mining shaft");
    }

    /**
     * One staircase step. Returns false when this direction is blocked or unsafe.
     */
    private boolean digStep(ServerLevel level, EntityMaid maid, Direction dir) {
        BlockPos feet = maid.blockPosition();
        BlockPos ahead = feet.relative(dir);
        BlockPos step = ahead.below();
        BlockPos floor = step.below();
        if (floor.getY() <= level.getMinBuildHeight()) {
            return false;
        }
        if (!canOpen(level, maid, ahead) || !canOpen(level, maid, step)) {
            return false;
        }
        // Without a solid floor she would fall into a cave instead of walking down a stair.
        BlockState floorState = level.getBlockState(floor);
        if (!floorState.isFaceSturdy(level, floor, Direction.UP)) {
            return false;
        }
        if (!level.getFluidState(ahead).isEmpty() || !level.getFluidState(step).isEmpty()) {
            return false;
        }
        if (hasLavaAround(level, ahead) || hasLavaAround(level, step)) {
            return false;
        }

        // Touhou Little Maid teleports a home mode maid back to her work point once she is
        // further away than radius + 4, which would abort every shaft after a few steps.
        // Lift the restriction while she digs; it is restored when the order ends.
        SurvivalLogic.suspendHomeMode(maid);
        SurvivalLogic.markShaftTop(maid);
        // Without a wide leash the follow behaviour drags her back to the owner (and so
        // out of the shaft) after ten blocks of depth, which looked like "dig a few steps,
        // climb out and start somewhere else".
        SurvivalLogic.applyMiningLeash(maid);

        MaidSurvivalHarvest.breakBlock(maid, level, ahead);
        MaidSurvivalHarvest.breakBlock(maid, level, step);
        if (!level.getBlockState(ahead).isAir() || !level.getBlockState(step).isAir()) {
            return false;
        }

        // Ores that the new opening exposes are mined right away: deeper than the maid's
        // restriction area the normal ore search would never find them.
        mineExposedOres(level, maid, ahead);
        mineExposedOres(level, maid, step);

        // Keep the tunnel lit: the stock torch search cannot reach down here because it
        // stays inside the maid restriction area and eight blocks around her owner.
        SurvivalLogic.tryPlaceTorch(maid, level, step);

        maid.getBrain().setMemory(MemoryModuleType.WALK_TARGET,
                new WalkTarget(Vec3.atBottomCenterOf(step), 0.55F, 0));
        SurvivalLogic.log(maid, "dug shaft step at " + step.toShortString());
        return true;
    }

    /**
     * True when an ore block she could actually mine is nearby and path-reachable.
     */
    private static boolean oreNearby(ServerLevel level, EntityMaid maid) {
        BlockPos center = maid.blockPosition();
        int radius = 5;
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-radius, -3, -radius), center.offset(radius, 3, radius))) {
            BlockState state = level.getBlockState(pos);
            if (!state.is(Tags.Blocks.ORES)) {
                continue;
            }
            if (!maid.getMainHandItem().isCorrectToolForDrops(state)) {
                continue;
            }
            BlockPos target = pos.immutable();
            if (!maid.canDestroyBlock(target)) {
                continue;
            }
            if (maid.canPathReach(target)) {
                return true;
            }
        }
        return false;
    }

    private static boolean canOpen(ServerLevel level, EntityMaid maid, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (state.isAir()) {
            return true;
        }
        if (state.is(Blocks.LAVA) || state.is(Blocks.WATER) || state.is(Blocks.BEDROCK)) {
            return false;
        }
        if (state.getDestroySpeed(level, pos) < 0.0F) {
            return false;
        }
        return maid.canDestroyBlock(pos);
    }

    private static boolean hasLavaAround(ServerLevel level, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            if (level.getBlockState(pos.relative(direction)).is(Blocks.LAVA)) {
                return true;
            }
        }
        return false;
    }

    private static void mineExposedOres(ServerLevel level, EntityMaid maid, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            BlockPos neighbour = pos.relative(direction);
            BlockState state = level.getBlockState(neighbour);
            if (!state.is(Tags.Blocks.ORES)) {
                continue;
            }
            if (!maid.getMainHandItem().isCorrectToolForDrops(state)) {
                continue;
            }
            MaidSurvivalHarvest.harvestVein(maid, neighbour);
        }
    }

    @Override
    protected boolean canStillUse(ServerLevel level, EntityMaid maid, long gameTime) {
        // The whole job was done inside start(); do not hold the priority slot.
        return false;
    }
}
