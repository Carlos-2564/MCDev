/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button;

import com.github.tartaricacid.touhoulittlemaid.api.client.gui.ITooltipButton;
import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class MaidTabButton
extends Button
implements ITooltipButton {
    private static final ResourceLocation SIDE = new ResourceLocation("touhou_little_maid", "textures/gui/maid_gui_side.png");
    private final int left;
    private final List<Component> tooltips;

    public MaidTabButton(int x, int y, int left, String key, Button.OnPress onPressIn) {
        super(Button.m_253074_((Component)Component.m_237119_(), (Button.OnPress)onPressIn).m_252794_(x, y).m_253046_(24, 26));
        this.left = left;
        this.tooltips = Lists.newArrayList((Object[])new Component[]{Component.m_237115_((String)("gui.touhou_little_maid.button." + key)), Component.m_237115_((String)("gui.touhou_little_maid.button." + key + ".desc"))});
    }

    public void m_87963_(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        RenderSystem.enableDepthTest();
        if (!this.f_93623_) {
            graphics.m_280163_(SIDE, this.m_252754_(), this.m_252907_(), (float)this.left, 21.0f, this.f_93618_, this.f_93619_, 256, 256);
        }
        graphics.m_280163_(SIDE, this.m_252754_() + 4, this.m_252907_() + 6, (float)this.left, 47.0f, 16, 16, 256, 256);
    }

    @Override
    public boolean isTooltipHovered() {
        return this.f_93623_ && this.m_274382_();
    }

    @Override
    public void renderTooltip(GuiGraphics graphics, Minecraft mc, int mouseX, int mouseY) {
        Font font = Minecraft.m_91087_().f_91062_;
        graphics.m_280666_(font, this.tooltips, mouseX, mouseY);
    }
}

