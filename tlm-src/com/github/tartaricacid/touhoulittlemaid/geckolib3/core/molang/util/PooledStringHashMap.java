/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ReferenceOpenHashMap
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.util;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.util.StringPool;
import it.unimi.dsi.fastutil.ints.Int2ReferenceOpenHashMap;

public class PooledStringHashMap<V>
extends Int2ReferenceOpenHashMap<V> {
    public PooledStringHashMap() {
    }

    public PooledStringHashMap(int initialCapacity) {
        super(initialCapacity);
    }

    public PooledStringHashMap(Int2ReferenceOpenHashMap<V> m) {
        super(m);
    }

    public V get(String key) {
        int intKey = StringPool.getName(key);
        if (intKey == Integer.MIN_VALUE) {
            return null;
        }
        return (V)super.get(intKey);
    }

    public void put(String key, V value) {
        super.put(StringPool.computeIfAbsent(key), value);
    }
}

