/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.VisibleForDebug
 */
package com.github.tartaricacid.touhoulittlemaid.debug.target;

import net.minecraft.core.BlockPos;
import net.minecraft.util.VisibleForDebug;

@VisibleForDebug
public record DebugTarget(BlockPos pos, int color, String text, int lifeTime) {
}

