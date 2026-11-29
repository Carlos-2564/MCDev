/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.audio;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamIdentifier;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.audio.OggAudioInfoHeader;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.audio.OggAudioSetupHeader;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.audio.OggAudioTagsHeader;

public interface OggAudioHeaders {
    public int getSid();

    public OggStreamIdentifier.OggStreamType getType();

    public OggAudioInfoHeader getInfo();

    public OggAudioTagsHeader getTags();

    public OggAudioSetupHeader getSetup();
}

