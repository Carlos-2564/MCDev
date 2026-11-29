/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.flac;

import com.github.tartaricacid.touhoulittlemaid.libs.gagravarr.flac.FlacMetadataBlock;
import java.io.IOException;
import java.io.OutputStream;

public class FlacUnhandledMetadataBlock
extends FlacMetadataBlock {
    private byte[] data;

    public FlacUnhandledMetadataBlock(byte type, byte[] data) {
        super(type);
        this.data = data;
    }

    protected void write(OutputStream out) throws IOException {
        out.write(this.data);
    }
}

