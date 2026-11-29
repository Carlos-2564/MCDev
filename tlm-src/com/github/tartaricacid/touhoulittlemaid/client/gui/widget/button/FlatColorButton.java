/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.util.Mth
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button;

import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

public class FlatColorButton
extends Button {
    private List<Component> tooltips;
    protected boolean isSelect = false;

    public FlatColorButton(int pX, int pY, int pWidth, int pHeight, Component pMessage, Button.OnPress pOnPress) {
        super(pX, pY, pWidth, pHeight, pMessage, pOnPress, f_252438_);
    }

    public FlatColorButton setTooltips(String key) {
        this.tooltips = Collections.singletonList(Component.m_237115_((String)key));
        return this;
    }

    public FlatColorButton setTooltips(List<Component> tooltips) {
        this.tooltips = tooltips;
        return this;
    }

    public void renderToolTip(GuiGraphics graphics, Screen screen, int pMouseX, int pMouseY) {
        if (this.f_93622_ && this.tooltips != null) {
            graphics.m_280666_(screen.getMinecraft().f_91062_, this.tooltips, pMouseX, pMouseY);
        }
    }

    public void m_87963_(GuiGraphics graphics, int mouseX, int mouseY, float pPartialTick) {
        Minecraft minecraft = Minecraft.m_91087_();
        if (this.isSelect) {
            graphics.m_280024_(this.m_252754_(), this.m_252907_(), this.m_252754_() + this.f_93618_, this.m_252907_() + this.f_93619_, -14774017, -14774017);
        } else {
            graphics.m_280024_(this.m_252754_(), this.m_252907_(), this.m_252754_() + this.f_93618_, this.m_252907_() + this.f_93619_, -12369342, -12369342);
        }
        if (this.m_198029_()) {
            graphics.m_280024_(this.m_252754_(), this.m_252907_() + 1, this.m_252754_() + 1, this.m_252907_() + this.f_93619_ - 1, -790560, -790560);
            graphics.m_280024_(this.m_252754_(), this.m_252907_(), this.m_252754_() + this.f_93618_, this.m_252907_() + 1, -790560, -790560);
            graphics.m_280024_(this.m_252754_() + this.f_93618_ - 1, this.m_252907_() + 1, this.m_252754_() + this.f_93618_, this.m_252907_() + this.f_93619_ - 1, -790560, -790560);
            graphics.m_280024_(this.m_252754_(), this.m_252907_() + this.f_93619_ - 1, this.m_252754_() + this.f_93618_, this.m_252907_() + this.f_93619_, -790560, -790560);
        }
        int i = this.getFGColor();
        this.m_280139_(graphics, minecraft.f_91062_, i | Mth.m_14167_((float)(this.f_93625_ * 255.0f)) << 24);
    }

    public void m_280139_(GuiGraphics graphics, Font font, int pColor) {
        graphics.m_280653_(font, this.m_6035_(), this.m_252754_() + this.f_93618_ / 2, this.m_252907_() + (this.f_93619_ - 8) / 2, 15986656);
    }

    public void setSelect(boolean select) {
        this.isSelect = select;
    }
}

