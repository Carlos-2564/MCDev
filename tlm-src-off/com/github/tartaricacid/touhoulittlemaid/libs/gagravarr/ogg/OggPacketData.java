/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg;

public class OggPacketData {
    private byte[] data;

    protected OggPacketData(byte[] data) {
        this.data = data;
    }

    public byte[] getData() {
        return this.data;
    }
}

