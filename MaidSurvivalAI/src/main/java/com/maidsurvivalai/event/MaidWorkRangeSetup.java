package com.maidsurvivalai.event;

import com.github.tartaricacid.touhoulittlemaid.config.subconfig.MaidConfig;
import com.maidsurvivalai.MaidSurvivalAI;
import com.maidsurvivalai.SurvivalConfig;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;

/**
 * Widens the Touhou Little Maid work area.
 *
 * <p>{@code SchedulePos#restrictTo} rewrites the maid restriction to
 * {@code MaidConfig.MAID_WORK_RANGE} every forty ticks, so writing the radius on the entity
 * would be overwritten at once. Updating the config value itself makes every restriction
 * refresh, every work area search and the teleport threshold use the wider range.</p>
 *
 * <p>This is a deliberate, documented override of another mod's config value: set
 * {@code [tuning] workRange = 0} to keep the Touhou Little Maid value.</p>
 */
@Mod.EventBusSubscriber(modid = MaidSurvivalAI.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class MaidWorkRangeSetup {

    private MaidWorkRangeSetup() {
    }

    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(MaidWorkRangeSetup::applyWorkRange);
    }

    private static void applyWorkRange() {
        try {
            int range = SurvivalConfig.WORK_RANGE.get();
            if (range <= 0 || MaidConfig.MAID_WORK_RANGE == null) {
                return;
            }
            int current = MaidConfig.MAID_WORK_RANGE.get();
            if (current == range) {
                return;
            }
            MaidConfig.MAID_WORK_RANGE.set(range);
            MaidSurvivalAI.LOGGER.info("Maid work range raised from {} to {}.", current, range);
        } catch (RuntimeException exception) {
            MaidSurvivalAI.LOGGER.warn("Could not raise the maid work range: {}", exception.toString());
        }
    }
}