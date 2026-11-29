/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 *  com.google.gson.annotations.JsonAdapter
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.PolysEnum;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.annotations.JsonAdapter;
import java.io.IOException;
import java.lang.reflect.Type;

@JsonAdapter(value=Serializer.class)
public class PolysUnion {
    public double[][][] doubleArrayArrayArrayValue;
    public PolysEnum enumValue;

    protected static class Serializer
    implements JsonSerializer<PolysUnion>,
    JsonDeserializer<PolysUnion> {
        protected Serializer() {
        }

        public PolysUnion deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            PolysUnion result = new PolysUnion();
            if (json.isJsonArray()) {
                result.doubleArrayArrayArrayValue = (double[][][])context.deserialize(json, double[][][].class);
            } else if (json.isJsonPrimitive()) {
                try {
                    result.enumValue = PolysEnum.forValue(json.getAsString());
                }
                catch (IOException e) {
                    throw new IllegalArgumentException(e);
                }
            }
            return result;
        }

        public JsonElement serialize(PolysUnion src, Type typeOfSrc, JsonSerializationContext context) {
            return src.doubleArrayArrayArrayValue != null ? context.serialize((Object)src.doubleArrayArrayArrayValue) : new JsonPrimitive(src.enumValue.toValue());
        }
    }
}

