/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts;

public enum Format {
    WAV("wav"),
    PCM("pcm"),
    MP3("mp3"),
    OPUS("opus");

    private final String id;

    private Format(String id) {
        this.id = id;
    }

    public String getId() {
        return this.id;
    }
}

