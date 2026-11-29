/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.molang.runtime.binding;

public interface ObjectBinding {
    public static final ObjectBinding EMPTY = name -> null;

    public Object getProperty(String var1);
}

