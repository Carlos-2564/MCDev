/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  javax.annotation.Nullable
 */
package com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.CubesItem;
import com.google.gson.annotations.SerializedName;
import javax.annotation.Nullable;

public class BonesItem {
    @SerializedName(value="cubes")
    private CubesItem[] cubes;
    @SerializedName(value="name")
    private String name;
    @SerializedName(value="pivot")
    private float[] pivot;
    @SerializedName(value="rotation")
    private float[] rotation;
    @SerializedName(value="parent")
    private String parent;
    @SerializedName(value="mirror")
    private boolean mirror = false;

    @Nullable
    public CubesItem[] getCubes() {
        return this.cubes;
    }

    public String getName() {
        return this.name;
    }

    public float[] getPivot() {
        return this.pivot;
    }

    public float[] getRotation() {
        return this.rotation;
    }

    public String getParent() {
        return this.parent;
    }

    public boolean isMirror() {
        return this.mirror;
    }
}

