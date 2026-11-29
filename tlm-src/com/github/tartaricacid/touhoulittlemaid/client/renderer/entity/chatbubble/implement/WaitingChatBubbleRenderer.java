/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  javax.annotation.Nullable
 *  net.minecraft.Util
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.chatbubble.implement;

import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityMaidRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.chatbubble.EntityGraphics;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.chatbubble.IChatBubbleRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.ResourceLocation;

public class WaitingChatBubbleRenderer
implements IChatBubbleRenderer {
    private static final float SECONDARY_TEXT_SCALE = 0.5f;
    private static final int SECONDARY_TEXT_COLOR = 0x666666;
    private final Font font;
    private final int width;
    private final int height;
    private final ResourceLocation bg;
    private final Component text;
    @Nullable
    private final Component secondaryText;
    private final ResourceLocation icon;

    public WaitingChatBubbleRenderer(ResourceLocation bg, Component text, @Nullable Component secondaryText, ResourceLocation icon) {
        this.font = Minecraft.m_91087_().f_91062_;
        this.bg = bg;
        this.text = text;
        this.secondaryText = secondaryText;
        this.icon = icon;
        int mainWidth = this.font.m_92852_((FormattedText)text);
        if (secondaryText == null) {
            this.width = mainWidth;
            this.height = 16;
        } else {
            int secondaryWidth = Math.round((float)this.font.m_92852_((FormattedText)secondaryText) * 0.5f);
            this.width = Math.max(mainWidth, secondaryWidth);
            Objects.requireNonNull(this.font);
            Objects.requireNonNull(this.font);
            this.height = 9 + Math.round(9.0f * 0.5f) + 3;
        }
    }

    @Override
    public int getHeight() {
        return this.height;
    }

    @Override
    public int getWidth() {
        return this.width + 18;
    }

    @Override
    public void render(EntityMaidRenderer renderer, EntityGraphics graphics) {
        graphics.getPoseStack().m_85836_();
        float time = Util.m_137550_() % 3600L;
        graphics.getPoseStack().m_252880_(8.0f, (float)this.height / 2.0f, 0.0f);
        graphics.getPoseStack().m_252781_(Axis.f_252403_.m_252977_(time));
        graphics.blit(this.icon, -8, -8, 0.0f, 0.0f, 16, 16, 16, 16);
        graphics.getPoseStack().m_85849_();
        if (this.secondaryText == null) {
            Objects.requireNonNull(this.font);
            graphics.drawString(this.font, this.text, 18, (this.height - 9) / 2 + 1, 0, false);
        } else {
            graphics.drawString(this.font, this.text, 18, 2, 0, false);
            graphics.getPoseStack().m_85836_();
            PoseStack poseStack = graphics.getPoseStack();
            Objects.requireNonNull(this.font);
            poseStack.m_252880_(18.0f, (float)(9 + 1), 0.0f);
            graphics.getPoseStack().m_85841_(0.5f, 0.5f, 1.0f);
            graphics.drawString(this.font, this.secondaryText, 0, 5, 0x666666, false);
            graphics.getPoseStack().m_85849_();
        }
    }

    @Override
    public ResourceLocation getBackgroundTexture() {
        return this.bg;
    }
}

