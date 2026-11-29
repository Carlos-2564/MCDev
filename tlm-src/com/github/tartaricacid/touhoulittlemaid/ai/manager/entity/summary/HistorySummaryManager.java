/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.Util
 *  org.apache.commons.lang3.StringUtils
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.summary;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.MaidAIChatManager;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.summary.HistorySummaryCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.summary.HistorySummaryPrompts;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMMessage;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMSite;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.AIConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringJoiner;
import net.minecraft.Util;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public class HistorySummaryManager {
    private static final int SUMMARY_KEEP_RECENT_COUNT = 32;
    private final MaidAIChatManager chatManager;

    public HistorySummaryManager(MaidAIChatManager chatManager) {
        this.chatManager = chatManager;
    }

    public void appendSummaryMessage(List<LLMMessage> chatList) {
        if (this.chatManager.hasCompressedSummary()) {
            String message = HistorySummaryPrompts.formatSummarySystemMessage(this.chatManager);
            LLMMessage llmMessage = LLMMessage.systemChat(this.chatManager.getMaid(), message);
            chatList.add(llmMessage);
        }
    }

    public boolean completeHistorySummary(String summary, List<LLMMessage> snapshot) {
        if (!this.chatManager.historySummaryRunning) {
            return false;
        }
        String normalized = StringUtils.defaultString((String)summary).trim().replaceAll("\n{3,}", "\n\n");
        if (StringUtils.isBlank((CharSequence)normalized)) {
            this.stopHistorySummary();
            return false;
        }
        if (!this.matchesTailSnapshot(snapshot)) {
            this.stopHistorySummary();
            return false;
        }
        String abbreviate = StringUtils.abbreviate((String)normalized, (int)1600);
        this.chatManager.setCompressedSummary(abbreviate);
        for (int i = 0; i < snapshot.size(); ++i) {
            this.chatManager.getHistory().getDeque().pollLast();
        }
        this.stopHistorySummary();
        this.chatManager.setLastChatTokenUsage(0);
        return true;
    }

    public void stopHistorySummary() {
        this.chatManager.historySummaryRunning = false;
    }

    public boolean tryCompressBeforeChat(Runnable afterSummary) {
        if (this.chatManager.getLastChatTokenUsage() < AIConfig.getMaidHistoryCompressTokenLimit()) {
            return false;
        }
        return this.tryScheduleHistorySummary(afterSummary);
    }

    private boolean tryScheduleHistorySummary(Runnable afterSummary) {
        if (this.chatManager.historySummaryRunning) {
            return false;
        }
        int compressCount = this.getCompressibleMessageCount();
        if (compressCount < 4) {
            return false;
        }
        @Nullable LLMSite site = this.chatManager.getLLMSite();
        if (site == null || !site.enabled()) {
            return false;
        }
        String model = this.chatManager.getLLMModel();
        if (StringUtils.isBlank((CharSequence)model)) {
            return false;
        }
        List<LLMMessage> snapshot = this.snapshotOldestMessages(compressCount);
        if (snapshot.isEmpty()) {
            return false;
        }
        this.chatManager.historySummaryRunning = true;
        EntityMaid maid = this.chatManager.getMaid();
        List messages = (List)Util.m_137469_((Object)Lists.newArrayList(), msg -> {
            msg.add(LLMMessage.systemChat(maid, "You compress old in-game maid chat history into a continuity summary.\nMerge the existing summary with the older messages into one concise result.\nOutput plain text only, at most 12 short bullet lines.\nFocus on: long-term facts, player preferences, important outcomes, and unresolved topics.\nOmit greetings, small talk, and redundant details. Do not use markdown code fences.\n"));
            msg.add(LLMMessage.userChat(maid, this.buildSummaryRequest(snapshot)));
        });
        HistorySummaryCallback callback = new HistorySummaryCallback(this.chatManager, messages, snapshot, afterSummary);
        site.client().chat(callback);
        return true;
    }

    private String buildSummaryRequest(List<LLMMessage> snapshot) {
        String summary = this.chatManager.hasCompressedSummary() ? this.chatManager.getCompressedSummary() : "[NONE]";
        StringJoiner joiner = new StringJoiner("\n");
        for (LLMMessage message : snapshot) {
            joiner.add(HistorySummaryPrompts.buildSummaryEntry(message));
        }
        String body = joiner.length() > 0 ? joiner.toString() : "[NONE]";
        return HistorySummaryPrompts.buildSummaryRequest(summary, body);
    }

    private int getSummaryKeepRecentCount() {
        return 32;
    }

    private int getCompressibleMessageCount() {
        int triggerSize = this.getSummaryKeepRecentCount();
        int maxHistory = this.chatManager.getHistory().size();
        return Math.max(0, maxHistory - triggerSize);
    }

    private List<LLMMessage> snapshotOldestMessages(int count) {
        ArrayList result = Lists.newArrayList();
        Iterator<LLMMessage> iterator = this.chatManager.getHistory().getDeque().descendingIterator();
        while (iterator.hasNext() && result.size() < count) {
            result.add(iterator.next());
        }
        return result;
    }

    private boolean matchesTailSnapshot(List<LLMMessage> snapshot) {
        if (snapshot.isEmpty() || this.chatManager.getHistory().size() < snapshot.size()) {
            return false;
        }
        Iterator<LLMMessage> iterator = this.chatManager.getHistory().getDeque().descendingIterator();
        for (LLMMessage expected : snapshot) {
            if (!iterator.hasNext()) {
                return false;
            }
            LLMMessage current = iterator.next();
            if (expected.equals(current)) continue;
            return false;
        }
        return true;
    }
}

