/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.flac;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.flac.FlacFirstOggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.flac.FlacInfo;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.audio.OggAudioInfoHeader;

public class FlacOggInfo
extends FlacInfo
implements OggAudioInfoHeader {
    private FlacFirstOggPacket parent;

    public FlacOggInfo() {
    }

    public FlacOggInfo(byte[] data, int offset, FlacFirstOggPacket parent) {
        super(data, offset);
        this.parent = parent;
    }

    protected void setFlacFirstOggPacket(FlacFirstOggPacket parent) {
        this.parent = parent;
    }

    public String getVersionString() {
        return this.parent.getMajorVersion() + "." + this.parent.getMinorVersion();
    }

    public void setData(byte[] data) {
        throw new IllegalStateException("Not supported for FLAC");
    }

    public int getOggOverheadSize() {
        return this.parent.getOggOverheadSize();
    }

    public OggPacket write() {
        return this.parent.write();
    }
}

