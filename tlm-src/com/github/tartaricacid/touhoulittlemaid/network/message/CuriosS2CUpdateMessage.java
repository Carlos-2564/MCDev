/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraftforge.network.NetworkEvent$Context
 */
package com.github.tartaricacid.touhoulittlemaid.network.message;

import com.github.tartaricacid.touhoulittlemaid.compat.curios.CuriosCompat;
import java.util.function.Supplier;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

public record CuriosS2CUpdateMessage(int page) {
    public static void encode(CuriosS2CUpdateMessage message, FriendlyByteBuf buf) {
        buf.m_130130_(message.page());
    }

    public static CuriosS2CUpdateMessage decode(FriendlyByteBuf buf) {
        return new CuriosS2CUpdateMessage(buf.m_130242_());
    }

    public static void handle(CuriosS2CUpdateMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isClient()) {
            context.enqueueWork(() -> CuriosCompat.clientUpdatePage(message.page()));
        }
        context.setPacketHandled(true);
    }
}

