/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.ListTag
 *  net.minecraft.nbt.NbtUtils
 */
package com.github.tartaricacid.touhoulittlemaid.util;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;

public final class PosListData {
    private final List<BlockPos> data = Lists.newArrayList();

    public ListTag serialize() {
        ListTag nbt = new ListTag();
        for (BlockPos pos : this.data) {
            nbt.add((Object)NbtUtils.writeBlockPos((BlockPos)pos));
        }
        return nbt;
    }

    public void deserialize(ListTag nbt) {
        this.data.clear();
        for (int i = 0; i < nbt.size(); ++i) {
            this.data.add(NbtUtils.readBlockPos((CompoundTag)nbt.getCompound(i)));
        }
    }

    public List<BlockPos> getData() {
        return this.data;
    }

    public void add(BlockPos pos) {
        this.data.add(pos);
    }
}

