/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.FormatVersion;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.MinecraftGeometry;
import com.google.gson.annotations.SerializedName;

public class RawGeoModel {
    @SerializedName(value="format_version")
    private FormatVersion formatVersion;
    @SerializedName(value="minecraft:geometry")
    private MinecraftGeometry[] minecraftGeometry;

    public FormatVersion getFormatVersion() {
        return this.formatVersion;
    }

    public MinecraftGeometry[] getMinecraftGeometry() {
        return this.minecraftGeometry;
    }
}

