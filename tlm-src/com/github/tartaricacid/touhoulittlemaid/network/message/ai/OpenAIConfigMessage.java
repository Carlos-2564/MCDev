/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.player.Player
 *  net.minecraftforge.network.NetworkEvent$Context
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.network.message.ai;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.site.AvailableSites;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ai.SyncAISitesMessage;
import com.github.tartaricacid.touhoulittlemaid.util.GameModeUtil;
import java.util.Collections;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkEvent;
import org.jetbrains.annotations.Nullable;

public class OpenAIConfigMessage {
    public static void sendToServer() {
        NetworkHandler.CHANNEL.sendToServer((Object)new OpenAIConfigMessage());
    }

    public static void encode(OpenAIConfigMessage message, FriendlyByteBuf buf) {
    }

    public static OpenAIConfigMessage decode(FriendlyByteBuf buf) {
        return new OpenAIConfigMessage();
    }

    public static void handle(OpenAIConfigMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isServer()) {
            context.enqueueWork(() -> OpenAIConfigMessage.onHandle(context.getSender()));
        }
        context.setPacketHandled(true);
    }

    private static void onHandle(@Nullable ServerPlayer player) {
        if (player == null) {
            return;
        }
        if (GameModeUtil.canEditSite((Player)player)) {
            SyncAISitesMessage msg = new SyncAISitesMessage(AvailableSites.LLM_SITES, AvailableSites.TTS_SITES, false);
            NetworkHandler.sendToClientPlayer(msg, (Player)player);
        } else {
            SyncAISitesMessage msg = new SyncAISitesMessage(Collections.emptyMap(), Collections.emptyMap(), true);
            NetworkHandler.sendToClientPlayer(msg, (Player)player);
        }
    }
}

