/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.datapack.pojo;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public record BoardStateRecord(@SerializedName(value="tags") List<String> tags, @SerializedName(value="display") Display display, @SerializedName(value="data") String data, @SerializedName(value="weight") int weight) {

    public record Display(@SerializedName(value="description") String description, @SerializedName(value="author") String author) {
    }
}

