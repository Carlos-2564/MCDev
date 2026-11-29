/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.audio;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.ogg.OggStreamPacket;
import java.util.List;
import java.util.Map;

/*
 * This class specifies class file version 49.0 but uses Java 6 signatures.  Assumed Java 6.
 */
public interface OggAudioTagsHeader
extends OggStreamPacket {
    public String getVendor();

    public String getArtist();

    public String getAlbum();

    public String getTitle();

    public String getGenre();

    public String getTrackNumber();

    public int getTrackNumberNumeric();

    public String getDate();

    public List<String> getComments(String var1);

    public Map<String, List<String>> getAllComments();
}

