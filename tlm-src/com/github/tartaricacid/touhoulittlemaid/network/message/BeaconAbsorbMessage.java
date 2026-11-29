/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.network.NetworkEvent$Context
 */
package com.github.tartaricacid.touhoulittlemaid.network.message;

import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityPowerPoint;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;

public class BeaconAbsorbMessage {
    private final float x;
    private final float y;
    private final float z;

    public BeaconAbsorbMessage(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public static void encode(BeaconAbsorbMessage message, FriendlyByteBuf buf) {
        buf.writeFloat(message.x);
        buf.writeFloat(message.y);
        buf.writeFloat(message.z);
    }

    public static BeaconAbsorbMessage decode(FriendlyByteBuf buf) {
        return new BeaconAbsorbMessage(buf.readFloat(), buf.readFloat(), buf.readFloat());
    }

    public static void handle(BeaconAbsorbMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isClient()) {
            context.enqueueWork(() -> BeaconAbsorbMessage.spawnParticle(message));
        }
        context.setPacketHandled(true);
    }

    @OnlyIn(value=Dist.CLIENT)
    private static void spawnParticle(BeaconAbsorbMessage message) {
        Minecraft mc = Minecraft.m_91087_();
        if (mc.f_91073_ != null) {
            EntityPowerPoint.spawnExplosionParticle((Level)mc.f_91073_, message.x, message.y, message.z, mc.f_91073_.f_46441_);
        }
    }
}

