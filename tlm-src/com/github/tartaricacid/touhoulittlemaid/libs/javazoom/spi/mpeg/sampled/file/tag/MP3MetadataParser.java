/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.javazoom.spi.mpeg.sampled.file.tag;

import com.github.tartaricacid.touhoulittlemaid.libs.javazoom.spi.mpeg.sampled.file.tag.MP3Tag;
import com.github.tartaricacid.touhoulittlemaid.libs.javazoom.spi.mpeg.sampled.file.tag.TagParseListener;

public interface MP3MetadataParser {
    public void addTagParseListener(TagParseListener var1);

    public void removeTagParseListener(TagParseListener var1);

    public MP3Tag[] getTags();
}

