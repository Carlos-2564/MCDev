/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.fishaudio.request;

public enum Mp3BitRate {
    LOW(64),
    MEDIUM(128),
    HIGH(192);

    private final int bitRate;

    private Mp3BitRate(int bitRate) {
        this.bitRate = bitRate;
    }

    public int getBitRate() {
        return this.bitRate;
    }
}

