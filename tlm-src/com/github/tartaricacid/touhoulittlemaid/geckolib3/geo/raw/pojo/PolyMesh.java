/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.PolysUnion;
import com.google.gson.annotations.SerializedName;

public class PolyMesh {
    @SerializedName(value="normalized_uvs")
    private boolean normalizedUvs;
    @SerializedName(value="normals")
    private double[] normals;
    @SerializedName(value="polys")
    private PolysUnion polys;
    @SerializedName(value="positions")
    private double[] positions;
    @SerializedName(value="uvs")
    private double[] uvs;
}

