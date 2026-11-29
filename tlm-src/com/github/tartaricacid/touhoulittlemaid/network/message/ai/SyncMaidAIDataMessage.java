/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.network.NetworkEvent$Context
 */
package com.github.tartaricacid.touhoulittlemaid.network.message.ai;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.site.ClientAvailableSitesSync;
import com.github.tartaricacid.touhoulittlemaid.capability.ChatTokensCapability;
import com.github.tartaricacid.touhoulittlemaid.capability.ChatTokensCapabilityProvider;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.AIChatScreen;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.AIConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;

public record SyncMaidAIDataMessage(int entityId, CompoundTag configData, int currentTokens, int maxTokens) {
    public SyncMaidAIDataMessage(EntityMaid maid, ServerPlayer player) {
        this(maid.m_19879_(), maid.getAiChatManager().writeToTag(new CompoundTag()), player.getCapability(ChatTokensCapabilityProvider.CHAT_TOKENS_CAP).map(ChatTokensCapability::getCount).orElse(0), (Integer)AIConfig.MAX_TOKENS_PER_PLAYER.get());
    }

    public static void encode(SyncMaidAIDataMessage message, FriendlyByteBuf buf) {
        buf.m_130130_(message.entityId);
        buf.m_130079_(message.configData);
        ClientAvailableSitesSync.writeToNetwork(buf);
        buf.m_130130_(message.currentTokens);
        buf.m_130130_(message.maxTokens);
    }

    public static SyncMaidAIDataMessage decode(FriendlyByteBuf buf) {
        int entityId = buf.m_130242_();
        CompoundTag configData = Objects.requireNonNullElse(buf.m_130260_(), new CompoundTag());
        ClientAvailableSitesSync.readFromNetwork(buf);
        int currentTokens = buf.m_130242_();
        int maxTokens = buf.m_130242_();
        return new SyncMaidAIDataMessage(entityId, configData, currentTokens, maxTokens);
    }

    public static void handle(SyncMaidAIDataMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isClient()) {
            context.enqueueWork(() -> SyncMaidAIDataMessage.handle(message));
        }
        context.setPacketHandled(true);
    }

    @OnlyIn(value=Dist.CLIENT)
    private static void handle(SyncMaidAIDataMessage message) {
        ClientLevel level = Minecraft.m_91087_().f_91073_;
        LocalPlayer player = Minecraft.m_91087_().f_91074_;
        if (level == null || player == null) {
            Minecraft.m_91087_().m_91152_(null);
            return;
        }
        Entity entity = level.m_6815_(message.entityId);
        if (entity instanceof EntityMaid) {
            EntityMaid maid = (EntityMaid)entity;
            maid.getAiChatManager().readFromTag(message.configData);
            AIChatScreen chatScreen = new AIChatScreen(maid);
            chatScreen.updateTokens(message.currentTokens, message.maxTokens);
            Minecraft.m_91087_().m_91152_((Screen)chatScreen);
        } else {
            Minecraft.m_91087_().m_91152_(null);
        }
    }
}

