/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.fishaudio.request;

import com.google.gson.annotations.SerializedName;

public class Prosody {
    @SerializedName(value="number")
    private double number = 1.0;
    @SerializedName(value="volume")
    private double volume = 0.0;

    public Prosody setNumber(double number) {
        this.number = number;
        return this;
    }

    public Prosody setVolume(double volume) {
        this.volume = volume;
        return this;
    }
}

