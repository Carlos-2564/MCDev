/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraftforge.network.NetworkEvent$Context
 */
package com.github.tartaricacid.touhoulittlemaid.network.message.ai;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ai.SyncMaidAIDataMessage;
import java.util.function.Supplier;
import javax.annotation.Nullable;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.network.NetworkEvent;

public record OpenMaidAIChatMessage(int entityId) {
    public OpenMaidAIChatMessage(EntityMaid maid) {
        this(maid.m_19879_());
    }

    public static void encode(OpenMaidAIChatMessage message, FriendlyByteBuf buf) {
        buf.m_130130_(message.entityId);
    }

    public static OpenMaidAIChatMessage decode(FriendlyByteBuf buf) {
        int entityId = buf.m_130242_();
        return new OpenMaidAIChatMessage(entityId);
    }

    public static void handle(OpenMaidAIChatMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isServer()) {
            context.enqueueWork(() -> OpenMaidAIChatMessage.handle(message, ((NetworkEvent.Context)contextSupplier.get()).getSender()));
        }
        context.setPacketHandled(true);
    }

    private static void handle(OpenMaidAIChatMessage message, @Nullable ServerPlayer player) {
        if (player == null) {
            return;
        }
        Entity entity = player.f_19853_.m_6815_(message.entityId);
        if (entity instanceof EntityMaid) {
            EntityMaid maid = (EntityMaid)entity;
            NetworkHandler.sendToClientPlayer(new SyncMaidAIDataMessage(maid, player), (Player)player);
        }
    }
}

