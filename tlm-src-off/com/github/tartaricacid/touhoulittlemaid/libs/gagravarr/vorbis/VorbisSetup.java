/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.HighLevelOggStreamPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.IOUtils;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.audio.OggAudioSetupHeader;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis.VorbisPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis.VorbisPacketFactory;

public class VorbisSetup
extends HighLevelOggStreamPacket
implements VorbisPacket,
OggAudioSetupHeader {
    public VorbisSetup(OggPacket pkt) {
        super(pkt);
    }

    public VorbisSetup() {
    }

    public int getHeaderSize() {
        return 7;
    }

    public void populateMetadataHeader(byte[] b, int dataLength) {
        VorbisPacketFactory.populateMetadataHeader(b, 5, dataLength);
    }

    public int getNumberOfCodebooks() {
        byte[] data = this.getData();
        int number = -1;
        if (data != null && data.length >= 10) {
            number = IOUtils.toInt(data[8]);
        }
        return number + 1;
    }
}

