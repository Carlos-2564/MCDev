/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.response;

import org.apache.commons.lang3.StringUtils;

public class ResponseChat {
    public String chatText;
    public String ttsText;

    public ResponseChat(String input) {
        String[] split = input.trim().split("---", 2);
        this.chatText = split[0].replaceAll("---", "").trim();
        String string = this.ttsText = split.length > 1 ? split[1].replaceAll("---", "").trim() : this.chatText;
        if (StringUtils.isBlank((CharSequence)this.ttsText)) {
            this.ttsText = this.chatText;
        }
    }

    public ResponseChat(String chatText, String ttsText) {
        this.chatText = chatText;
        this.ttsText = ttsText;
    }

    public String getChatText() {
        return this.chatText;
    }

    public String getTtsText() {
        return this.ttsText;
    }

    public String toString() {
        return "%s---%s".formatted(this.chatText, this.ttsText);
    }
}

