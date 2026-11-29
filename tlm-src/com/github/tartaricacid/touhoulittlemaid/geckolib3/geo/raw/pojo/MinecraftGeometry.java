/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.Bone;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.ModelProperties;
import com.google.gson.annotations.SerializedName;

public class MinecraftGeometry {
    @SerializedName(value="bones")
    private Bone[] bones;
    @SerializedName(value="cape")
    private String cape;
    @SerializedName(value="description")
    private ModelProperties modelProperties;

    public Bone[] getBones() {
        return this.bones;
    }

    public void setBones(Bone[] value) {
        this.bones = value;
    }

    public String getCape() {
        return this.cape;
    }

    public void setCape(String value) {
        this.cape = value;
    }

    public ModelProperties getProperties() {
        return this.modelProperties;
    }

    public void setProperties(ModelProperties value) {
        this.modelProperties = value;
    }
}

