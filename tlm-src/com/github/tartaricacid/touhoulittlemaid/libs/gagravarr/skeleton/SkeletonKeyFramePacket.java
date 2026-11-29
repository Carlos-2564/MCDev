/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.skeleton;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggPacket;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamAudioData;
import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.skeleton.SkeletonPacket;

public class SkeletonKeyFramePacket
extends OggStreamAudioData
implements SkeletonPacket {
    public SkeletonKeyFramePacket(OggPacket pkt) {
        super(pkt);
    }

    public SkeletonKeyFramePacket(byte[] data) {
        super(data);
    }
}

