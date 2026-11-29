/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.stt.siliconflow;

import com.google.gson.annotations.SerializedName;

public class Message {
    @SerializedName(value="text")
    private String text;

    public String getText() {
        return this.text;
    }
}

