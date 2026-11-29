/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.network.chat.Component
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.ai;

import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsHubScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class SideButton
extends Button {
    protected final AIChatSettingsHubScreen.Type type;
    protected boolean isSelect = false;

    public SideButton(AIChatSettingsHubScreen.Type type, int pX, int pY, Component pMessage, Button.OnPress pOnPress) {
        super(pX, pY, 100, 20, pMessage, pOnPress, f_252438_);
        this.type = type;
    }

    public void m_87963_(GuiGraphics graphics, int mouseX, int mouseY, float pPartialTick) {
        graphics.m_280024_(this.m_252754_(), this.m_252907_(), this.m_252754_() + this.f_93618_, this.m_252907_() + this.f_93619_, -1089926903, -1089926903);
        if (this.isSelect) {
            graphics.m_280024_(this.m_252754_(), this.m_252907_(), this.m_252754_() + 2, this.m_252907_() + this.f_93619_, -11141291, -11141291);
        }
        if (this.m_198029_() || this.isSelect) {
            graphics.m_280024_(this.m_252754_(), this.m_252907_(), this.m_252754_() + this.f_93618_, this.m_252907_() + this.f_93619_, 804515808, 804515808);
        }
        this.m_280139_(graphics, Minecraft.m_91087_().f_91062_, 15986656);
    }

    public void m_280139_(GuiGraphics graphics, Font font, int pColor) {
        graphics.m_280653_(font, this.m_6035_(), this.m_252754_() + this.f_93618_ / 2, this.m_252907_() + (this.f_93619_ - 8) / 2, 15986656);
    }

    public void setSelect(boolean select) {
        this.isSelect = select;
    }

    public void updateSelect(AIChatSettingsHubScreen.Type currentType) {
        this.setSelect(this.type == currentType);
        this.f_93623_ = this.type != currentType;
    }

    public AIChatSettingsHubScreen.Type getType() {
        return this.type;
    }
}

