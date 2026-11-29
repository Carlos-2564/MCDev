/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.audio.SoundBuffer
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.client.event.sound.PlaySoundSourceEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.github.tartaricacid.touhoulittlemaid.client.event;

import com.github.tartaricacid.touhoulittlemaid.client.sound.data.MaidSoundInstance;
import com.mojang.blaze3d.audio.SoundBuffer;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.sound.PlaySoundSourceEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value={Dist.CLIENT})
public class PlayMaidSoundEvent {
    @SubscribeEvent
    public static void onPlaySoundSource(PlaySoundSourceEvent event) {
        MaidSoundInstance instance;
        SoundBuffer soundBuffer;
        SoundInstance soundInstance = event.getSound();
        if (soundInstance instanceof MaidSoundInstance && (soundBuffer = (instance = (MaidSoundInstance)soundInstance).getSoundBuffer()) != null) {
            event.getChannel().attachStaticBuffer(soundBuffer);
            event.getChannel().play();
        }
    }
}

