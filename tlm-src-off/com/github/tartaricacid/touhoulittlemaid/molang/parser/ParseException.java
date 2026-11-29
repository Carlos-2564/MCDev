/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.molang.parser;

import com.github.tartaricacid.touhoulittlemaid.molang.lexer.Cursor;
import java.io.IOException;

public class ParseException
extends IOException {
    private final Cursor cursor;

    public ParseException(Cursor cursor) {
        this.cursor = cursor;
    }

    public ParseException(String message, Cursor cursor) {
        super(ParseException.appendCursor(message, cursor));
        this.cursor = cursor;
    }

    public ParseException(Throwable cause, Cursor cursor) {
        super(cause);
        this.cursor = cursor;
    }

    public ParseException(String message, Throwable cause, Cursor cursor) {
        super(ParseException.appendCursor(message, cursor), cause);
        this.cursor = cursor;
    }

    public Cursor cursor() {
        return this.cursor;
    }

    private static String appendCursor(String message, Cursor cursor) {
        if (cursor == null) {
            return message;
        }
        return message + "\n  at " + cursor.toString();
    }
}

