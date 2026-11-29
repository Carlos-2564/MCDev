/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.audio.SoundBuffer
 *  javax.annotation.Nullable
 *  net.minecraft.client.resources.sounds.AbstractTickableSoundInstance
 *  net.minecraft.client.resources.sounds.SoundInstance
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 */
package com.github.tartaricacid.touhoulittlemaid.client.sound.data;

import com.github.tartaricacid.touhoulittlemaid.client.sound.CustomSoundLoader;
import com.github.tartaricacid.touhoulittlemaid.client.sound.data.SoundCache;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.mojang.blaze3d.audio.SoundBuffer;
import javax.annotation.Nullable;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;

public class MaidSoundInstance
extends AbstractTickableSoundInstance {
    private final String id;
    private final EntityMaid maid;
    private final boolean testSound;

    public MaidSoundInstance(SoundEvent soundEvent, String id, EntityMaid maid) {
        this(soundEvent, id, maid, false);
    }

    public MaidSoundInstance(SoundEvent soundEvent, String id, EntityMaid maid, boolean testSound) {
        super(soundEvent, SoundSource.NEUTRAL, SoundInstance.m_235150_());
        this.id = id;
        this.maid = maid;
        this.testSound = testSound;
        this.f_119575_ = this.maid.m_20185_();
        this.f_119576_ = this.maid.m_20186_();
        this.f_119577_ = this.maid.m_20189_();
    }

    public boolean m_7767_() {
        return !this.maid.m_20067_();
    }

    public void m_7788_() {
        if (this.maid.m_213877_()) {
            this.m_119609_();
        } else {
            this.f_119575_ = this.maid.m_20185_();
            this.f_119576_ = this.maid.m_20186_();
            this.f_119577_ = this.maid.m_20189_();
        }
    }

    public String getId() {
        return this.id;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public boolean isTestSound() {
        return this.testSound;
    }

    @Nullable
    public SoundBuffer getSoundBuffer() {
        SoundCache soundCache = CustomSoundLoader.getSoundCache(this.id);
        if (soundCache != null) {
            return soundCache.getBuffer(this.f_119572_);
        }
        return null;
    }
}

