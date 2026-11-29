/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.speex;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.IOUtils;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamPacket;

public interface SpeexPacket
extends OggStreamPacket {
    public static final String MAGIC_HEADER_STR = "Speex   ";
    public static final byte[] MAGIC_HEADER_BYTES = IOUtils.toUTF8Bytes("Speex   ");
}

