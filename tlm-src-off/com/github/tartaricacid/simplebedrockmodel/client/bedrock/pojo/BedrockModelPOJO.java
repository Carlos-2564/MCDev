/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  javax.annotation.Nullable
 */
package com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.GeometryModelLegacy;
import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.GeometryModelNew;
import com.google.gson.annotations.SerializedName;
import javax.annotation.Nullable;

public class BedrockModelPOJO {
    @SerializedName(value="format_version")
    private String formatVersion;
    @SerializedName(value="geometry.model")
    @Nullable
    private GeometryModelLegacy geometryModelLegacy;
    @SerializedName(value="minecraft:geometry")
    @Nullable
    private GeometryModelNew[] geometryModelNew;

    public String getFormatVersion() {
        return this.formatVersion;
    }

    @Nullable
    public GeometryModelLegacy getGeometryModelLegacy() {
        return this.geometryModelLegacy;
    }

    @Nullable
    public GeometryModelNew getGeometryModelNew() {
        if (this.geometryModelNew == null || this.geometryModelNew.length == 0) {
            return null;
        }
        return this.geometryModelNew[0];
    }
}

