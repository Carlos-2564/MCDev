/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.javazoom.jl.decoder;

import com.github.tartaricacid.touhoulittlemaid.libs.javazoom.jl.decoder.DecoderErrors;
import com.github.tartaricacid.touhoulittlemaid.libs.javazoom.jl.decoder.JavaLayerException;

public class DecoderException
extends JavaLayerException
implements DecoderErrors {
    private int errorcode = 512;

    public DecoderException(String msg, Throwable t) {
        super(msg, t);
    }

    public DecoderException(int errorcode, Throwable t) {
        this(DecoderException.getErrorString(errorcode), t);
        this.errorcode = errorcode;
    }

    public int getErrorCode() {
        return this.errorcode;
    }

    public static String getErrorString(int errorcode) {
        return "Decoder errorcode " + Integer.toHexString(errorcode);
    }
}

