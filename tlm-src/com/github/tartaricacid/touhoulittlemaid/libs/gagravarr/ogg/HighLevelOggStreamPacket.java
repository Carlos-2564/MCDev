/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamPacket;

public abstract class HighLevelOggStreamPacket
implements OggStreamPacket {
    private OggPacket oggPacket;
    private byte[] data;

    protected HighLevelOggStreamPacket(OggPacket oggPacket) {
        this.oggPacket = oggPacket;
    }

    protected HighLevelOggStreamPacket() {
        this.oggPacket = null;
    }

    protected OggPacket getOggPacket() {
        return this.oggPacket;
    }

    public byte[] getData() {
        if (this.data != null) {
            return this.data;
        }
        if (this.oggPacket != null) {
            return this.oggPacket.getData();
        }
        return null;
    }

    public void setData(byte[] data) {
        this.data = data;
    }

    public int getOggOverheadSize() {
        if (this.oggPacket != null) {
            return this.oggPacket.getOverheadBytes();
        }
        return 0;
    }

    public OggPacket write() {
        this.oggPacket = new OggPacket(this.getData());
        return this.oggPacket;
    }
}

