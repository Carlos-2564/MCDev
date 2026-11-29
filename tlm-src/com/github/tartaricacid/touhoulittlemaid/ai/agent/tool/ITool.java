/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  net.minecraft.network.chat.Component
 *  org.jetbrains.annotations.ApiStatus$AvailableSince
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.tool;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.LLMCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.ObjectParameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.Parameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.request.ChatCompletion;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.mojang.serialization.Codec;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.ApiStatus;

public interface ITool<T> {
    public static String invalidParam(String parameterName, Collection<String> values, String reason) {
        String joined = String.join((CharSequence)", ", values);
        String correctUsage = "%s: choose one of [%s]".formatted(parameterName, joined);
        return "Invalid parameter: %s. Correct usage: %s".formatted(reason, correctUsage);
    }

    public String id();

    public String summary(EntityMaid var1);

    public Parameter parameters(ObjectParameter var1, EntityMaid var2);

    public Codec<T> codec();

    public LLMCallback onCall(String var1, T var2, LLMCallback var3);

    @ApiStatus.AvailableSince(value="1.5.2")
    default public CompletableFuture<LLMCallback> onCallAsync(String toolCallId, T result, LLMCallback callback, LLMClient client) {
        LLMCallback onCall = this.onCall(toolCallId, result, callback);
        return CompletableFuture.completedFuture(onCall);
    }

    default public String invocationSummary(T result) {
        return this.id();
    }

    @ApiStatus.AvailableSince(value="1.5.2")
    default public Component invocationSummaryComponent(T result) {
        return Component.m_237119_();
    }

    default public boolean trigger(EntityMaid maid, ChatCompletion chatCompletion) {
        return true;
    }
}

