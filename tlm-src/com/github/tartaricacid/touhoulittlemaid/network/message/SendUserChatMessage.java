/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.network.NetworkEvent$Context
 */
package com.github.tartaricacid.touhoulittlemaid.network.message;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.ChatClientInfo;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.network.NetworkEvent;

public class SendUserChatMessage {
    private final int maidId;
    private final String message;
    private final ChatClientInfo clientInfo;

    public SendUserChatMessage(int maidId, String message, ChatClientInfo clientInfo) {
        this.maidId = maidId;
        this.message = message;
        this.clientInfo = clientInfo;
    }

    public static void encode(SendUserChatMessage message, FriendlyByteBuf buf) {
        buf.m_130130_(message.maidId);
        buf.m_130070_(message.message);
        message.clientInfo.encode(buf);
    }

    public static SendUserChatMessage decode(FriendlyByteBuf buf) {
        int maidId = buf.m_130242_();
        String message = buf.m_130277_();
        ChatClientInfo clientInfo = ChatClientInfo.decode(buf);
        return new SendUserChatMessage(maidId, message, clientInfo);
    }

    public static void handle(SendUserChatMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isServer()) {
            context.enqueueWork(() -> SendUserChatMessage.onHandle(message, context));
        }
        context.setPacketHandled(true);
    }

    private static void onHandle(SendUserChatMessage message, NetworkEvent.Context context) {
        EntityMaid maid;
        ServerPlayer sender = context.getSender();
        if (sender == null) {
            return;
        }
        Entity entity = sender.f_19853_.m_6815_(message.maidId);
        if (entity instanceof EntityMaid && (maid = (EntityMaid)entity).m_21830_((LivingEntity)sender) && maid.m_6084_()) {
            maid.getAiChatManager().chat(message.message, message.clientInfo, sender);
        }
    }
}

