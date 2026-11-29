/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo;

import com.google.gson.annotations.SerializedName;

public class ModelProperties {
    @SerializedName(value="identifier")
    private String identifier;
    @SerializedName(value="texture_height")
    private double textureHeight;
    @SerializedName(value="texture_width")
    private double textureWidth;
    @SerializedName(value="visible_bounds_height")
    private double visibleBoundsHeight;
    @SerializedName(value="visible_bounds_width")
    private double visibleBoundsWidth;
    @SerializedName(value="visible_bounds_offset")
    private double[] visibleBoundsOffset;

    public String getIdentifier() {
        return this.identifier;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public Double getTextureHeight() {
        return this.textureHeight;
    }

    public void setTextureHeight(Double value) {
        this.textureHeight = value;
    }

    public Double getTextureWidth() {
        return this.textureWidth;
    }

    public void setTextureWidth(Double value) {
        this.textureWidth = value;
    }

    public Double getVisibleBoundsHeight() {
        return this.visibleBoundsHeight;
    }

    public void setVisibleBoundsHeight(Double value) {
        this.visibleBoundsHeight = value;
    }

    public Double getVisibleBoundsWidth() {
        return this.visibleBoundsWidth;
    }

    public void setVisibleBoundsWidth(Double value) {
        this.visibleBoundsWidth = value;
    }

    public double[] getVisibleBoundsOffset() {
        return this.visibleBoundsOffset;
    }

    public void setVisibleBoundsOffset(double[] value) {
        this.visibleBoundsOffset = value;
    }
}

