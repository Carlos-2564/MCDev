/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamAudioData;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis.VorbisPacket;

public class VorbisAudioData
extends OggStreamAudioData
implements VorbisPacket {
    public VorbisAudioData(OggPacket pkt) {
        super(pkt);
    }

    public VorbisAudioData(byte[] data) {
        super(data);
    }

    public int getHeaderSize() {
        return 0;
    }

    public void populateMetadataHeader(byte[] b, int dataLength) {
        throw new IllegalStateException("Audio Data packets don't have Metadata Headers");
    }
}

