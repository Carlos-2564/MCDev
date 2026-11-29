/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.level.Level
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.script;

import com.github.tartaricacid.touhoulittlemaid.api.animation.IWorldData;
import net.minecraft.world.level.Level;

public final class WorldWrapper
implements IWorldData {
    private Level world;

    public void setData(Level world) {
        this.world = world;
    }

    public void clearData() {
        this.world = null;
    }

    @Override
    public long getWorldTime() {
        return this.world.getDayTime();
    }

    @Override
    public boolean isDay() {
        return this.world.getDayTime() < 13000L;
    }

    @Override
    public boolean isNight() {
        return this.world.getDayTime() >= 13000L;
    }

    @Override
    public boolean isRaining() {
        return this.world.isRaining();
    }

    @Override
    public boolean isThundering() {
        return this.world.isThundering();
    }
}

