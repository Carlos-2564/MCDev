/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraftforge.eventbus.api.EventPriority
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.github.tartaricacid.touhoulittlemaid.event.maid;

import com.github.tartaricacid.touhoulittlemaid.api.event.InteractMaidEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public final class DismountMaidEvent {
    @SubscribeEvent(priority=EventPriority.LOW)
    public static void onInteract(InteractMaidEvent event) {
        Player player = event.getPlayer();
        EntityMaid maid = event.getMaid();
        if (player.m_6144_() && !player.m_21205_().m_150930_((Item)InitItems.KAPPA_COMPASS.get())) {
            if (maid.m_20202_() == null && maid.m_20197_().isEmpty()) {
                return;
            }
            if (maid.m_20202_() != null) {
                maid.m_8127_();
            }
            if (!maid.m_20197_().isEmpty()) {
                maid.m_20153_();
            }
            event.setCanceled(true);
        }
    }
}

