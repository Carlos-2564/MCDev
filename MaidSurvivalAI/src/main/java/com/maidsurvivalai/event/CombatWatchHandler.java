package com.maidsurvivalai.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.MaidSurvivalAI;
import com.maidsurvivalai.survival.CombatTracker;
import com.maidsurvivalai.task.MaidSurvivalTask;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Drives {@link CombatTracker} once per tick for maids that run the survival task.
 *
 * <p>A behaviour cannot do this job: it would have to sit on a priority slot every tick and
 * would then compete with the attack behaviours themselves.</p>
 */
@Mod.EventBusSubscriber(modid = MaidSurvivalAI.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class CombatWatchHandler {

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        if (!(event.getEntity() instanceof EntityMaid maid) || maid.level().isClientSide()) {
            return;
        }
        if (!(maid.getTask() instanceof MaidSurvivalTask)) {
            return;
        }
        CombatTracker.tick(maid);
    }

    private CombatWatchHandler() {
    }
}