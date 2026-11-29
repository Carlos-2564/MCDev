/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.pipeline.RenderTarget
 *  com.mojang.blaze3d.platform.NativeImage
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.Screenshot
 *  org.lwjgl.system.MemoryUtil
 */
package com.github.tartaricacid.touhoulittlemaid.util;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import org.lwjgl.system.MemoryUtil;

public final class IconCache {
    public static final int BACKGROUND_COLOR = -16711936;
    public static final int BACKGROUND_COLOR_SHIFTED = -16711936;

    public static NativeImage exportImageFromScreenshot(int scaleImage, int backgroundColor) {
        NativeImage imageFull = Screenshot.m_92279_((RenderTarget)Minecraft.m_91087_().m_91385_());
        NativeImage image = IconCache.getSubImage(imageFull, scaleImage, scaleImage);
        imageFull.close();
        for (int cx = 0; cx < image.m_84982_(); ++cx) {
            for (int cy = 0; cy < image.m_85084_(); ++cy) {
                int color = image.m_84985_(cx, cy);
                if (color != backgroundColor) continue;
                image.m_84988_(cx, cy, 0);
            }
        }
        return image;
    }

    private static NativeImage getSubImage(NativeImage image, int width, int height) {
        NativeImage imageSub = new NativeImage(width, height, false);
        for (int y = 0; y < imageSub.m_85084_(); ++y) {
            int pointerOffset = y * image.m_84982_() * image.m_85102_().m_85161_();
            int pointerOffsetSub = y * imageSub.m_84982_() * imageSub.m_85102_().m_85161_();
            MemoryUtil.memCopy((long)(image.f_84964_ + (long)pointerOffset), (long)(imageSub.f_84964_ + (long)pointerOffsetSub), (long)((long)imageSub.m_84982_() * (long)image.m_85102_().m_85161_()));
        }
        return imageSub;
    }
}

