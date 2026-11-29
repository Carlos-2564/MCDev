/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo;

import com.google.gson.annotations.SerializedName;

public class Description {
    @SerializedName(value="texture_height")
    private int textureHeight;
    @SerializedName(value="texture_width")
    private int textureWidth;
    @SerializedName(value="visible_bounds_height")
    private float visibleBoundsHeight;
    @SerializedName(value="visible_bounds_width")
    private float visibleBoundsWidth;
    @SerializedName(value="visible_bounds_offset")
    private float[] visibleBoundsOffset;

    public int getTextureHeight() {
        return this.textureHeight;
    }

    public int getTextureWidth() {
        return this.textureWidth;
    }

    public float getVisibleBoundsHeight() {
        return this.visibleBoundsHeight;
    }

    public float getVisibleBoundsWidth() {
        return this.visibleBoundsWidth;
    }

    public float[] getVisibleBoundsOffset() {
        return this.visibleBoundsOffset;
    }
}

