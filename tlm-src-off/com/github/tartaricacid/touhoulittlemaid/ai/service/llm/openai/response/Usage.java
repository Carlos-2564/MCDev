/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response;

import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.CompletionTokensDetails;
import com.google.gson.annotations.SerializedName;

public class Usage {
    @SerializedName(value="prompt_tokens")
    private int promptTokens;
    @SerializedName(value="completion_tokens")
    private int completionTokens;
    @SerializedName(value="total_tokens")
    private int totalTokens;
    @SerializedName(value="completion_tokens_details")
    private CompletionTokensDetails completionTokensDetails;

    public int getPromptTokens() {
        return this.promptTokens;
    }

    public int getCompletionTokens() {
        return this.completionTokens;
    }

    public int getTotalTokens() {
        return this.totalTokens;
    }

    public CompletionTokensDetails getCompletionTokensDetails() {
        return this.completionTokensDetails;
    }
}

