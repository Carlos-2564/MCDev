/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  javax.annotation.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response;

import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.Choice;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.Message;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.Usage;
import com.google.gson.annotations.SerializedName;
import javax.annotation.Nullable;

public class ChatCompletionResponse {
    @SerializedName(value="id")
    private String id;
    @SerializedName(value="object")
    private String object;
    @SerializedName(value="created")
    private long created;
    @SerializedName(value="model")
    private String model;
    @SerializedName(value="system_fingerprint")
    private String systemFingerprint;
    @SerializedName(value="choices")
    private Choice[] choices;
    @SerializedName(value="service_tier")
    private String serviceTier;
    @SerializedName(value="usage")
    private Usage usage;

    @Nullable
    public Message getFirstChoice() {
        if (this.choices.length > 0) {
            Choice choice = this.choices[0];
            return choice.getMessage();
        }
        return null;
    }

    public String getId() {
        return this.id;
    }

    public String getObject() {
        return this.object;
    }

    public long getCreated() {
        return this.created;
    }

    public String getModel() {
        return this.model;
    }

    public String getSystemFingerprint() {
        return this.systemFingerprint;
    }

    public Choice[] getChoices() {
        return this.choices;
    }

    public String getServiceTier() {
        return this.serviceTier;
    }

    public Usage getUsage() {
        return this.usage;
    }
}

