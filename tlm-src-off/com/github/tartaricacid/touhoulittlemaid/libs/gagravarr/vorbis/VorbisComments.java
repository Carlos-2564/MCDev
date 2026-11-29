/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.audio.OggAudioTagsHeader;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis.VorbisPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis.VorbisPacketFactory;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis.VorbisStyleComments;
import java.io.IOException;
import java.io.OutputStream;

public class VorbisComments
extends VorbisStyleComments
implements VorbisPacket,
OggAudioTagsHeader {
    public VorbisComments(OggPacket pkt) {
        super(pkt, 7);
    }

    public VorbisComments() {
    }

    protected boolean hasFramingBit() {
        return true;
    }

    public int getHeaderSize() {
        return 7;
    }

    public void populateMetadataHeader(byte[] b, int dataLength) {
        VorbisPacketFactory.populateMetadataHeader(b, 3, dataLength);
    }

    public void populateMetadataFooter(OutputStream out) {
        try {
            out.write(1);
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

