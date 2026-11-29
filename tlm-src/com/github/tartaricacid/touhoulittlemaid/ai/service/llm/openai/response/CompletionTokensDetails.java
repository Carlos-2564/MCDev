/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response;

import com.google.gson.annotations.SerializedName;

public class CompletionTokensDetails {
    @SerializedName(value="reasoning_tokens")
    private int reasoningTokens;
    @SerializedName(value="accepted_prediction_tokens")
    private int acceptedPredictionTokens;
    @SerializedName(value="rejected_prediction_tokens")
    private int rejectedPredictionTokens;

    public int getReasoningTokens() {
        return this.reasoningTokens;
    }

    public int getAcceptedPredictionTokens() {
        return this.acceptedPredictionTokens;
    }

    public int getRejectedPredictionTokens() {
        return this.rejectedPredictionTokens;
    }
}

