/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.molang.runtime.binding;

import org.jetbrains.annotations.Nullable;

public final class ValueConversions {
    public static boolean asBoolean(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return (Boolean)obj;
        }
        if (obj instanceof Number) {
            return ((Number)obj).floatValue() != 0.0f;
        }
        return true;
    }

    public static float asFloat(Object obj) {
        if (obj == null) {
            return 0.0f;
        }
        if (obj instanceof Number) {
            return ((Number)obj).floatValue();
        }
        if (obj instanceof Boolean) {
            return (Boolean)obj != false ? 1.0f : 0.0f;
        }
        return 1.0f;
    }

    public static int asInt(Object obj) {
        if (obj == null) {
            return 0;
        }
        if (obj instanceof Number) {
            return ((Number)obj).intValue();
        }
        if (obj instanceof Boolean) {
            return (Boolean)obj != false ? 1 : 0;
        }
        return 1;
    }

    public static double asDouble(@Nullable Object obj) {
        if (obj == null) {
            return 0.0;
        }
        if (obj instanceof Number) {
            return ((Number)obj).doubleValue();
        }
        if (obj instanceof Boolean) {
            return (Boolean)obj != false ? 1.0 : 0.0;
        }
        return 1.0;
    }

    public static String asString(@Nullable Object obj) {
        if (obj instanceof String) {
            return (String)obj;
        }
        return null;
    }
}

