/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.theora;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.theora.TheoraPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.theora.TheoraPacketFactory;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis.VorbisStyleComments;
import java.io.OutputStream;

public class TheoraComments
extends VorbisStyleComments
implements TheoraPacket {
    public TheoraComments(OggPacket packet) {
        super(packet, 7);
        if (this.getData()[0] != -127) {
            throw new IllegalArgumentException("Invalid type, not a Theora Commetns");
        }
    }

    public TheoraComments() {
    }

    protected int getHeaderSize() {
        return 8;
    }

    protected boolean hasFramingBit() {
        return true;
    }

    protected void populateMetadataHeader(byte[] b, int dataLength) {
        TheoraPacketFactory.populateMetadataHeader(b, 129, dataLength);
    }

    protected void populateMetadataFooter(OutputStream out) {
    }
}

