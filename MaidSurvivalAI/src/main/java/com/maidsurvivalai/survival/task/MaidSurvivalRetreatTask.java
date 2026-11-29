package com.maidsurvivalai.survival.task;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.google.common.collect.ImmutableMap;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.WalkTarget;
import net.minecraft.world.entity.monster.Monster;

import java.util.Optional;

/**
 * Low health escape behaviour. It runs above the attack behaviours so a hurt
 * maiden stops trading blows and walks away from the closest threat.
 */
public class MaidSurvivalRetreatTask extends Behavior<EntityMaid> {

    private static final float SPEED = 1.0F;

    public MaidSurvivalRetreatTask() {
        super(ImmutableMap.of(), 20, 40);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, EntityMaid maid) {
        return SurvivalLogic.shouldRetreat(maid);
    }

    @Override
    protected void start(ServerLevel level, EntityMaid maid, long gameTime) {
        maid.getBrain().eraseMemory(MemoryModuleType.ATTACK_TARGET);
        maid.getBrain().eraseMemory(MemoryModuleType.ATTACK_COOLING_DOWN);

        LivingEntity threat = maid.getLastHurtByMob();
        if (threat == null || !threat.isAlive()) {
            Optional<Monster> monster = SurvivalLogic.nearestMonster(maid, SurvivalLogic.THREAT_RADIUS);
            threat = monster.orElse(null);
        }
        if (threat == null) {
            return;
        }
        if (maid.isPassenger()) {
            maid.stopRiding();
        }
        BlockPos target = findFleePos(level, maid, threat);
        if (target != null) {
            maid.getBrain().setMemory(MemoryModuleType.WALK_TARGET, new WalkTarget(target, SPEED, 0));
            SurvivalLogic.log(maid, "retreating to " + target.toShortString());
        }
    }

    private BlockPos findFleePos(ServerLevel level, EntityMaid maid, LivingEntity threat) {
        double dx = maid.getX() - threat.getX();
        double dz = maid.getZ() - threat.getZ();
        double length = Math.max(1.0E-4D, Math.sqrt(dx * dx + dz * dz));
        double ux = dx / length;
        double uz = dz / length;
        BlockPos origin = maid.blockPosition();
        double[] angles = {0.0D, 0.6D, -0.6D, 1.2D, -1.2D, 1.8D, -1.8D, 2.5D, -2.5D};
        int[] distances = {10, 8, 12, 6};
        for (int distance : distances) {
            for (double angle : angles) {
                double cos = Math.cos(angle);
                double sin = Math.sin(angle);
                int x = origin.getX() + (int) Math.round((ux * cos - uz * sin) * distance);
                int z = origin.getZ() + (int) Math.round((ux * sin + uz * cos) * distance);
                for (int dy = 2; dy >= -3; dy--) {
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
                    return candidate;
                }
            }
        }
        return null;
    }

    @Override
    protected boolean canStillUse(ServerLevel level, EntityMaid maid, long gameTime) {
        return SurvivalLogic.shouldRetreat(maid);
    }
}