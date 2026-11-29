/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.javazoom.spi.mpeg.sampled.file.tag;

import com.github.tartaricacid.touhoulittlemaid.libs.javazoom.spi.mpeg.sampled.file.tag.MP3Tag;
import com.github.tartaricacid.touhoulittlemaid.libs.javazoom.spi.mpeg.sampled.file.tag.StringableTag;

public class IcyTag
extends MP3Tag
implements StringableTag {
    public IcyTag(String name, String stringValue) {
        super(name, stringValue);
    }

    public String getValueAsString() {
        return (String)this.getValue();
    }
}

