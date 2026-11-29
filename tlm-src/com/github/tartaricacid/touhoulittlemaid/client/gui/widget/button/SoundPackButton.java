/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.client.renderer.texture.AbstractTexture
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceLocation
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button;

import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.FlatColorButton;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.texture.SizeTexture;
import com.github.tartaricacid.touhoulittlemaid.client.resource.pojo.CustomModelPack;
import com.github.tartaricacid.touhoulittlemaid.client.sound.pojo.SoundPackInfo;
import com.github.tartaricacid.touhoulittlemaid.util.ParseI18n;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import org.apache.commons.lang3.StringUtils;

public class SoundPackButton
extends FlatColorButton {
    private static final ResourceLocation ICON = new ResourceLocation("touhou_little_maid", "textures/gui/maid_custom_sound.png");
    private final SoundPackInfo info;
    private boolean isUse = false;

    public SoundPackButton(int pX, int pY, SoundPackInfo info, Button.OnPress onPress) {
        super(pX, pY, 230, 43, (Component)Component.m_237119_(), onPress);
        this.info = info;
    }

    @Override
    public void m_87963_(GuiGraphics graphics, int mouseX, int mouseY, float pPartialTick) {
        super.m_87963_(graphics, mouseX, mouseY, pPartialTick);
        ResourceLocation icon = this.info.getIcon();
        if (icon == null) {
            RenderSystem.setShader(GameRenderer::m_172817_);
            RenderSystem.setShaderTexture((int)0, (ResourceLocation)ICON);
            graphics.m_280163_(ICON, this.m_252754_() + 4, this.m_252907_() + 5, 0.0f, 16.0f, 32, 32, 256, 256);
        } else {
            if (this.info.getIconAnimation() == CustomModelPack.AnimationState.UNCHECK) {
                this.checkIconAnimation(this.info, icon);
            }
            if (this.info.getIconAnimation() == CustomModelPack.AnimationState.FALSE) {
                graphics.m_280163_(icon, this.m_252754_() + 4, this.m_252907_() + 5, 0.0f, 0.0f, 32, 32, 32, 32);
            } else {
                RenderSystem.setShader(GameRenderer::m_172817_);
                RenderSystem.setShaderTexture((int)0, (ResourceLocation)icon);
                int time = this.getTickTime() / this.info.getIconDelay();
                int iconIndex = time % this.info.getIconAspectRatio();
                graphics.m_280163_(icon, this.m_252754_() + 4, this.m_252907_() + 5, 0.0f, (float)(iconIndex * 32), 32, 32, 32, 32 * this.info.getIconAspectRatio());
            }
        }
        if (this.isUse) {
            RenderSystem.setShader(GameRenderer::m_172817_);
            RenderSystem.setShaderTexture((int)0, (ResourceLocation)ICON);
            graphics.m_280163_(ICON, this.m_252754_() + this.m_5711_() - 20, this.m_252907_() + 13, 32.0f, 0.0f, 16, 16, 256, 256);
        }
    }

    @Override
    public void m_280139_(GuiGraphics graphics, Font font, int pColor) {
        int startX = this.m_252754_() + 42;
        int startY = this.m_252907_() + 7;
        MutableComponent packName = ParseI18n.parse(this.info.getPackName());
        String version = this.info.getVersion();
        List<String> author = this.info.getAuthor();
        String date = this.info.getDate();
        graphics.m_280430_(font, (Component)packName, startX, startY, ChatFormatting.WHITE.m_126665_().intValue());
        if (StringUtils.isNotBlank((CharSequence)version)) {
            int titleWidth = font.m_92852_((FormattedText)packName);
            graphics.m_280488_(font, "\u00a7nv" + version, startX + titleWidth + 5, startY, ChatFormatting.AQUA.m_126665_().intValue());
        }
        if (!author.isEmpty()) {
            String authorListText = StringUtils.joinWith((String)I18n.m_118938_((String)"gui.touhou_little_maid.resources_download.author.delimiter", (Object[])new Object[0]), (Object[])new Object[]{author});
            String authorText = I18n.m_118938_((String)"gui.touhou_little_maid.resources_download.author", (Object[])new Object[]{authorListText});
            graphics.m_280488_(font, authorText, startX, startY += 10, ChatFormatting.GOLD.m_126665_().intValue());
        }
        if (StringUtils.isNotBlank((CharSequence)date)) {
            MutableComponent dateText = Component.m_237110_((String)"gui.touhou_little_maid.skin.text.date", (Object[])new Object[]{date});
            graphics.m_280430_(font, (Component)dateText, startX, startY += 10, ChatFormatting.GREEN.m_126665_().intValue());
        }
    }

    private int getTickTime() {
        return (int)System.currentTimeMillis() / 50;
    }

    private void checkIconAnimation(SoundPackInfo info, ResourceLocation icon) {
        AbstractTexture iconText = Minecraft.m_91087_().f_90987_.m_118506_(icon);
        if (iconText instanceof SizeTexture) {
            int height;
            int width = ((SizeTexture)iconText).getWidth();
            if (width >= (height = ((SizeTexture)iconText).getHeight())) {
                info.setIconAnimation(CustomModelPack.AnimationState.FALSE);
            } else {
                info.setIconAnimation(CustomModelPack.AnimationState.TRUE);
                info.setIconAspectRatio(height / width);
            }
        } else {
            info.setIconAnimation(CustomModelPack.AnimationState.FALSE);
        }
    }

    public boolean isUse() {
        return this.isUse;
    }

    public void setUse(boolean use) {
        this.isUse = use;
    }
}

