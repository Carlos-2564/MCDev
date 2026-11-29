/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.compat.extracontainer;

import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.ContainerRef;
import net.minecraft.world.item.ItemStack;

public interface BackpackProvider {
    public boolean isBackpack(ItemStack var1);

    public ContainerRef createSlotRef(String var1, int var2);
}

