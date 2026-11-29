/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.UvUnion;
import com.google.gson.annotations.SerializedName;

public class Cube {
    @SerializedName(value="inflate")
    private Double inflate;
    @SerializedName(value="mirror")
    private Boolean mirror;
    @SerializedName(value="origin")
    private double[] origin = new double[]{0.0, 0.0, 0.0};
    @SerializedName(value="pivot")
    private double[] pivot = new double[]{0.0, 0.0, 0.0};
    @SerializedName(value="rotation")
    private double[] rotation = new double[]{0.0, 0.0, 0.0};
    @SerializedName(value="size")
    private double[] size = new double[]{1.0, 1.0, 1.0};
    @SerializedName(value="uv")
    private UvUnion uv;

    public Double getInflate() {
        return this.inflate;
    }

    public void setInflate(Double value) {
        this.inflate = value;
    }

    public Boolean getMirror() {
        return this.mirror;
    }

    public void setMirror(Boolean value) {
        this.mirror = value;
    }

    public double[] getOrigin() {
        return this.origin;
    }

    public void setOrigin(double[] value) {
        this.origin = value;
    }

    public double[] getPivot() {
        return this.pivot;
    }

    public void setPivot(double[] value) {
        this.pivot = value;
    }

    public double[] getRotation() {
        return this.rotation;
    }

    public void setRotation(double[] value) {
        this.rotation = value;
    }

    public double[] getSize() {
        return this.size;
    }

    public void setSize(double[] value) {
        this.size = value;
    }

    public UvUnion getUv() {
        return this.uv;
    }

    public void setUv(UvUnion value) {
        this.uv = value;
    }
}

