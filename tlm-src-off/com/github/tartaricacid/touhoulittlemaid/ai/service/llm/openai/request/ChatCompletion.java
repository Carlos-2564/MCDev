/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.request;

import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.Role;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.request.ChatMessage;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.request.ResponseFormat;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.request.Thinking;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.request.Tool;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.ToolCall;
import com.google.common.collect.Lists;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

public class ChatCompletion {
    @SerializedName(value="model")
    private String model = "";
    @SerializedName(value="messages")
    private List<ChatMessage> messages = Lists.newArrayList();
    @SerializedName(value="tools")
    private List<Tool> tools = null;
    @SerializedName(value="response_format")
    private ResponseFormat responseFormat = ResponseFormat.text();
    @SerializedName(value="thinking")
    private Thinking thinking = null;

    public static ChatCompletion create() {
        return new ChatCompletion();
    }

    public ChatCompletion model(String model) {
        this.model = model;
        return this;
    }

    public ChatCompletion systemChat(String message) {
        this.messages.add(ChatMessage.systemChat(message));
        return this;
    }

    public ChatCompletion userChat(String message) {
        this.messages.add(ChatMessage.userChat(message));
        return this;
    }

    public ChatCompletion assistantChat(String message) {
        this.messages.add(ChatMessage.assistantChat(message));
        return this;
    }

    public ChatCompletion assistantChat(String message, List<ToolCall> toolCalls) {
        this.messages.add(ChatMessage.assistantChat(message, toolCalls));
        return this;
    }

    public ChatCompletion toolChat(String message, String toolCallId) {
        this.messages.add(ChatMessage.toolChat(message, toolCallId));
        return this;
    }

    public ChatCompletion developerChat(String message) {
        this.messages.add(ChatMessage.developerChat(message));
        return this;
    }

    public ChatCompletion addTool(Tool tool) {
        if (this.tools == null) {
            this.tools = Lists.newArrayList();
        }
        this.tools.add(tool);
        return this;
    }

    public ChatCompletion disableThinking() {
        this.thinking = Thinking.disabled();
        return this;
    }

    public ChatCompletion mergeSystemMessages() {
        boolean continuous = true;
        ArrayList copy = Lists.newArrayList();
        for (ChatMessage msg : this.messages) {
            if (continuous && msg.getRole().equals(Role.SYSTEM.getId())) {
                if (copy.isEmpty()) {
                    copy.add(msg);
                    continue;
                }
                ChatMessage first = (ChatMessage)copy.get(0);
                first = ChatMessage.systemChat(first.getContent() + "\n" + msg.getContent());
                copy.set(0, first);
                continue;
            }
            continuous = false;
            copy.add(msg);
        }
        this.messages = copy;
        return this;
    }

    public ChatCompletion setResponseFormat(ResponseFormat responseFormat) {
        this.responseFormat = responseFormat;
        return this;
    }
}

