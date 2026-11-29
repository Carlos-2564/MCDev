/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.world.entity.Entity
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.network.NetworkEvent$Context
 *  net.minecraftforge.registries.ForgeRegistries
 */
package com.github.tartaricacid.touhoulittlemaid.network.message;

import com.github.tartaricacid.touhoulittlemaid.client.sound.data.MaidSoundInstance;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.registries.ForgeRegistries;

public class PlayMaidSoundMessage {
    private final ResourceLocation soundEvent;
    private final String id;
    private final int entityId;

    public PlayMaidSoundMessage(ResourceLocation soundEvent, String id, int entityId) {
        this.soundEvent = soundEvent;
        this.id = id;
        this.entityId = entityId;
    }

    public static void encode(PlayMaidSoundMessage message, FriendlyByteBuf buf) {
        buf.writeResourceLocation(message.soundEvent);
        buf.writeUtf(message.id);
        buf.writeVarInt(message.entityId);
    }

    public static PlayMaidSoundMessage decode(FriendlyByteBuf buf) {
        return new PlayMaidSoundMessage(buf.readResourceLocation(), buf.readUtf(), buf.readVarInt());
    }

    public static void handle(PlayMaidSoundMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isClient()) {
            context.enqueueWork(() -> PlayMaidSoundMessage.playSound(message));
        }
        context.setPacketHandled(true);
    }

    @OnlyIn(value=Dist.CLIENT)
    private static void playSound(PlayMaidSoundMessage message) {
        Entity entity;
        Minecraft mc = Minecraft.getInstance();
        if (mc.level != null && (entity = mc.level.getEntity(message.entityId)) instanceof EntityMaid) {
            EntityMaid maid = (EntityMaid)entity;
            SoundEvent event = (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(message.soundEvent);
            if (event != null) {
                mc.getSoundManager().play((SoundInstance)new MaidSoundInstance(event, message.id, maid));
            }
        }
    }
}

