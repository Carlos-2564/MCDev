/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.audio;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamAudioData;
import java.io.IOException;

public interface OggAudioStream {
    public OggStreamAudioData getNextAudioPacket() throws IOException;

    public void skipToGranule(long var1) throws IOException;
}

