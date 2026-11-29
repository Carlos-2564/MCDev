/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response;

import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.FunctionToolCall;
import com.google.gson.annotations.SerializedName;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;

public class ToolCall {
    public static Codec<ToolCall> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.optionalFieldOf("id").forGetter(s -> Optional.ofNullable(s.id)), (App)FunctionToolCall.CODEC.optionalFieldOf("function").forGetter(s -> Optional.ofNullable(s.functionToolCall))).apply((Applicative)instance, (id, call) -> new ToolCall(id.orElse(null), call.orElse(null))));
    @SerializedName(value="id")
    private String id;
    @SerializedName(value="type")
    private String type = "function";
    @SerializedName(value="function")
    private FunctionToolCall functionToolCall;

    public ToolCall(String id, FunctionToolCall functionToolCall) {
        this.id = id;
        this.functionToolCall = functionToolCall;
    }

    public String getId() {
        return this.id;
    }

    public String getType() {
        return this.type;
    }

    public FunctionToolCall getFunction() {
        return this.functionToolCall;
    }
}

