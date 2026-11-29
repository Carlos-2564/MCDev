/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.Util
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.MultiLineLabel
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.ConfirmLinkScreen
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.CommonComponents
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.MutableComponent
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.mod;

import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.MultiLineLabel;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.ConfirmLinkScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import org.apache.commons.lang3.StringUtils;

public class OptifineScreen
extends Screen {
    public final Screen lastScreen;
    private final MutableComponent text = Component.m_237115_((String)"gui.touhou_little_maid.optifine_warning.text");
    private final String embeddiumUrl = "https://www.curseforge.com/minecraft/mc-mods/embeddium";
    private final String oculusUrl = "https://www.curseforge.com/minecraft/mc-mods/oculus";
    private Button exitButton;
    private int ticksUntilEnable = 200;
    private MultiLineLabel message = MultiLineLabel.f_94331_;

    public OptifineScreen(Screen lastScreen) {
        super((Component)Component.m_237115_((String)"gui.touhou_little_maid.optifine_warning.title").m_130940_(ChatFormatting.DARK_RED).m_130940_(ChatFormatting.UNDERLINE));
        this.lastScreen = lastScreen;
    }

    public Component m_142562_() {
        return CommonComponents.m_267603_((Component[])new Component[]{super.m_142562_(), this.text});
    }

    protected void m_7856_() {
        super.m_7856_();
        this.m_142416_((GuiEventListener)Button.m_253074_((Component)Component.m_237115_((String)"gui.touhou_little_maid.optifine_warning.embeddium"), b -> this.openUrl("https://www.curseforge.com/minecraft/mc-mods/embeddium")).m_252987_(this.f_96543_ / 2 - 155, this.f_96544_ * 3 / 4 - 15, 150, 20).m_253136_());
        this.m_142416_((GuiEventListener)Button.m_253074_((Component)Component.m_237115_((String)"gui.touhou_little_maid.optifine_warning.oculus"), b -> this.openUrl("https://www.curseforge.com/minecraft/mc-mods/oculus")).m_252987_(this.f_96543_ / 2 + 5, this.f_96544_ * 3 / 4 - 15, 150, 20).m_253136_());
        this.exitButton = (Button)this.m_142416_((GuiEventListener)Button.m_253074_((Component)CommonComponents.f_130659_, pressed -> Minecraft.m_91087_().m_91152_(this.lastScreen)).m_252987_(this.f_96543_ / 2 - 75, this.f_96544_ * 3 / 4 + 25, 150, 20).m_253136_());
        this.exitButton.f_93623_ = false;
        this.message = MultiLineLabel.m_94341_((Font)this.f_96547_, (FormattedText)this.text, (int)(this.f_96543_ - 50));
    }

    public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        this.m_280273_(graphics);
        graphics.m_280653_(this.f_96547_, this.f_96539_, this.f_96543_ / 2, 30, 0xFFFFFF);
        this.message.m_6276_(graphics, this.f_96543_ / 2, 70);
        super.m_88315_(graphics, mouseX, mouseY, partialTicks);
    }

    public void m_86600_() {
        super.m_86600_();
        if (--this.ticksUntilEnable <= 0) {
            this.exitButton.f_93623_ = true;
        }
    }

    public boolean m_6913_() {
        return this.ticksUntilEnable <= 0;
    }

    public void m_7379_() {
        Minecraft.m_91087_().m_91152_(this.lastScreen);
    }

    private void openUrl(String url) {
        if (StringUtils.isNotBlank((CharSequence)url) && this.f_96541_ != null) {
            this.f_96541_.m_91152_((Screen)new ConfirmLinkScreen(yes -> {
                if (yes) {
                    Util.m_137581_().m_137646_(url);
                }
                this.f_96541_.m_91152_((Screen)this);
            }, url, true));
        }
    }
}

