/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.BonesItem;
import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.CubesItem;
import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.Description;
import com.google.gson.annotations.SerializedName;

public class GeometryModelNew {
    @SerializedName(value="description")
    private Description description;
    @SerializedName(value="bones")
    private BonesItem[] bones;

    public Description getDescription() {
        return this.description;
    }

    public BonesItem[] getBones() {
        return this.bones;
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

