/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.api.entity.data;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;

public interface TaskDataKey<T> {
    public ResourceLocation getKey();

    public CompoundTag writeSaveData(T var1);

    public T readSaveData(CompoundTag var1);

    default public CompoundTag writeSyncData(T data) {
        return this.writeSaveData(data);
    }

    default public T readSyncData(CompoundTag compound) {
        return this.readSaveData(compound);
    }
}

