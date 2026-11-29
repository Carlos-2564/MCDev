/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.fishaudio.request;

import com.google.gson.annotations.SerializedName;

public class References {
    @SerializedName(value="audio")
    private byte[] audio;
    @SerializedName(value="text")
    private String text;

    public void setAudio(byte[] audio) {
        this.audio = audio;
    }

    public void setText(String text) {
        this.text = text;
    }
}

