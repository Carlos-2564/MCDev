/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.compat.curios.client;

import com.github.tartaricacid.touhoulittlemaid.api.client.gui.ITooltipButton;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class CuriosButton
extends Button
implements ITooltipButton {
    private static final ResourceLocation TEXTURE = new ResourceLocation("touhou_little_maid", "textures/gui/bauble_button.png");
    private final int vStart;
    private final Component tooltip;

    public CuriosButton(int x, int y, boolean isOpen, Button.OnPress onPress) {
        super(x + 85, y + 129, 54, 31, (Component)Component.m_237119_(), onPress, f_252438_);
        this.vStart = isOpen ? this.m_93694_() : 0;
        this.tooltip = isOpen ? Component.m_237115_((String)"gui.touhou_little_maid.curios_button.close.desc") : Component.m_237115_((String)"gui.touhou_little_maid.curios_button.open.desc");
    }

    public void m_87963_(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTicks) {
        this.m_280322_(guiGraphics, TEXTURE, this.m_252754_(), this.m_252907_(), 108, this.vStart, 0, this.m_5711_(), this.m_93694_(), 256, 256);
    }

    @Override
    public boolean isTooltipHovered() {
        return this.m_274382_();
    }

    @Override
    public void renderTooltip(GuiGraphics graphics, Minecraft mc, int mouseX, int mouseY) {
        graphics.m_280557_(mc.f_91062_, this.tooltip, mouseX, mouseY);
    }
}

