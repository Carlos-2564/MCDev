/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.network.NetworkEvent$Context
 */
package com.github.tartaricacid.touhoulittlemaid.network.message;

import com.github.tartaricacid.touhoulittlemaid.config.subconfig.MaidConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitTrigger;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.network.NetworkEvent;

public record YsmMaidModelMessage(int maidId, String modeId, String texture, Component name) {
    public static void encode(YsmMaidModelMessage message, FriendlyByteBuf buf) {
        buf.writeInt(message.maidId);
        buf.writeUtf(message.modeId);
        buf.writeUtf(message.texture);
        buf.writeComponent(message.name);
    }

    public static YsmMaidModelMessage decode(FriendlyByteBuf buf) {
        return new YsmMaidModelMessage(buf.readInt(), buf.readUtf(), buf.readUtf(), buf.readComponent());
    }

    public static void handle(YsmMaidModelMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isServer()) {
            context.enqueueWork(() -> {
                EntityMaid maid;
                ServerPlayer sender = context.getSender();
                if (sender == null) {
                    return;
                }
                Entity entity = sender.level.getEntity(message.maidId);
                if (entity instanceof EntityMaid && (maid = (EntityMaid)entity).isOwnedBy((LivingEntity)sender)) {
                    if (sender.isCreative() || ((Boolean)MaidConfig.MAID_CHANGE_MODEL.get()).booleanValue()) {
                        maid.setIsYsmModel(true);
                        maid.setYsmModel(message.modeId, message.texture, message.name);
                        InitTrigger.MAID_EVENT.trigger(sender, "change_maid_model");
                    } else {
                        sender.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.change_model.disabled"));
                    }
                }
            });
        }
        context.setPacketHandled(true);
    }
}

