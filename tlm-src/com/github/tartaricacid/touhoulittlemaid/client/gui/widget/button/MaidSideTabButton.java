/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button;

import com.github.tartaricacid.touhoulittlemaid.api.client.gui.ITooltipButton;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class MaidSideTabButton
extends Button
implements ITooltipButton {
    private static final ResourceLocation SIDE = new ResourceLocation("touhou_little_maid", "textures/gui/maid_gui_side.png");
    private static final int V_OFFSET = 107;
    private final List<Component> tooltips;
    private final int top;

    public MaidSideTabButton(int x, int y, int top, Button.OnPress onPressIn, List<Component> tooltips) {
        super(Button.m_253074_((Component)Component.m_237119_(), (Button.OnPress)onPressIn).m_252794_(x, y).m_253046_(26, 24));
        this.top = 107 + top;
        this.tooltips = tooltips;
    }

    public void m_87963_(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        RenderSystem.enableDepthTest();
        if (!this.f_93623_) {
            graphics.m_280163_(SIDE, this.m_252754_() + 2, this.m_252907_(), 209.0f, (float)this.top, this.f_93618_, this.f_93619_, 256, 256);
        }
        graphics.m_280163_(SIDE, this.m_252754_() + 6, this.m_252907_() + 4, 193.0f, (float)(this.top + 4), 16, 16, 256, 256);
    }

    @Override
    public boolean isTooltipHovered() {
        return this.m_274382_();
    }

    @Override
    public void renderTooltip(GuiGraphics graphics, Minecraft mc, int mouseX, int mouseY) {
        graphics.m_280666_(mc.f_91062_, this.tooltips, mouseX, mouseY);
    }
}

