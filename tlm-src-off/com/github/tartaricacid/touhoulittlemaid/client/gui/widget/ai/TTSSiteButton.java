/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.ai;

import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsTTSSiteScreen;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ai.SaveTTSSiteMessage;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class TTSSiteButton
extends Button {
    private static final ResourceLocation MISC = new ResourceLocation("touhou_little_maid", "textures/gui/ai_chat/misc.png");
    private final TTSSite site;
    private final AIChatSettingsTTSSiteScreen parent;

    public TTSSiteButton(TTSSite site, AIChatSettingsTTSSiteScreen parent, int x, int y, int width) {
        super(x, y, width, 24, (Component)Component.empty(), b -> {}, DEFAULT_NARRATION);
        this.site = site;
        this.parent = parent;
        String nameKey = this.site.getNameKey();
        if (I18n.exists((String)nameKey)) {
            this.setMessage((Component)Component.literal((String)I18n.get((String)nameKey, (Object[])new Object[0])));
        } else {
            this.setMessage((Component)Component.literal((String)this.site.id()));
        }
    }

    public void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.fillGradient(this.getX(), this.getY(), this.getX() + this.width, this.getY() + this.height, -1089926903, -1089926903);
        if (this.isHoveredOrFocused()) {
            graphics.fillGradient(this.getX(), this.getY(), this.getX() + this.width, this.getY() + this.height, 804515808, 804515808);
        }
        this.renderString(graphics, Minecraft.getInstance().font, 15986656);
        RenderSystem.enableBlend();
        graphics.blit(this.site.icon(), this.getX() + 6, this.getY() + 4, 0.0f, 0.0f, 16, 16, 16, 16);
        graphics.blit(MISC, this.getX() + this.width - 46, this.getY() + 4, this.site.enabled() ? 16 : 0, 0, 16, 16);
        graphics.blit(MISC, this.getX() + this.width - 24, this.getY() + 4, 16, 16, 16, 16);
        RenderSystem.disableBlend();
    }

    public void onClick(double mouseX, double mouseY) {
        int right = this.getX() + this.width;
        if ((double)(right - 50) <= mouseX && mouseX <= (double)(right - 26)) {
            NetworkHandler.CHANNEL.sendToServer((Object)SaveTTSSiteMessage.toggle(this.site.id(), !this.site.enabled()));
            return;
        }
        if ((double)(right - 28) <= mouseX && mouseX <= (double)(right - 4)) {
            this.parent.openTTSSiteEditor(this.site.id());
        }
    }

    public void renderString(GuiGraphics graphics, Font font, int color) {
        graphics.drawString(font, this.getMessage(), this.getX() + 28, this.getY() + (this.height - 8) / 2, this.site.enabled() ? -6710887 : -12303292, false);
    }
}

