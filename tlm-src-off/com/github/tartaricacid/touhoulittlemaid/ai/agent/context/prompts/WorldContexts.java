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
            long time = maid.level.getDayTime();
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
            Level level = maid.level;
            if (level.isThundering()) {
                return "Thundering";
            }
            if (level.isRaining()) {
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
            ResourceKey dimension = maid.level.dimension();
            if (dimension == Level.OVERWORLD) {
                return "Overworld";
            }
            if (dimension == Level.NETHER) {
                return "Nether";
            }
            if (dimension == Level.END) {
                return "End";
            }
            return dimension.location().toString();
        }
    }

    private static final class BiomeContext
    extends AbstractMaidContext {
        private BiomeContext() {
            super("biome", "Biome");
        }

        @Override
        public String getValue(EntityMaid maid) {
            Biome biome = (Biome)maid.level.getBiome(maid.blockPosition()).value();
            ResourceLocation key = maid.level.registryAccess().registryOrThrow(Registries.BIOME).getKey((Object)biome);
            return key == null ? "Unknown Biome" : key.toString();
        }
    }
}

