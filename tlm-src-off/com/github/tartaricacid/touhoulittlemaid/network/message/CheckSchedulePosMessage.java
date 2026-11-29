/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.chat.Component
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.network.NetworkEvent$Context
 */
package com.github.tartaricacid.touhoulittlemaid.network.message;

import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.AbstractMaidContainerGui;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.other.CheckSchedulePosGui;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;

public class CheckSchedulePosMessage {
    private final Component tips;

    public CheckSchedulePosMessage(Component tips) {
        this.tips = tips;
    }

    public static void encode(CheckSchedulePosMessage message, FriendlyByteBuf buf) {
        buf.writeComponent(message.tips);
    }

    public static CheckSchedulePosMessage decode(FriendlyByteBuf buf) {
        return new CheckSchedulePosMessage(buf.readComponent());
    }

    public static void handle(CheckSchedulePosMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isClient()) {
            context.enqueueWork(() -> CheckSchedulePosMessage.onHandle(message));
        }
        context.setPacketHandled(true);
    }

    @OnlyIn(value=Dist.CLIENT)
    private static void onHandle(CheckSchedulePosMessage message) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {
            return;
        }
        Screen screen = mc.screen;
        if (screen instanceof AbstractMaidContainerGui) {
            AbstractMaidContainerGui parent = (AbstractMaidContainerGui)screen;
            mc.setScreen((Screen)new CheckSchedulePosGui(parent, message.tips));
        }
    }
}

