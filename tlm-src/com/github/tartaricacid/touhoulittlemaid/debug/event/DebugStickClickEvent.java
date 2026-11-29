/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.util.VisibleForDebug
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Items
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.github.tartaricacid.touhoulittlemaid.debug.event;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.api.event.InteractMaidEvent;
import com.github.tartaricacid.touhoulittlemaid.debug.target.DebugMaidManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.UUID;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.VisibleForDebug;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
@VisibleForDebug
public class DebugStickClickEvent {
    @SubscribeEvent
    public static void onInteract(InteractMaidEvent event) {
        Player player = event.getPlayer();
        EntityMaid maid = event.getMaid();
        if (player.m_21205_().m_150930_(Items.f_42751_) && TouhouLittleMaid.DEBUG) {
            if (player.m_6144_()) {
                maid.m_21816_(UUID.randomUUID());
                maid.f_19853_.m_7605_((Entity)maid, (byte)7);
                if (!event.getWorld().f_46443_) {
                    player.m_213846_((Component)Component.m_237115_((String)"debug.touhou_little_maid.debug_stick.random_owner_uuid"));
                }
            } else if (!event.getWorld().f_46443_) {
                DebugMaidManager.triggerDebuggingMaid((ServerPlayer)player, maid);
            }
            event.setCanceled(true);
        }
    }
}

