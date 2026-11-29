/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 */
package com.github.tartaricacid.touhoulittlemaid.inventory.tooltip;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public record YsmMaidInfo(boolean isYsmModel, String modelId, String textureId, MutableComponent name) {
    public static YsmMaidInfo EMPTY = new YsmMaidInfo(false, "", "", Component.m_237119_());
}

