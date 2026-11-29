/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.biome.Biome
 *  net.minecraft.world.level.biome.Biome$Precipitation
 */
package com.github.tartaricacid.touhoulittlemaid.util;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;

public final class SoundUtil {
    private static final long MORNING_START = 0L;
    private static final long MORNING_END = 3000L;
    private static final long EVENING_START = 12000L;
    private static final long EVENING_END = 15000L;

    public static SoundEvent environmentSound(EntityMaid maid, SoundEvent fallback, float probability) {
        Level world = maid.m_9236_();
        RandomSource rand = maid.m_217043_();
        BlockPos pos = maid.m_20183_();
        long dayTime = world.m_46468_();
        Biome biome = (Biome)world.m_204166_(pos).m_203334_();
        if (rand.m_188501_() < probability && 0L < dayTime && dayTime < 3000L) {
            return (SoundEvent)InitSounds.MAID_MORNING.get();
        }
        if (rand.m_188501_() < probability && 12000L < dayTime && dayTime < 15000L) {
            return (SoundEvent)InitSounds.MAID_NIGHT.get();
        }
        if (rand.m_188501_() < probability && world.m_46471_() && SoundUtil.isRainBiome(biome, pos)) {
            return (SoundEvent)InitSounds.MAID_RAIN.get();
        }
        if (rand.m_188501_() < probability && world.m_46471_() && SoundUtil.isSnowyBiome(biome, pos)) {
            return (SoundEvent)InitSounds.MAID_SNOW.get();
        }
        if (rand.m_188501_() < probability && biome.m_198904_(pos)) {
            return (SoundEvent)InitSounds.MAID_COLD.get();
        }
        if (rand.m_188501_() < probability && SoundUtil.shouldSnowGolemBurn(biome, pos)) {
            return (SoundEvent)InitSounds.MAID_HOT.get();
        }
        return fallback;
    }

    public static SoundEvent attackSound(EntityMaid maid, SoundEvent fallback, float probability) {
        RandomSource rand = maid.m_217043_();
        if (rand.m_188501_() < probability) {
            return (SoundEvent)InitSounds.MAID_FIND_TARGET.get();
        }
        return fallback;
    }

    public static boolean isRainBiome(Biome biome, BlockPos pos) {
        return biome.m_264600_(pos) == Biome.Precipitation.RAIN && !SoundUtil.shouldSnowGolemBurn(biome, pos);
    }

    public static boolean isSnowyBiome(Biome biome, BlockPos pos) {
        return biome.m_264600_(pos) == Biome.Precipitation.SNOW;
    }

    private static boolean shouldSnowGolemBurn(Biome biome, BlockPos pos) {
        return biome.m_47505_(pos) > 1.0f;
    }
}

