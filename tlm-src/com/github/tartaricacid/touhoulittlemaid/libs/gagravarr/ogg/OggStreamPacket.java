/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;

public interface OggStreamPacket {
    public byte[] getData();

    public void setData(byte[] var1);

    public int getOggOverheadSize();

    public OggPacket write();
}

