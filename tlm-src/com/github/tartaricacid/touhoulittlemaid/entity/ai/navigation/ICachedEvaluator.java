/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.navigation;

import net.minecraft.core.BlockPos;

public interface ICachedEvaluator {
    public void init(int var1, int var2, int var3, int var4, int var5, int var6);

    public void markVis(BlockPos var1);
}

