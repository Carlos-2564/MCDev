/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response;

import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.ToolCall;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public class Message {
    @SerializedName(value="role")
    private String role;
    @SerializedName(value="content")
    private String content;
    @SerializedName(value="tool_calls")
    private List<ToolCall> toolCalls;

    public String getRole() {
        return this.role;
    }

    @Nullable
    public String getContent() {
        if (this.content != null && this.content.startsWith("<think>")) {
            return this.content.replaceAll("<think>[\\s\\S]*?</think>", "").trim();
        }
        return this.content;
    }

    public boolean hasToolCall() {
        return this.toolCalls != null && !this.toolCalls.isEmpty();
    }

    public List<ToolCall> getToolCalls() {
        return this.toolCalls;
    }
}

