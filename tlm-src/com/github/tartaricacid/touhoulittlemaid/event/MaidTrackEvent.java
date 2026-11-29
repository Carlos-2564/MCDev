/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.event.entity.player.PlayerEvent$StartTracking
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.github.tartaricacid.touhoulittlemaid.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.SyncBaubleMessage;
import com.github.tartaricacid.touhoulittlemaid.network.message.SyncYsmMaidDataMessage;
import it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid="touhou_little_maid")
public class MaidTrackEvent {
    @SubscribeEvent
    public static void onTrackingPlayer(PlayerEvent.StartTracking event) {
        Entity target = event.getTarget();
        Player player = event.getEntity();
        if (target instanceof EntityMaid) {
            Int2ObjectSortedMap<ItemStack> syncClientBauble;
            EntityMaid maid = (EntityMaid)target;
            if (maid.isYsmModel()) {
                SyncYsmMaidDataMessage message = new SyncYsmMaidDataMessage(maid.m_19879_(), maid.rouletteAnim, maid.rouletteAnimPlaying, maid.roamingVars);
                NetworkHandler.sendToClientPlayer(message, player);
            }
            if (!(syncClientBauble = maid.getMaidBauble().getSyncClientBauble(maid)).isEmpty()) {
                SyncBaubleMessage msg = SyncBaubleMessage.fullSync(maid.m_19879_(), syncClientBauble);
                NetworkHandler.sendToClientPlayer(msg, player);
            }
        }
    }
}

