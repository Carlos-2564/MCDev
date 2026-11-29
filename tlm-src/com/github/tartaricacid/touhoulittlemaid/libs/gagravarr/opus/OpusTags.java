/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.opus;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.IOUtils;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.audio.OggAudioTagsHeader;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.opus.OpusPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis.VorbisStyleComments;
import java.io.OutputStream;

public class OpusTags
extends VorbisStyleComments
implements OpusPacket,
OggAudioTagsHeader {
    public OpusTags(OggPacket packet) {
        super(packet, MAGIC_TAGS_BYTES.length);
        if (!IOUtils.byteRangeMatches(MAGIC_TAGS_BYTES, this.getData(), 0)) {
            throw new IllegalArgumentException("Invalid type, not a Opus Header");
        }
    }

    public OpusTags() {
    }

    protected int getHeaderSize() {
        return 8;
    }

    protected boolean hasFramingBit() {
        return false;
    }

    protected void populateMetadataHeader(byte[] b, int dataLength) {
        System.arraycopy(MAGIC_TAGS_BYTES, 0, b, 0, MAGIC_TAGS_BYTES.length);
    }

    protected void populateMetadataFooter(OutputStream out) {
    }
}

