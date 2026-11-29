/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.skeleton;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.IOUtils;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamPacket;

public interface SkeletonPacket
extends OggStreamPacket {
    public static final String MAGIC_FISHEAD_STR = "fishead\u0000";
    public static final String MAGIC_FISBONE_STR = "fisbone\u0000";
    public static final byte[] MAGIC_FISHEAD_BYTES = IOUtils.toUTF8Bytes("fishead\u0000");
    public static final byte[] MAGIC_FISBONE_BYTES = IOUtils.toUTF8Bytes("fisbone\u0000");
}

