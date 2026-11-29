/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.request;

import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.FunctionTool;
import com.google.gson.annotations.SerializedName;

public class Tool {
    @SerializedName(value="type")
    private String type = "function";
    @SerializedName(value="function")
    private FunctionTool function;

    public Tool(FunctionTool function) {
        this.function = function;
    }
}

