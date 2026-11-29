/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 */
package com.github.tartaricacid.touhoulittlemaid.util;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.util.ItemsUtil;
import java.util.function.Predicate;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;

public final class TaskEquipUtil {
    private TaskEquipUtil() {
    }

    public static boolean tryEquipFromBackpack(EntityMaid maid, Predicate<ItemStack> predicate) {
        if (predicate.test(maid.getMainHandItem())) {
            return true;
        }
        CombinedInvWrapper backpack = maid.getAvailableBackpackInv();
        int slot = ItemsUtil.findStackSlot((IItemHandler)backpack, predicate);
        if (slot >= 0) {
            int count = backpack.getStackInSlot(slot).getCount();
            ItemStack output = backpack.extractItem(slot, count, false);
            if (!maid.getMainHandItem().isEmpty()) {
                ItemStack mainhand = maid.getMainHandItem();
                backpack.setStackInSlot(slot, mainhand);
            }
            maid.setItemInHand(InteractionHand.MAIN_HAND, output);
            return true;
        }
        return false;
    }

    public static boolean putMainHandBack(EntityMaid maid) {
        if (maid.getMainHandItem().isEmpty()) {
            return false;
        }
        CombinedInvWrapper backpack = maid.getAvailableBackpackInv();
        ItemStack mainHandItem = maid.getMainHandItem();
        for (int i = 0; i < backpack.getSlots(); ++i) {
            ItemStack stackInSlot = backpack.getStackInSlot(i);
            if (!stackInSlot.isEmpty()) continue;
            backpack.setStackInSlot(i, mainHandItem);
            maid.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
            return true;
        }
        return false;
    }
}

