/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.tiviacz.travelersbackpack.items.TravelersBackpackItem
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.compat.tbackpack;

import com.tiviacz.travelersbackpack.items.TravelersBackpackItem;
import net.minecraft.world.item.ItemStack;

public class TBackpackCompatInner {
    public static boolean isBackpack(ItemStack stack) {
        return stack.m_41720_() instanceof TravelersBackpackItem;
    }
}

