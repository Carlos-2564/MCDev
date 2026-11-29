/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamAudioVisualData;

public class OggStreamVideoData
extends OggStreamAudioVisualData {
    public OggStreamVideoData(OggPacket pkt) {
        super(pkt);
    }

    public OggStreamVideoData(byte[] data) {
        super(data);
    }
}

