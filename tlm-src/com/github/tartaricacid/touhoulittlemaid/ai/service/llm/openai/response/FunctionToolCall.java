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

import com.google.gson.annotations.SerializedName;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;

public class FunctionToolCall {
    public static Codec<FunctionToolCall> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.optionalFieldOf("name").forGetter(s -> Optional.ofNullable(s.name)), (App)Codec.STRING.optionalFieldOf("arguments").forGetter(s -> Optional.ofNullable(s.arguments))).apply((Applicative)instance, (name, arguments) -> new FunctionToolCall(name.orElse(null), arguments.orElse(null))));
    @SerializedName(value="name")
    private String name;
    @SerializedName(value="arguments")
    private String arguments;

    public FunctionToolCall(String name, String arguments) {
        this.name = name;
        this.arguments = arguments;
    }

    public String getName() {
        return this.name;
    }

    public String getArguments() {
        return this.arguments;
    }
}

