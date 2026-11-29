/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap
 *  net.minecraft.network.FriendlyByteBuf
 */
package com.github.tartaricacid.touhoulittlemaid.util;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.network.FriendlyByteBuf;

public final class ByteBufUtils {
    public static void writeStringSet(Set<String> set, FriendlyByteBuf buf) {
        buf.writeVarInt(set.size());
        for (String s : set) {
            buf.writeUtf(s);
        }
    }

    public static Set<String> readStringSet(FriendlyByteBuf buf) {
        int size = buf.readVarInt();
        HashSet set = Sets.newHashSet();
        for (int i = 0; i < size; ++i) {
            set.add(buf.readUtf());
        }
        return set;
    }

    public static void writeStringList(List<String> list, FriendlyByteBuf buf) {
        buf.writeVarInt(list.size());
        for (String s : list) {
            buf.writeUtf(s);
        }
    }

    public static List<String> readStringList(FriendlyByteBuf buf) {
        int size = buf.readVarInt();
        ArrayList list = Lists.newArrayList();
        for (int i = 0; i < size; ++i) {
            list.add(buf.readUtf());
        }
        return list;
    }

    public static void writeObject2FloatOpenHashMap(Object2FloatOpenHashMap<String> map, FriendlyByteBuf buf) {
        buf.writeVarInt(map.size());
        map.forEach((key, value) -> {
            buf.writeUtf(key);
            buf.writeFloat(value.floatValue());
        });
    }

    public static Object2FloatOpenHashMap<String> readObject2FloatOpenHashMap(FriendlyByteBuf buf) {
        int size = buf.readVarInt();
        Object2FloatOpenHashMap map = new Object2FloatOpenHashMap();
        for (int i = 0; i < size; ++i) {
            map.put((Object)buf.readUtf(), buf.readFloat());
        }
        return map;
    }
}

