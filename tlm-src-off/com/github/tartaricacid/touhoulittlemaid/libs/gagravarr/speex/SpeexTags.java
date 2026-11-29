/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.speex;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.audio.OggAudioTagsHeader;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.speex.SpeexPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis.VorbisStyleComments;
import java.io.OutputStream;

public class SpeexTags
extends VorbisStyleComments
implements SpeexPacket,
OggAudioTagsHeader {
    public SpeexTags(OggPacket packet) {
        super(packet, 0);
        if (packet.getSequenceNumber() != 1 && packet.getGranulePosition() != 0L) {
            throw new IllegalArgumentException("Invalid packet details, not Speex Tags");
        }
    }

    public SpeexTags() {
    }

    protected int getHeaderSize() {
        return 0;
    }

    protected boolean hasFramingBit() {
        return false;
    }

    protected void populateMetadataHeader(byte[] b, int dataLength) {
    }

    protected void populateMetadataFooter(OutputStream out) {
    }
}

