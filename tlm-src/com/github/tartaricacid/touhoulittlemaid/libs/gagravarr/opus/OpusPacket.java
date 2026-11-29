/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.opus;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.IOUtils;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamPacket;

public interface OpusPacket
extends OggStreamPacket {
    public static final String MAGIC_HEADER_STR = "OpusHead";
    public static final String MAGIC_TAGS_STR = "OpusTags";
    public static final byte[] MAGIC_HEADER_BYTES = IOUtils.toUTF8Bytes("OpusHead");
    public static final byte[] MAGIC_TAGS_BYTES = IOUtils.toUTF8Bytes("OpusTags");
}

