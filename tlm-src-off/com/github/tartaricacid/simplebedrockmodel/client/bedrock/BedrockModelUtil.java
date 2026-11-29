/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.resources.ResourceLocation$Serializer
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.github.tartaricacid.simplebedrockmodel.client.bedrock;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.CubesItem;
import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.FaceItem;
import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.FaceUVsItem;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public final class BedrockModelUtil {
    public static final Gson GSON = new GsonBuilder().registerTypeAdapter(ResourceLocation.class, (Object)new ResourceLocation.Serializer()).registerTypeAdapter(CubesItem.class, (Object)new CubesItem.Deserializer()).create();

    public static FaceUVsItem singleSouthFace() {
        return new FaceUVsItem(BedrockModelUtil.emptyFace(), BedrockModelUtil.emptyFace(), BedrockModelUtil.emptyFace(), BedrockModelUtil.single16xFace(), BedrockModelUtil.emptyFace(), BedrockModelUtil.emptyFace());
    }

    public static FaceItem single16xFace() {
        return new FaceItem(new float[]{0.0f, 0.0f}, new float[]{16.0f, 16.0f});
    }

    public static FaceItem emptyFace() {
        return new FaceItem(new float[]{0.0f, 0.0f}, new float[]{0.0f, 0.0f});
    }
}

