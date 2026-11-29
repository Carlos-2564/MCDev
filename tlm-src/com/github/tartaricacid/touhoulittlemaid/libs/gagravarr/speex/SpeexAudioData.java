/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.speex;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamAudioData;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.speex.SpeexPacket;

public class SpeexAudioData
extends OggStreamAudioData
implements SpeexPacket {
    public SpeexAudioData(OggPacket pkt) {
        super(pkt);
    }

    public SpeexAudioData(byte[] data) {
        super(data);
    }
}

