/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.summary;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.MaidAIChatManager;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.UserPromptContexts;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.response.ResponseChat;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMMessage;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.Role;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;

public final class HistorySummaryPrompts {
    static final int MAX_SUMMARY_LENGTH = 1600;
    static final int MAX_SINGLE_LENGTH = 300;
    static final int MIN_MESSAGES_TO_COMPRESS = 4;
    static final String SUMMARY_SYSTEM_PROMPT = "You compress old in-game maid chat history into a continuity summary.\nMerge the existing summary with the older messages into one concise result.\nOutput plain text only, at most 12 short bullet lines.\nFocus on: long-term facts, player preferences, important outcomes, and unresolved topics.\nOmit greetings, small talk, and redundant details. Do not use markdown code fences.\n";

    private HistorySummaryPrompts() {
    }

    static String formatSummarySystemMessage(MaidAIChatManager manager) {
        return "## Compressed Conversation Summary\n%s\n".formatted(manager.getCompressedSummary());
    }

    static String buildSummaryRequest(String previousSummary, String historyBlock) {
        return "Existing summary:\n%s\n\nOlder messages to compress:\n%s\n".formatted(previousSummary, historyBlock);
    }

    public static String buildSummaryEntry(LLMMessage message) {
        Role role = message.role();
        String text = message.message();
        if (role == Role.USER) {
            text = UserPromptContexts.removeContext(text);
            return "[USER] %s".formatted(text);
        }
        if (role == Role.ASSISTANT) {
            if (StringUtils.isNotBlank((CharSequence)text)) {
                String chatText = new ResponseChat(text).getChatText();
                return "[ASSISTANT] %s".formatted(chatText);
            }
            if (message.toolCalls() != null && !message.toolCalls().isEmpty()) {
                String names = message.toolCalls().stream().map(tool -> tool.getFunction().getName()).collect(Collectors.joining(", "));
                return "[TOOL_CALL] %s".formatted(names);
            }
            return "";
        }
        String abbreviate = StringUtils.abbreviate((String)text, (int)300);
        if (role == Role.TOOL) {
            return "[TOOL_RESULT] %s".formatted(abbreviate);
        }
        return "[SYSTEM] %s".formatted(abbreviate);
    }
}

