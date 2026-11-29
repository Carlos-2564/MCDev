/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.molang.lexer;

final class Characters {
    private Characters() {
    }

    public static boolean isDigit(int c) {
        return Character.isDigit(c);
    }

    public static boolean isValidForWordStart(int c) {
        return 97 <= c && c <= 122 || 65 <= c && c <= 90 || c == 95;
    }

    public static boolean isValidForWordContinuation(int c) {
        return Characters.isValidForWordStart(c) || Characters.isDigit(c);
    }
}

