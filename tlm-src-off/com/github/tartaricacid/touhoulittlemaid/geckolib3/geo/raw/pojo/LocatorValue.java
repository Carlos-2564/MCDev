/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 *  com.google.gson.annotations.JsonAdapter
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.raw.pojo.LocatorClass;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.annotations.JsonAdapter;
import java.lang.reflect.Type;

@JsonAdapter(value=Serializer.class)
public class LocatorValue {
    public LocatorClass locatorClassValue;
    public double[] doubleArrayValue;

    protected static class Serializer
    implements JsonSerializer<LocatorValue>,
    JsonDeserializer<LocatorValue> {
        protected Serializer() {
        }

        public LocatorValue deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            LocatorValue result = new LocatorValue();
            if (json.isJsonArray()) {
                result.doubleArrayValue = (double[])context.deserialize(json, double[].class);
            } else if (json.isJsonObject()) {
                result.locatorClassValue = (LocatorClass)context.deserialize(json, LocatorClass.class);
            }
            return result;
        }

        public JsonElement serialize(LocatorValue src, Type typeOfSrc, JsonSerializationContext context) {
            return src.locatorClassValue != null ? context.serialize((Object)src.locatorClassValue) : context.serialize((Object)src.doubleArrayValue);
        }
    }
}

