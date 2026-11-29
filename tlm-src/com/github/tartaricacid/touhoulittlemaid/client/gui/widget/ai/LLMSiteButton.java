/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.screens.ConfirmScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.ai;

import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsLLMSiteScreen;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ai.SaveLLMSiteMessage;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.ConfirmScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;

public class LLMSiteButton
extends Button {
    private static final ResourceLocation MISC = new ResourceLocation("touhou_little_maid", "textures/gui/ai_chat/misc.png");
    private final LLMSite site;
    private final AIChatSettingsLLMSiteScreen parent;

    public LLMSiteButton(LLMSite site, AIChatSettingsLLMSiteScreen parent, int x, int y, int width) {
        super(x, y, width, 24, (Component)Component.m_237119_(), b -> {}, f_252438_);
        this.site = site;
        this.parent = parent;
        String nameKey = this.site.getNameKey();
        if (I18n.m_118936_((String)nameKey)) {
            this.m_93666_((Component)Component.m_237113_((String)I18n.m_118938_((String)nameKey, (Object[])new Object[0])));
        } else {
            this.m_93666_((Component)Component.m_237113_((String)this.site.id()));
        }
    }

    public void m_87963_(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        graphics.m_280024_(this.m_252754_(), this.m_252907_(), this.m_252754_() + this.f_93618_, this.m_252907_() + this.f_93619_, -1089926903, -1089926903);
        if (this.m_198029_()) {
            graphics.m_280024_(this.m_252754_(), this.m_252907_(), this.m_252754_() + this.f_93618_, this.m_252907_() + this.f_93619_, 804515808, 804515808);
        }
        this.m_280139_(graphics, Minecraft.m_91087_().f_91062_, 15986656);
        RenderSystem.enableBlend();
        graphics.m_280163_(this.site.icon(), this.m_252754_() + 6, this.m_252907_() + 4, 0.0f, 0.0f, 16, 16, 16, 16);
        graphics.m_280218_(MISC, this.m_252754_() + this.f_93618_ - 68, this.m_252907_() + 4, this.site.enabled() ? 16 : 0, 0, 16, 16);
        graphics.m_280218_(MISC, this.m_252754_() + this.f_93618_ - 46, this.m_252907_() + 4, 16, 16, 16, 16);
        graphics.m_280218_(MISC, this.m_252754_() + this.f_93618_ - 24, this.m_252907_() + 4, 0, 16, 16, 16);
        RenderSystem.disableBlend();
    }

    public void m_5716_(double mouseX, double mouseY) {
        int right = this.m_252754_() + this.f_93618_;
        if ((double)(right - 72) <= mouseX && mouseX <= (double)(right - 48)) {
            NetworkHandler.CHANNEL.sendToServer((Object)SaveLLMSiteMessage.toggle(this.site.id(), !this.site.enabled()));
            return;
        }
        if ((double)(right - 50) <= mouseX && mouseX <= (double)(right - 26)) {
            this.parent.openLLMSiteEditor(this.site.id());
            return;
        }
        if ((double)(right - 28) <= mouseX && mouseX <= (double)(right - 4)) {
            Minecraft mc = Minecraft.m_91087_();
            MutableComponent title = Component.m_237110_((String)"ai.touhou_little_maid.chat.settings.hub.delete_confirm", (Object[])new Object[]{this.m_6035_()});
            mc.m_91152_((Screen)new ConfirmScreen(yes -> {
                if (yes) {
                    NetworkHandler.CHANNEL.sendToServer((Object)SaveLLMSiteMessage.delete(this.site.id()));
                }
                mc.m_91152_((Screen)this.parent);
            }, (Component)title, (Component)Component.m_237119_()));
        }
    }

    public void m_280139_(GuiGraphics graphics, Font font, int color) {
        graphics.m_280614_(font, this.m_6035_(), this.m_252754_() + 28, this.m_252907_() + (this.f_93619_ - 8) / 2, this.site.enabled() ? -6710887 : -12303292, false);
    }
}

