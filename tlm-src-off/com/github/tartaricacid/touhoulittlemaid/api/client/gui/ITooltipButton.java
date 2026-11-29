/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 */
package com.github.tartaricacid.touhoulittlemaid.api.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public interface ITooltipButton {
    public boolean isTooltipHovered();

    public void renderTooltip(GuiGraphics var1, Minecraft var2, int var3, int var4);
}

