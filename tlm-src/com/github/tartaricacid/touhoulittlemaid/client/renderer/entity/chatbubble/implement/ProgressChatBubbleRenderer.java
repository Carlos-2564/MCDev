/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.FormattedCharSequence
 *  net.minecraft.util.Mth
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.chatbubble.implement;

import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityMaidRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.chatbubble.EntityGraphics;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.chatbubble.IChatBubbleRenderer;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;

public class ProgressChatBubbleRenderer
implements IChatBubbleRenderer {
    private static final int MAX_WIDTH = 240;
    private final Font font;
    private final ResourceLocation bg;
    private final List<FormattedCharSequence> split;
    private final int barBackgroundColor;
    private final int barForegroundColor;
    private final double progress;
    private final boolean alignCenter;
    private final int width;
    private final int height;

    public ProgressChatBubbleRenderer(ResourceLocation bg, Component text, int barBackgroundColor, int barForegroundColor, double progress, boolean alignCenter) {
        this.font = Minecraft.m_91087_().f_91062_;
        this.bg = bg;
        this.split = this.font.m_92923_((FormattedText)text, 240);
        this.barBackgroundColor = barBackgroundColor;
        this.barForegroundColor = barForegroundColor;
        this.progress = Mth.m_14008_((double)progress, (double)0.0, (double)1.0);
        this.alignCenter = alignCenter;
        this.width = Mth.m_14045_((int)this.font.m_92852_((FormattedText)text), (int)100, (int)240);
        int n = this.split.size();
        Objects.requireNonNull(this.font);
        this.height = n * 9 + 12;
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    @Override
    public int getWidth() {
        return this.width;
    }

    @Override
    public void render(EntityMaidRenderer renderer, EntityGraphics graphics) {
        int y = 0;
        for (FormattedCharSequence sequence : this.split) {
            if (this.alignCenter) {
                int distance = this.width - this.font.m_92724_(sequence);
                graphics.drawString(this.font, sequence, (float)(distance / 2), (float)y, 0, false);
            } else {
                graphics.drawString(this.font, sequence, 0.0f, (float)y, 0, false);
            }
            Objects.requireNonNull(this.font);
            y += 9;
        }
        int margin = 1;
        int barHeight = 10;
        graphics.fill(0, y += 2, this.width, y + barHeight, this.barBackgroundColor);
        if (this.progress > 0.0) {
            int barWidth = (int)((double)(this.width - 2 * margin) * this.progress);
            graphics.getPoseStack().m_85837_(0.0, 0.0, -0.01);
            graphics.fill(margin, y + margin, barWidth, y + barHeight - margin, this.barForegroundColor);
        }
    }

    @Override
    public ResourceLocation getBackgroundTexture() {
        return this.bg;
    }
}

