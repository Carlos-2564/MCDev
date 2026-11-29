/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.concentus;

import com.github.tartaricacid.touhoulittlemaid.libs.concentus.FFTState;

class MDCTLookup {
    int n = 0;
    int maxshift = 0;
    FFTState[] kfft = new FFTState[4];
    short[] trig = null;

    MDCTLookup() {
    }
}

