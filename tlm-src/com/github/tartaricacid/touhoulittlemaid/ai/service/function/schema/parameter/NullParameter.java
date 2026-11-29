/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter;

import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.Parameter;
import com.google.gson.annotations.SerializedName;

public class NullParameter
extends Parameter {
    @SerializedName(value="type")
    private String type = "null";

    private NullParameter() {
    }

    public static NullParameter create() {
        return new NullParameter();
    }
}

