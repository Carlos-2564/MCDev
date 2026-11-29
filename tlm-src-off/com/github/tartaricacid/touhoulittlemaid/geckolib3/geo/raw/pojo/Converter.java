/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.stream.JsonReader
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.RawGeoModel;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.stream.JsonReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;

public class Converter {
    private static final Gson GSON = new GsonBuilder().disableHtmlEscaping().create();

    public static RawGeoModel fromJsonString(String json) {
        return (RawGeoModel)GSON.fromJson(json, RawGeoModel.class);
    }

    public static RawGeoModel fromInputStream(InputStream stream) {
        return (RawGeoModel)GSON.fromJson(new JsonReader((Reader)new InputStreamReader(stream, StandardCharsets.UTF_8)), RawGeoModel.class);
    }
}

