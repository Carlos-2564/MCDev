/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.NativeImage
 *  com.mojang.blaze3d.platform.TextureUtil
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.renderer.texture.AbstractTexture
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.resources.ResourceManager
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.texture;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;

public class CacheIconTexture
extends AbstractTexture {
    private final ResourceLocation modelId;
    private NativeImage imageIn;

    public CacheIconTexture(ResourceLocation modelId, NativeImage imageIn) {
        this.modelId = modelId;
        this.imageIn = imageIn;
    }

    public void m_6704_(ResourceManager manager) {
        if (!RenderSystem.isOnRenderThreadOrInit()) {
            RenderSystem.recordRenderCall(this::doLoad);
        } else {
            this.doLoad();
        }
    }

    private void doLoad() {
        if (this.imageIn == null) {
            return;
        }
        int width = this.imageIn.m_84982_();
        int height = this.imageIn.m_85084_();
        TextureUtil.prepareImage((int)this.m_117963_(), (int)0, (int)width, (int)height);
        this.imageIn.m_85013_(0, 0, 0, 0, 0, width, height, false, false, false, true);
        this.imageIn = null;
    }

    public ResourceLocation getModelId() {
        return this.modelId;
    }
}

