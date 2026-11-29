/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.audio.SoundBuffer
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.RandomSource
 */
package com.github.tartaricacid.touhoulittlemaid.client.sound.data;

import com.github.tartaricacid.touhoulittlemaid.client.sound.data.SoundData;
import com.github.tartaricacid.touhoulittlemaid.client.sound.pojo.SoundPackInfo;
import com.mojang.blaze3d.audio.SoundBuffer;
import java.util.List;
import java.util.Map;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;

public record SoundCache(SoundPackInfo info, Map<ResourceLocation, List<SoundData>> buffers) {
    private static final RandomSource RANDOM = SoundInstance.createUnseededRandom();

    public SoundBuffer getBuffer(ResourceLocation soundEvent) {
        List<SoundData> soundBuffers = this.buffers.get(soundEvent);
        if (soundBuffers != null && !soundBuffers.isEmpty()) {
            SoundData soundData = soundBuffers.get(RANDOM.nextInt(soundBuffers.size()));
            return new SoundBuffer(soundData.byteBuffer(), soundData.audioFormat());
        }
        return null;
    }
}

