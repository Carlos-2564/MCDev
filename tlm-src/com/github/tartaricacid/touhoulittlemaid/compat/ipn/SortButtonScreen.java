/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.fml.ModList
 */
package com.github.tartaricacid.touhoulittlemaid.compat.ipn;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.ModList;

public class SortButtonScreen {
    private static final ResourceLocation SIDE = new ResourceLocation("touhou_little_maid", "textures/gui/maid_gui_side.png");
    private static final String IPN_ID = "inventoryprofilesnext";

    public static void renderBackground(GuiGraphics graphics, int x, int y) {
        if (ModList.get().isLoaded(IPN_ID)) {
            graphics.m_280218_(SIDE, x, y, 0, 73, 17, 48);
        }
    }
}

