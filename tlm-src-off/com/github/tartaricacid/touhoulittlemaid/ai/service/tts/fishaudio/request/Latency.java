/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.fishaudio.request;

public enum Latency {
    NORMAL("normal"),
    BALANCED("balanced");

    private final String id;

    private Latency(String id) {
        this.id = id;
    }

    public String getId() {
        return this.id;
    }
}

