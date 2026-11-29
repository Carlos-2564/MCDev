/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.minimax.request;

import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.minimax.request.VoiceSetting;
import com.google.gson.annotations.SerializedName;

public class TTSMiniMaxRequest {
    @SerializedName(value="model")
    private String siteModel = "";
    @SerializedName(value="text")
    private String text = "";
    @SerializedName(value="voice_setting")
    private VoiceSetting voiceSetting = null;

    public static TTSMiniMaxRequest create() {
        return new TTSMiniMaxRequest();
    }

    private TTSMiniMaxRequest() {
    }

    public TTSMiniMaxRequest setText(String text) {
        this.text = text;
        return this;
    }

    public TTSMiniMaxRequest setSiteModel(String siteModel) {
        this.siteModel = siteModel;
        return this;
    }

    public TTSMiniMaxRequest setVoiceId(String voiceId) {
        this.voiceSetting = new VoiceSetting(voiceId);
        return this;
    }
}

