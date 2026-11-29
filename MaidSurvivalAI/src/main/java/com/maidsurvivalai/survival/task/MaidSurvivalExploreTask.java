package com.maidsurvivalai.survival.task;

import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidCheckRateTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.SurvivalConfig;
import com.maidsurvivalai.survival.SurvivalGoal;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.google.common.collect.ImmutableMap;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.WalkTarget;

/**
 * Wanders to a random reachable spot around the maiden, always inside her
 * restriction area so exploration never drags her away from home.
 */
public class MaidSurvivalExploreTask extends MaidCheckRateTask {

    private static final float SPEED = 0.6F;

    public MaidSurvivalExploreTask() {
        super(ImmutableMap.of(MemoryModuleType.WALK_TARGET, net.minecraft.world.entity.ai.memory.MemoryStatus.VALUE_ABSENT));
        this.setMaxCheckRate(60);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, EntityMaid maid) {
        if (!super.checkExtraStartConditions(level, maid)) {
            return false;
        }
        if (!SurvivalLogic.goalIs(maid, SurvivalGoal.EXPLORE)) {
            return false;
        }
        if (SurvivalLogic.shouldRetreat(maid) || SurvivalLogic.hasThreat(maid, SurvivalLogic.THREAT_RADIUS)) {
            return false;
        }
        return !maid.isPassenger();
    }

    @Override
    protected void start(ServerLevel level, EntityMaid maid, long gameTime) {
        int radius = SurvivalConfig.EXPLORE_RADIUS.get();
        BlockPos origin = maid.blockPosition();
        BlockPos target = null;
        for (int attempt = 0; attempt < 16 && target == null; attempt++) {
            double angle = maid.getRandom().nextDouble() * Math.PI * 2.0D;
            int distance = 4 + maid.getRandom().nextInt(Math.max(1, radius - 4));
            int x = origin.getX() + (int) Math.round(Math.cos(angle) * distance);
            int z = origin.getZ() + (int) Math.round(Math.sin(angle) * distance);
            for (int dy = 3; dy >= -3; dy--) {
                BlockPos candidate = new BlockPos(x, origin.getY() + dy, z);
                if (!level.getBlockState(candidate).isAir() || !level.getBlockState(candidate.above()).isAir()) {
                    continue;
                }
                if (!level.getBlockState(candidate.below()).isSolid()) {
                    continue;
                }
                if (!maid.isWithinRestriction(candidate) || !maid.canPathReach(candidate)) {
                    continue;
                }
                target = candidate;
                break;
            }
        }
        if (target != null) {
            maid.getBrain().setMemory(MemoryModuleType.WALK_TARGET, new WalkTarget(target, SPEED, 0));
            SurvivalLogic.log(maid, "exploring to " + target.toShortString());
        }
    }

    @Override
    protected boolean canStillUse(ServerLevel level, EntityMaid maid, long gameTime) {
        return false;
    }
}