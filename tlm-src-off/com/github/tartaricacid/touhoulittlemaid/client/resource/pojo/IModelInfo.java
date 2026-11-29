/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.client.resource.pojo;

import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.resources.ResourceLocation;

public interface IModelInfo {
    public static ResourceLocation createCacheIconId(ResourceLocation modelId) {
        String namespace = modelId.getNamespace();
        String path = modelId.getPath();
        return new ResourceLocation(namespace, path + "/cache");
    }

    public ResourceLocation getModelId();

    public ResourceLocation getCacheIconId();

    public String getName();

    public ResourceLocation getModel();

    public boolean isGeckoModel();

    @Nullable
    public List<ResourceLocation> getAnimation();

    public ResourceLocation getTexture();

    @Nullable
    public List<ResourceLocation> getExtraTextures();

    public List<String> getDescription();

    public float getRenderItemScale();

    public <T extends IModelInfo> T decorate();

    public <T extends IModelInfo> T extra(ResourceLocation var1, ResourceLocation var2);
}

