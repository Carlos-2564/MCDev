/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.multiplayer.ClientPacketListener
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.network.PacketListener
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.network.protocol.Packet
 *  net.minecraft.network.protocol.PacketUtils
 *  net.minecraft.network.protocol.game.ClientboundSetPassengersPacket
 *  net.minecraft.util.thread.BlockableEventLoop
 *  net.minecraft.world.entity.Entity
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.github.tartaricacid.touhoulittlemaid.mixin.client;

import com.github.tartaricacid.touhoulittlemaid.client.input.DismountBroomKey;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityBroom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.PacketListener;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketUtils;
import net.minecraft.network.protocol.game.ClientboundSetPassengersPacket;
import net.minecraft.util.thread.BlockableEventLoop;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ClientPacketListener.class})
public class ClientPacketListenerMixin {
    @Shadow
    @Final
    private Minecraft f_104888_;
    @Shadow
    private ClientLevel f_104889_;

    @Inject(method={"handleSetEntityPassengersPacket"}, at={@At(value="HEAD")}, cancellable=true)
    private void tlmHandleSetEntityPassengersPacket(ClientboundSetPassengersPacket packet, CallbackInfo ci) {
        ClientPacketListener listener = (ClientPacketListener)this;
        PacketUtils.m_131363_((Packet)packet, (PacketListener)listener, (BlockableEventLoop)this.f_104888_);
        Entity vehicleEntity = this.f_104889_.m_6815_(packet.m_133286_());
        LocalPlayer player = this.f_104888_.f_91074_;
        if (!(vehicleEntity instanceof EntityBroom) || player == null) {
            return;
        }
        boolean playerWasPassenger = vehicleEntity.m_20367_((Entity)player);
        vehicleEntity.m_20153_();
        for (int passengerId : packet.m_133283_()) {
            Entity passengerEntity = this.f_104889_.m_6815_(passengerId);
            if (passengerEntity == null) continue;
            passengerEntity.m_7998_(vehicleEntity, true);
            if (passengerEntity != player || playerWasPassenger) continue;
            MutableComponent mountMessage = Component.m_237110_((String)"mount.onboard", (Object[])new Object[]{DismountBroomKey.DISMOUNT_KEY.m_90863_()});
            this.f_104888_.f_91065_.m_93063_((Component)mountMessage, false);
            this.f_104888_.m_240477_().m_168785_((Component)mountMessage);
        }
        ci.cancel();
    }
}

