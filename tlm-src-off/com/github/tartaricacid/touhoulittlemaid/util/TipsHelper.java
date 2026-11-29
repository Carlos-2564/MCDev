/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.FormattedCharSequence
 *  net.minecraft.util.Mth
 */
package com.github.tartaricacid.touhoulittlemaid.util;

import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;

public final class TipsHelper {
    private static final ResourceLocation BUTTON = new ResourceLocation("touhou_little_maid", "textures/gui/maid_gui_button.png");

    public static void renderTips(GuiGraphics graphics, Button button, Component text) {
        int last;
        int i;
        int startX;
        int times;
        int textWidth;
        Font font;
        List split;
        int size;
        graphics.pose().pushPose();
        graphics.pose().translate(0.0f, 0.0f, 450.0f);
        if (text.equals(Component.empty())) {
            return;
        }
        int xOffset = button.getX() + button.getWidth() - 8;
        int yOffset = button.getY() - 12;
        long number = System.currentTimeMillis() / 400L % 2L;
        if (number == 1L) {
            ++yOffset;
        }
        if ((size = (split = (font = Minecraft.getInstance().font).split((FormattedText)text, 124)).size()) == 1) {
            textWidth = Mth.clamp((int)(font.width((FormattedText)text) + 26), (int)40, (int)150);
            RenderSystem.enableDepthTest();
            graphics.blit(BUTTON, xOffset, yOffset, 0, 128, 10, 20);
            times = (textWidth - 20) / 20;
            startX = xOffset + 10;
            for (i = 0; i < times; ++i) {
                graphics.blit(BUTTON, startX, yOffset, 10, 128, 20, 20);
                startX += 20;
            }
            last = textWidth - times * 20 - 20;
            graphics.blit(BUTTON, startX, yOffset, 10, 128, last, 20);
            graphics.blit(BUTTON, xOffset + textWidth - 10, yOffset, 30, 128, 10, 20);
            graphics.blit(BUTTON, xOffset + textWidth - 20, yOffset - 2, 42, 128, 16, 16);
            graphics.drawString(font, text, xOffset + 5, yOffset + 4, 0xFFFF55, false);
        }
        if (size == 2) {
            textWidth = font.width((FormattedCharSequence)split.get(0)) + 26;
            RenderSystem.enableDepthTest();
            graphics.blit(BUTTON, xOffset, yOffset -= 10, 0, 149, 10, 30);
            times = (textWidth - 20) / 20;
            startX = xOffset + 10;
            for (i = 0; i < times; ++i) {
                graphics.blit(BUTTON, startX, yOffset, 10, 149, 20, 30);
                startX += 20;
            }
            last = textWidth - times * 20 - 20;
            graphics.blit(BUTTON, startX, yOffset, 10, 149, last, 30);
            graphics.blit(BUTTON, xOffset + textWidth - 10, yOffset, 30, 149, 10, 30);
            graphics.blit(BUTTON, xOffset + textWidth - 20, yOffset + 5, 42, 128, 16, 16);
            graphics.drawString(font, (FormattedCharSequence)split.get(0), xOffset + 5, yOffset + 4, 0xFFFF55, false);
            graphics.drawString(font, (FormattedCharSequence)split.get(1), xOffset + 5, yOffset + 14, 0xFFFF55, false);
        }
        if (size >= 3) {
            textWidth = font.width((FormattedCharSequence)split.get(0)) + 26;
            RenderSystem.enableDepthTest();
            graphics.blit(BUTTON, xOffset, yOffset -= 20, 0, 180, 10, 40);
            times = (textWidth - 20) / 20;
            startX = xOffset + 10;
            for (i = 0; i < times; ++i) {
                graphics.blit(BUTTON, startX, yOffset, 10, 180, 20, 40);
                startX += 20;
            }
            last = textWidth - times * 20 - 20;
            graphics.blit(BUTTON, startX, yOffset, 10, 180, last, 40);
            graphics.blit(BUTTON, xOffset + textWidth - 10, yOffset, 30, 180, 10, 40);
            graphics.blit(BUTTON, xOffset + textWidth - 20, yOffset + 10, 42, 128, 16, 16);
            graphics.drawString(font, (FormattedCharSequence)split.get(0), xOffset + 5, yOffset + 4, 0xFFFF55, false);
            graphics.drawString(font, (FormattedCharSequence)split.get(1), xOffset + 5, yOffset + 14, 0xFFFF55, false);
            graphics.drawString(font, (FormattedCharSequence)split.get(2), xOffset + 5, yOffset + 24, 0xFFFF55, false);
        }
        graphics.pose().popPose();
    }
}

