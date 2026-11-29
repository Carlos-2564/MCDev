/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.api.animation;

import com.github.tartaricacid.touhoulittlemaid.api.animation.IWorldData;

public interface IEntityData {
    public IWorldData getWorld();

    @Deprecated
    public int getDim();

    public long getSeed();
}

