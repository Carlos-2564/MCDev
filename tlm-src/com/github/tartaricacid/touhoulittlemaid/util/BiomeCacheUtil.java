/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.Cache
 *  com.google.common.cache.CacheBuilder
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.biome.Biome
 */
package com.github.tartaricacid.touhoulittlemaid.util;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.biome.Biome;

public final class BiomeCacheUtil {
    private static final Cache<Entity, Biome> BIOME_CACHE = CacheBuilder.newBuilder().expireAfterWrite(1L, TimeUnit.SECONDS).build();

    public static Biome getCacheBiome(Entity entity) {
        try {
            return (Biome)BIOME_CACHE.get((Object)entity, () -> (Biome)entity.f_19853_.m_204166_(entity.m_20183_()).m_203334_());
        }
        catch (ExecutionException ignore) {
            return (Biome)entity.f_19853_.m_204166_(entity.m_20183_()).m_203334_();
        }
    }
}

