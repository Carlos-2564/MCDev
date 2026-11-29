/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.audio;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamPacket;

public interface OggAudioInfoHeader
extends OggStreamPacket {
    public String getVersionString();

    public int getNumChannels();

    public int getSampleRate();

    public int getPreSkip();
}

