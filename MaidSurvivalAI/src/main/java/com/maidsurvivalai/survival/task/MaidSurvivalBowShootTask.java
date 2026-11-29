package com.maidsurvivalai.survival.task;

import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidShootTargetTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.BowItem;

/**
 * Touhou Little Maid bow behaviour accepts any {@code ProjectileWeaponItem}, so with a
 * crossbow in hand it would charge the crossbow and then fire through the bow code path.
 * This subclass keeps the behaviour for bows only; crossbows are handled by
 * {@code MaidCrossbowAttack}, which runs its own charge state machine.
 */
public class MaidSurvivalBowShootTask extends MaidShootTargetTask {

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, EntityMaid maid) {
        return maid.getMainHandItem().getItem() instanceof BowItem
                && super.checkExtraStartConditions(level, maid);
    }
}