/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.BonesItem;
import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.CubesItem;
import com.google.gson.annotations.SerializedName;

public class GeometryModelLegacy {
    @SerializedName(value="bones")
    private BonesItem[] bones;
    @SerializedName(value="textureheight")
    private int textureHeight;
    @SerializedName(value="texturewidth")
    private int textureWidth;
    @SerializedName(value="visible_bounds_height")
    private float visibleBoundsHeight;
    @SerializedName(value="visible_bounds_width")
    private float visibleBoundsWidth;
    @SerializedName(value="visible_bounds_offset")
    private float[] visibleBoundsOffset;

    public BonesItem[] getBones() {
        return this.bones;
    }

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

    public void deco() {
        if (this.bones == null) {
            return;
        }
        for (BonesItem bonesItem : this.bones) {
            if (bonesItem.getCubes() == null) continue;
            for (CubesItem cubesItem : bonesItem.getCubes()) {
                if (cubesItem.isHasMirror()) continue;
                cubesItem.setMirror(bonesItem.isMirror());
            }
        }
    }
}

