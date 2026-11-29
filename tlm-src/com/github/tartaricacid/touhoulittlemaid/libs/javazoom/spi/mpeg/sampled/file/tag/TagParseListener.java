/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.javazoom.spi.mpeg.sampled.file.tag;

import com.github.tartaricacid.touhoulittlemaid.libs.javazoom.spi.mpeg.sampled.file.tag.TagParseEvent;
import java.util.EventListener;

public interface TagParseListener
extends EventListener {
    public void tagParsed(TagParseEvent var1);
}

