/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.theora;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.HighLevelOggStreamPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.theora.TheoraPacket;

public class TheoraSetup
extends HighLevelOggStreamPacket
implements TheoraPacket {
    public TheoraSetup() {
    }

    public TheoraSetup(OggPacket pkt) {
        super(pkt);
    }
}

