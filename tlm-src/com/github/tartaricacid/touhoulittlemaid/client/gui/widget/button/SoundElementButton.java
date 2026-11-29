/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.Mth
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button;

import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.FlatColorButton;
import com.github.tartaricacid.touhoulittlemaid.client.sound.data.SoundData;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class SoundElementButton
extends FlatColorButton {
    private final ResourceLocation soundEvent;
    private final int soundCount;
    private final boolean otherColor;

    public SoundElementButton(int pX, int pY, int pWidth, int pHeight, ResourceLocation soundEvent, List<SoundData> sounds, boolean otherColor, Button.OnPress pOnPress) {
        super(pX, pY, pWidth, pHeight, (Component)Component.m_237115_((String)soundEvent.m_214296_("button")), pOnPress);
        this.soundEvent = soundEvent;
        this.soundCount = sounds.size();
        this.otherColor = otherColor;
    }

    @Override
    public void m_87963_(GuiGraphics graphics, int mouseX, int mouseY, float pPartialTick) {
        Minecraft minecraft = Minecraft.m_91087_();
        if (this.otherColor) {
            graphics.m_280024_(this.m_252754_(), this.m_252907_(), this.m_252754_() + this.f_93618_, this.m_252907_() + this.f_93619_, 1604230814, 1604230814);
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

    @Override
    public void m_280139_(GuiGraphics graphics, Font font, int pColor) {
        graphics.m_280488_(font, "\u25b7", this.m_252754_() + 5, this.m_252907_() + (this.f_93619_ - 8) / 2, 0xE0E0E0);
        graphics.m_280430_(font, this.m_6035_(), this.m_252754_() + 15, this.m_252907_() + (this.f_93619_ - 8) / 2, 0xFAFAFA);
        String countText = this.soundCount + "\u266b";
        int countTextWidth = font.m_92895_(countText);
        graphics.m_280488_(font, countText, this.m_252754_() + this.m_5711_() - countTextWidth - 5, this.m_252907_() + (this.f_93619_ - 8) / 2, 0xCCCCCC);
    }

    public ResourceLocation getSoundEvent() {
        return this.soundEvent;
    }
}

