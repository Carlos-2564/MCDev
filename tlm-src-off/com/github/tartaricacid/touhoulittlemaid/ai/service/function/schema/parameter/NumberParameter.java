/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter;

import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.Parameter;
import com.google.gson.annotations.SerializedName;

public class NumberParameter
extends Parameter {
    @SerializedName(value="type")
    private String type = "number";
    @SerializedName(value="minimum")
    private Double minimum = null;
    @SerializedName(value="exclusiveMinimum")
    private Double exclusiveMinimum = null;
    @SerializedName(value="maximum")
    private Double maximum = null;
    @SerializedName(value="exclusiveMaximum")
    private Double exclusiveMaximum = null;

    private NumberParameter() {
    }

    public static NumberParameter create() {
        return new NumberParameter();
    }

    public NumberParameter setMinimum(double minimum) {
        this.minimum = minimum;
        return this;
    }

    public NumberParameter setExclusiveMinimum(double exclusiveMinimum) {
        this.exclusiveMinimum = exclusiveMinimum;
        return this;
    }

    public NumberParameter setMaximum(double maximum) {
        this.maximum = maximum;
        return this;
    }

    public NumberParameter setExclusiveMaximum(double exclusiveMaximum) {
        this.exclusiveMaximum = exclusiveMaximum;
        return this;
    }

    @Override
    public NumberParameter setTitle(String title) {
        return (NumberParameter)super.setTitle(title);
    }

    @Override
    public NumberParameter setDescription(String description) {
        return (NumberParameter)super.setDescription(description);
    }

    @Override
    public NumberParameter setDefaultValue(String defaultValue) {
        return (NumberParameter)super.setDefaultValue(defaultValue);
    }

    @Override
    public NumberParameter addEnumValues(String ... enumValues) {
        return (NumberParameter)super.addEnumValues(enumValues);
    }
}

