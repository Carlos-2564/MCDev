/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.concentus;

import com.github.tartaricacid.touhoulittlemaid.libs.concentus.Inlines;

class RegularizeCorrelations {
    RegularizeCorrelations() {
    }

    static void silk_regularize_correlations(int[] XX, int XX_ptr, int[] xx, int xx_ptr, int noise, int D) {
        for (int i = 0; i < D; ++i) {
            Inlines.MatrixSet(XX, XX_ptr, i, i, D, Inlines.silk_ADD32(Inlines.MatrixGet(XX, XX_ptr, i, i, D), noise));
        }
        int n = xx_ptr;
        xx[n] = xx[n] + noise;
    }
}

