/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamAudioVisualData;

public class OggStreamAudioData
extends OggStreamAudioVisualData {
    public OggStreamAudioData(OggPacket pkt) {
        super(pkt);
    }

    public OggStreamAudioData(byte[] data) {
        super(data);
    }
}

