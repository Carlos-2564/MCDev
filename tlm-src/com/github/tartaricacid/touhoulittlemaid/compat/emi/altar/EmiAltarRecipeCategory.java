/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.emi.emi.api.recipe.EmiRecipeCategory
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.compat.emi.altar;

import dev.emi.emi.api.recipe.EmiRecipeCategory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class EmiAltarRecipeCategory
extends EmiRecipeCategory {
    public static final ResourceLocation ID = new ResourceLocation("touhou_little_maid", "altar");
    private static final ResourceLocation ALTAR_ICON = new ResourceLocation("touhou_little_maid", "textures/gui/altar_icon.png");

    public EmiAltarRecipeCategory() {
        super(ID, (draw, x, y, delta) -> {});
    }

    public void render(GuiGraphics draw, int x, int y, float delta) {
        draw.m_280163_(ALTAR_ICON, x, y, 0.0f, 0.0f, 16, 16, 16, 16);
    }

    public void renderSimplified(GuiGraphics draw, int x, int y, float delta) {
        draw.m_280163_(ALTAR_ICON, x, y, 0.0f, 0.0f, 16, 16, 16, 16);
    }
}

