/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
 *  net.minecraftforge.client.ConfigScreenHandler$ConfigScreenFactory
 *  net.minecraftforge.fml.ModList
 *  net.minecraftforge.fml.ModLoadingContext
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.mod;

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
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import org.apache.commons.lang3.StringUtils;

public class ClothConfigScreen
extends Screen {
    private final String clothConfigUrl = "https://www.curseforge.com/minecraft/mc-mods/cloth-config";
    private final Screen lastScreen;
    private MultiLineLabel message = MultiLineLabel.f_94331_;

    protected ClothConfigScreen(Screen lastScreen) {
        super((Component)Component.m_237113_((String)"Cloth Config API"));
        this.lastScreen = lastScreen;
    }

    public static void open() {
        Minecraft.m_91087_().m_91152_((Screen)new ClothConfigScreen(Minecraft.m_91087_().f_91080_));
    }

    protected void m_7856_() {
        int posX = (this.f_96543_ - 200) / 2;
        int posY = this.f_96544_ / 2;
        this.message = MultiLineLabel.m_94341_((Font)this.f_96547_, (FormattedText)Component.m_237115_((String)"gui.touhou_little_maid.cloth_config_warning.tips"), (int)300);
        this.m_142416_((GuiEventListener)Button.m_253074_((Component)Component.m_237115_((String)"gui.touhou_little_maid.cloth_config_warning.download"), b -> this.openUrl("https://www.curseforge.com/minecraft/mc-mods/cloth-config")).m_252987_(posX, posY - 15, 200, 20).m_253136_());
        this.m_142416_((GuiEventListener)Button.m_253074_((Component)CommonComponents.f_130660_, pressed -> Minecraft.m_91087_().m_91152_(this.lastScreen)).m_252987_(posX, posY + 50, 200, 20).m_253136_());
    }

    public void m_88315_(GuiGraphics graphics, int pMouseX, int pMouseY, float pPartialTick) {
        this.m_280273_(graphics);
        this.message.m_6276_(graphics, this.f_96543_ / 2, 80);
        super.m_88315_(graphics, pMouseX, pMouseY, pPartialTick);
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

    public static void registerNoClothConfigPage() {
        if (!ModList.get().isLoaded("cloth_config")) {
            ModLoadingContext.get().registerExtensionPoint(ConfigScreenHandler.ConfigScreenFactory.class, () -> new ConfigScreenHandler.ConfigScreenFactory((client, parent) -> new ClothConfigScreen((Screen)parent)));
        }
    }
}

