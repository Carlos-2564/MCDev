/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.molang.runtime;

public interface Struct {
    public Object getProperty(int var1);

    public void putProperty(int var1, Object var2);

    public Struct copy();
}

