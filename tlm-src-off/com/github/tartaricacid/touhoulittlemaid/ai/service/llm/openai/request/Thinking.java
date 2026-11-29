/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.request;

import com.google.gson.annotations.SerializedName;

public class Thinking {
    @SerializedName(value="type")
    private final Type type;

    private Thinking(Type type) {
        this.type = type;
    }

    public static Thinking enabled() {
        return new Thinking(Type.ENABLED);
    }

    public static Thinking disabled() {
        return new Thinking(Type.DISABLED);
    }

    public static enum Type {
        ENABLED,
        DISABLED;

    }
}

