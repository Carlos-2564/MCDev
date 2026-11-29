/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamReader;

public interface OggStreamListener {
    public OggStreamReader[] processNewStream(int var1, byte[] var2);

    public void processStreamEnd(int var1);
}

