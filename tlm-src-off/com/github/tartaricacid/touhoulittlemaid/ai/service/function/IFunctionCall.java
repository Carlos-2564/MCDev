/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.function;

import com.github.tartaricacid.touhoulittlemaid.ai.service.function.response.ToolResponse;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.ObjectParameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.Parameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.request.ChatCompletion;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.mojang.serialization.Codec;

@Deprecated(since="1.5.1", forRemoval=true)
public interface IFunctionCall<T> {
    public String getId();

    public String getDescription(EntityMaid var1);

    public Parameter addParameters(ObjectParameter var1, EntityMaid var2);

    public Codec<T> codec();

    default public boolean addToChatCompletion(EntityMaid maid, ChatCompletion chatCompletion) {
        return true;
    }

    public ToolResponse onToolCall(T var1, EntityMaid var2);
}

