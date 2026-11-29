/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.vorbis;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamPacket;

public interface VorbisPacket
extends OggStreamPacket {
    public static final int TYPE_INFO = 1;
    public static final int TYPE_COMMENTS = 3;
    public static final int TYPE_SETUP = 5;
    public static final int HEADER_LENGTH_METADATA = 7;
    public static final int HEADER_LENGTH_AUDIO = 0;

    public int getHeaderSize();

    public void populateMetadataHeader(byte[] var1, int var2);
}

