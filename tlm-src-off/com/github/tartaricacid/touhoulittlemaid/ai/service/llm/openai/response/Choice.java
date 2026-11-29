/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response;

import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.Message;
import com.google.gson.annotations.SerializedName;

public class Choice {
    @SerializedName(value="index")
    private int index;
    @SerializedName(value="message")
    private Message message;
    @SerializedName(value="finish_reason")
    private String finishReason;

    public int getIndex() {
        return this.index;
    }

    public Message getMessage() {
        return this.message;
    }

    public String getFinishReason() {
        return this.finishReason;
    }
}

