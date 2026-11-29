/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.HighLevelOggStreamPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;

public class OggStreamAudioVisualData
extends HighLevelOggStreamPacket {
    protected long granulePosition;

    public OggStreamAudioVisualData(OggPacket pkt) {
        super(pkt);
        this.granulePosition = pkt.getGranulePosition();
    }

    public OggStreamAudioVisualData(byte[] data) {
        this.setData(data);
        this.granulePosition = -1L;
    }

    public long getGranulePosition() {
        return this.granulePosition;
    }

    public void setGranulePosition(long granulePosition) {
        this.granulePosition = granulePosition;
    }
}

