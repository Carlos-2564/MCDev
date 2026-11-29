/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 *  net.p3pp3rf1y.sophisticatedbackpacks.backpack.BackpackItem
 */
package com.github.tartaricacid.touhoulittlemaid.compat.sbackpack;

import net.minecraft.world.item.ItemStack;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.BackpackItem;

public class SBackpackCompatInner {
    static boolean isBackpack(ItemStack stack) {
        return stack.m_41720_() instanceof BackpackItem;
    }
}

