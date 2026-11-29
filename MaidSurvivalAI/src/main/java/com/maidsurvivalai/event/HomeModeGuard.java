package com.maidsurvivalai.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.MaidSurvivalAI;
import com.maidsurvivalai.SurvivalConfig;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.maidsurvivalai.task.MaidSurvivalTask;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Safety net for the home mode restriction that a mining shaft lifts.
 *
 * <p>{@link SurvivalLogic#suspendHomeMode} turns the Touhou Little Maid home mode off so a
 * staircase shaft can leave the work area without being teleported home. The normal restore
 * happens in the strategy task, but that behaviour only runs while the maid is on the survival
 * task. If the player switches her to another task (or disables the mod) while she is deep
 * underground, this guard puts the restriction back.</p>
 */
@Mod.EventBusSubscriber(modid = MaidSurvivalAI.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class HomeModeGuard {

    private static final int CHECK_INTERVAL = 100;

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        if (!(event.getEntity() instanceof EntityMaid maid) || maid.level().isClientSide()) {
            return;
        }
        if (maid.tickCount % CHECK_INTERVAL != 0) {
            return;
        }
        if (maid.getTask() instanceof MaidSurvivalTask && SurvivalConfig.ENABLED.get()) {
            return;
        }
        SurvivalLogic.forceRestoreHomeMode(maid);
    }

    private HomeModeGuard() {
    }
}