/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.summary;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.LLMCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.MaidAIChatManager;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.summary.HistorySummaryManager;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.response.ResponseChat;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMMessage;
import java.net.http.HttpRequest;
import java.util.List;
import javax.annotation.Nullable;
import org.apache.commons.lang3.StringUtils;

public class HistorySummaryCallback
extends LLMCallback {
    private final HistorySummaryManager summaryManager;
    private final List<LLMMessage> snapshot;
    @Nullable
    private final Runnable afterSummary;

    public HistorySummaryCallback(MaidAIChatManager manager, List<LLMMessage> messages, List<LLMMessage> snapshot, @Nullable Runnable afterSummary) {
        super(manager, messages, true);
        this.summaryManager = manager.getHistorySummaryManager();
        this.snapshot = snapshot;
        this.afterSummary = afterSummary;
        this.needAddTools = false;
    }

    @Override
    public boolean shouldCacheTokenUsage() {
        return false;
    }

    @Override
    public void onFailure(@Nullable HttpRequest request, Throwable throwable, int errorCode) {
        this.chatManager.getHistorySummaryManager().stopHistorySummary();
        TouhouLittleMaid.LOGGER.error("Failed to compact maid AI history summary, error code is {}, cause is {}", (Object)errorCode, (Object)throwable.getMessage());
        this.runAfterSummary();
    }

    @Override
    public void onSuccess(ResponseChat response) {
        String summary = response.getChatText();
        if (StringUtils.isBlank((CharSequence)summary)) {
            this.summaryManager.stopHistorySummary();
            this.runAfterSummary();
            return;
        }
        this.summaryManager.completeHistorySummary(summary, this.snapshot);
        this.runAfterSummary();
    }

    private void runAfterSummary() {
        if (this.afterSummary != null) {
            this.runOnServerThread(this.afterSummary);
        }
    }
}

