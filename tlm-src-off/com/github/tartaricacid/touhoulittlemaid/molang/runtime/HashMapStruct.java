/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ReferenceMap$Entry
 */
package com.github.tartaricacid.touhoulittlemaid.molang.runtime;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.util.PooledStringHashMap;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.util.StringPool;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Struct;
import it.unimi.dsi.fastutil.ints.Int2ReferenceMap;

public class HashMapStruct
implements Struct {
    private final PooledStringHashMap<Object> properties;
    private final boolean isRightValue;

    public HashMapStruct() {
        this(false);
    }

    public HashMapStruct(boolean isRightValue) {
        this.properties = new PooledStringHashMap();
        this.isRightValue = isRightValue;
    }

    private HashMapStruct(PooledStringHashMap<Object> properties) {
        this.properties = properties;
        this.isRightValue = false;
    }

    @Override
    public Object getProperty(int name) {
        return this.properties.get(name);
    }

    @Override
    public void putProperty(int name, Object value) {
        this.properties.put(name, value);
    }

    @Override
    public Struct copy() {
        if (this.isRightValue) {
            return new HashMapStruct(this.properties);
        }
        return new HashMapStruct(new PooledStringHashMap<Object>(this.properties));
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("struct{");
        boolean first = true;
        for (Int2ReferenceMap.Entry entry : this.properties.int2ReferenceEntrySet()) {
            if (!first) {
                builder.append(", ");
            }
            first = false;
            builder.append(String.format("%s=%s", StringPool.getString(entry.getIntKey()), entry.getValue() == null ? "null" : entry.getValue().toString()));
        }
        builder.append("}");
        return builder.toString();
    }
}

