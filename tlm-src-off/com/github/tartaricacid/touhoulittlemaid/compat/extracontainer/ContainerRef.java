/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.compat.extracontainer;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.function.Predicate;
import net.minecraft.world.item.ItemStack;

public interface ContainerRef {
    public boolean containing(EntityMaid var1, ItemStack var2);

    public ItemStack insert(EntityMaid var1, ItemStack var2, boolean var3);

    public ItemStack extract(EntityMaid var1, Predicate<ItemStack> var2, int var3);
}

