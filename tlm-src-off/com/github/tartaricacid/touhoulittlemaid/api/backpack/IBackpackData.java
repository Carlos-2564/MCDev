/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.world.inventory.ContainerData
 */
package com.github.tartaricacid.touhoulittlemaid.api.backpack;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.inventory.ContainerData;

public interface IBackpackData {
    public ContainerData getDataAccess();

    public void load(CompoundTag var1, EntityMaid var2);

    public void save(CompoundTag var1, EntityMaid var2);

    public void serverTick(EntityMaid var1);
}

