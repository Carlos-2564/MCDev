package com.maidsurvivalai.event;

import com.github.tartaricacid.touhoulittlemaid.api.event.MaidPickupEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.MaidSurvivalAI;
import com.maidsurvivalai.survival.InventoryCleanup;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Stops maids from picking up the junk that {@link InventoryCleanup} just threw away.
 *
 * <p>Without this a maid with an empty slot walks straight back to her own dump pile and
 * refills the slot, so the cleanup would be undone within seconds. Players are not
 * affected: the vanilla item pickup path does not fire {@link MaidPickupEvent}.</p>
 */
@Mod.EventBusSubscriber(modid = MaidSurvivalAI.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class PickupGuard {

    private PickupGuard() {
    }

    @SubscribeEvent
    public static void onItemPickupPre(MaidPickupEvent.ItemResultPre event) {
        EntityMaid maid = event.getMaid();
        if (maid.level().isClientSide()) {
            return;
        }
        if (InventoryCleanup.isGuarded(event.getEntityItem().getUUID(), maid.level().getGameTime())) {
            // The event result is only honoured when it is canceled, see EntityMaid#pickupItem.
            event.setCanPickup(false);
            event.setCanceled(true);
        }
    }
}