/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm;

public enum ChatType {
    AUTO_GEN_SETTING,
    HISTORY_SUMMARY,
    GROUNDED_ANSWER_PASS,
    NORMAL_CHAT;


    public static boolean notNeedContextAndTools(ChatType chatType) {
        return chatType == AUTO_GEN_SETTING || chatType == HISTORY_SUMMARY || chatType == GROUNDED_ANSWER_PASS;
    }
}

