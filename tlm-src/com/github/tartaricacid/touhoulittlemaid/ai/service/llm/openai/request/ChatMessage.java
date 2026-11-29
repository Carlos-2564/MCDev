/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  javax.annotation.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.request;

import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.Role;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.ToolCall;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import javax.annotation.Nullable;

public class ChatMessage {
    @SerializedName(value="role")
    private String role;
    @SerializedName(value="content")
    private String content;
    @SerializedName(value="tool_calls")
    @Nullable
    private List<ToolCall> toolCalls = null;
    @SerializedName(value="tool_call_id")
    @Nullable
    private String toolCallId = null;

    private ChatMessage(String role, String content) {
        this.role = role;
        this.content = content;
    }

    public String getRole() {
        return this.role;
    }

    public String getContent() {
        return this.content;
    }

    public static ChatMessage systemChat(String content) {
        return new ChatMessage(Role.SYSTEM.getId(), content);
    }

    public static ChatMessage userChat(String content) {
        return new ChatMessage(Role.USER.getId(), content);
    }

    public static ChatMessage assistantChat(String content) {
        return new ChatMessage(Role.ASSISTANT.getId(), content);
    }

    public static ChatMessage developerChat(String content) {
        return new ChatMessage(Role.DEVELOPER.getId(), content);
    }

    public static ChatMessage assistantChat(String content, List<ToolCall> toolCalls) {
        ChatMessage chatMessage = new ChatMessage(Role.ASSISTANT.getId(), content);
        chatMessage.toolCalls = toolCalls;
        return chatMessage;
    }

    public static ChatMessage toolChat(String content, String toolCallId) {
        ChatMessage chatMessage = new ChatMessage(Role.TOOL.getId(), content);
        chatMessage.toolCallId = toolCallId;
        return chatMessage;
    }
}

