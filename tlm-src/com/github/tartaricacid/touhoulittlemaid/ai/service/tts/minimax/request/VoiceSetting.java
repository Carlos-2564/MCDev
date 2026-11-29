/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.minimax.request;

import com.google.gson.annotations.SerializedName;

public class VoiceSetting {
    @SerializedName(value="voice_id")
    private String voiceId = "";

    public VoiceSetting(String voiceId) {
        this.voiceId = voiceId;
    }
}

