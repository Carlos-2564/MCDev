/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.theora;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamVideoData;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.theora.TheoraPacket;

public class TheoraVideoData
extends OggStreamVideoData
implements TheoraPacket {
    public TheoraVideoData(OggPacket pkt) {
        super(pkt);
    }

    public TheoraVideoData(byte[] data) {
        super(data);
    }
}

