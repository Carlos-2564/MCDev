/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.FaceUv;
import com.google.gson.annotations.SerializedName;

public class UvFaces {
    @SerializedName(value="down")
    private FaceUv down;
    @SerializedName(value="east")
    private FaceUv east;
    @SerializedName(value="north")
    private FaceUv north;
    @SerializedName(value="south")
    private FaceUv south;
    @SerializedName(value="up")
    private FaceUv up;
    @SerializedName(value="west")
    private FaceUv west;

    public FaceUv getDown() {
        return this.down;
    }

    public void setDown(FaceUv value) {
        this.down = value;
    }

    public FaceUv getEast() {
        return this.east;
    }

    public void setEast(FaceUv value) {
        this.east = value;
    }

    public FaceUv getNorth() {
        return this.north;
    }

    public void setNorth(FaceUv value) {
        this.north = value;
    }

    public FaceUv getSouth() {
        return this.south;
    }

    public void setSouth(FaceUv value) {
        this.south = value;
    }

    public FaceUv getUp() {
        return this.up;
    }

    public void setUp(FaceUv value) {
        this.up = value;
    }

    public FaceUv getWest() {
        return this.west;
    }

    public void setWest(FaceUv value) {
        this.west = value;
    }
}

