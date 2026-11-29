/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.siliconflow;

import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.Format;
import com.google.gson.annotations.SerializedName;

public class TTSSiliconflowRequest {
    @SerializedName(value="model")
    private String model;
    @SerializedName(value="input")
    private String input;
    @SerializedName(value="voice")
    private String voice;
    @SerializedName(value="response_format")
    private String responseFormat = Format.OPUS.getId();
    @SerializedName(value="sample_rate")
    private int sampleRate = 48000;
    @SerializedName(value="stream")
    private boolean stream = false;
    @SerializedName(value="speed")
    private int speed = 1;
    @SerializedName(value="gain")
    private int gain = 0;

    public static TTSSiliconflowRequest create() {
        return new TTSSiliconflowRequest();
    }

    private TTSSiliconflowRequest() {
    }

    public TTSSiliconflowRequest setModel(String model) {
        this.model = model;
        return this;
    }

    public TTSSiliconflowRequest setInput(String input) {
        this.input = input;
        return this;
    }

    public TTSSiliconflowRequest setVoice(String voice) {
        this.voice = voice;
        return this;
    }
}

