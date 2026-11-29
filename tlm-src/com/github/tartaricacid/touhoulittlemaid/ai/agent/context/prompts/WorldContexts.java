/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.biome.Biome
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.context.prompts;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.AbstractMaidContext;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.GameContextRegister;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;

public final class WorldContexts {
    public static final String CATEGORY = "world";
    private static final String SUMMARY = "Time, weather, dimension, and biome around";

    private WorldContexts() {
    }

    public static void registerAll(GameContextRegister register) {
        register.registerCategory(CATEGORY, SUMMARY, true);
        register.registerContext(CATEGORY, new GameTimeContext());
        register.registerContext(CATEGORY, new WeatherContext());
        register.registerContext(CATEGORY, new DimensionContext());
        register.registerContext(CATEGORY, new BiomeContext());
    }

    private static final class GameTimeContext
    extends AbstractMaidContext {
        private GameTimeContext() {
            super("game_time", "Time");
        }

        @Override
        public String getValue(EntityMaid maid) {
            long time = maid.f_19853_.m_46468_();
            long hours = (time / 1000L + 6L) % 24L;
            long minutes = time % 1000L / 16L;
            return "%02d:%02d".formatted(hours, minutes);
        }
    }

    private static final class WeatherContext
    extends AbstractMaidContext {
        private WeatherContext() {
            super("weather", "Weather");
        }

        @Override
        public String getValue(EntityMaid maid) {
            Level level = maid.f_19853_;
            if (level.m_46470_()) {
                return "Thundering";
            }
            if (level.m_46471_()) {
                return "Raining";
            }
            return "Sunny";
        }
    }

    private static final class DimensionContext
    extends AbstractMaidContext {
        private DimensionContext() {
            super("dimension", "Dimension");
        }

        @Override
        public String getValue(EntityMaid maid) {
            ResourceKey dimension = maid.f_19853_.m_46472_();
            if (dimension == Level.f_46428_) {
                return "Overworld";
            }
            if (dimension == Level.f_46429_) {
                return "Nether";
            }
            if (dimension == Level.f_46430_) {
                return "End";
            }
            return dimension.m_135782_().toString();
        }
    }

    private static final class BiomeContext
    extends AbstractMaidContext {
        private BiomeContext() {
            super("biome", "Biome");
        }

        @Override
        public String getValue(EntityMaid maid) {
            Biome biome = (Biome)maid.f_19853_.m_204166_(maid.m_20183_()).m_203334_();
            ResourceLocation key = maid.f_19853_.m_9598_().m_175515_(Registries.f_256952_).m_7981_((Object)biome);
            return key == null ? "Unknown Biome" : key.toString();
        }
    }
}

