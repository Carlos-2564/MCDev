/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.StateSwitchingButton
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button;

import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.StateSwitchingButton;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;

public class ModelDetailsButton
extends StateSwitchingButton {
    private static final ResourceLocation BUTTON_TEXTURE = new ResourceLocation("touhou_little_maid", "textures/gui/skin_detail.png");
    private final Consumer<Boolean> onClick;
    private final MutableComponent name;

    public ModelDetailsButton(int xIn, int yIn, String langKey, Consumer<Boolean> onClick) {
        super(xIn, yIn, 128, 12, false);
        this.name = Component.m_237115_((String)langKey);
        this.onClick = onClick;
        this.m_94624_(0, 0, 128, 12, BUTTON_TEXTURE);
    }

    public void m_87963_(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        super.m_87963_(graphics, mouseX, mouseY, partialTicks);
        graphics.m_280614_(Minecraft.m_91087_().f_91062_, (Component)this.name, this.m_252754_() + 14, this.m_252907_() + 2, -1, false);
    }

    public void m_5716_(double mouseX, double mouseY) {
        this.f_94609_ = !this.f_94609_;
        this.onClick.accept(this.f_94609_);
    }
}

