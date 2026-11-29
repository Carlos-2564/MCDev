/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.common.capabilities.ForgeCapabilities
 *  net.minecraftforge.items.IItemHandler
 */
package com.github.tartaricacid.touhoulittlemaid.compat.tbackpack.curios;

import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.curios.CuriosSlotRef;
import com.github.tartaricacid.touhoulittlemaid.compat.tbackpack.TBackpackCompat;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.function.Predicate;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.items.IItemHandler;

public class TBackpackSlotRef
extends CuriosSlotRef {
    public TBackpackSlotRef(String slotType, int slotIndex) {
        super(slotType, slotIndex);
    }

    private ItemStack getBackpackStack(EntityMaid maid) {
        ItemStack stack = this.getCuriosStack(maid);
        if (TBackpackCompat.isBackpack(stack)) {
            return stack;
        }
        return ItemStack.EMPTY;
    }

    @Override
    public boolean containing(EntityMaid maid, ItemStack itemToCheck) {
        ItemStack backpackStack = this.getBackpackStack(maid);
        if (backpackStack.isEmpty()) {
            return false;
        }
        return backpackStack.getCapability(ForgeCapabilities.ITEM_HANDLER).map(handler -> {
            for (int i = 0; i < handler.getSlots(); ++i) {
                ItemStack stackInSlot = handler.getStackInSlot(i);
                if (stackInSlot.isEmpty() || !ItemStack.isSameItemSameTags((ItemStack)stackInSlot, (ItemStack)itemToCheck)) continue;
                return true;
            }
            return false;
        }).orElse(false);
    }

    @Override
    public ItemStack insert(EntityMaid maid, ItemStack itemStack, boolean simulate) {
        ItemStack backpackStack = this.getBackpackStack(maid);
        if (backpackStack.isEmpty()) {
            return itemStack;
        }
        return backpackStack.getCapability(ForgeCapabilities.ITEM_HANDLER).map(handler -> {
            ItemStack remaining = itemStack.copy();
            for (int i = 0; i < handler.getSlots(); ++i) {
                if (!(remaining = handler.insertItem(i, remaining, simulate)).isEmpty()) continue;
                return ItemStack.EMPTY;
            }
            return remaining;
        }).orElse(itemStack);
    }

    @Override
    public ItemStack extract(EntityMaid maid, Predicate<ItemStack> filter, int maxCount) {
        ItemStack backpackStack = this.getBackpackStack(maid);
        if (backpackStack.isEmpty()) {
            return ItemStack.EMPTY;
        }
        return backpackStack.getCapability(ForgeCapabilities.ITEM_HANDLER).map(handler -> TBackpackSlotRef.extractFromHandler(handler, filter, maxCount)).orElse(ItemStack.EMPTY);
    }

    private static ItemStack extractFromHandler(IItemHandler handler, Predicate<ItemStack> filter, int maxCount) {
        for (int slot = 0; slot < handler.getSlots(); ++slot) {
            ItemStack stackInSlot = handler.getStackInSlot(slot);
            if (stackInSlot.isEmpty() || !filter.test(stackInSlot)) continue;
            int itemMaxStack = stackInSlot.getMaxStackSize();
            int effectiveMaxCount = maxCount == -1 ? itemMaxStack : Math.min(maxCount, itemMaxStack);
            int extractCount = Math.min(effectiveMaxCount, stackInSlot.getCount());
            return handler.extractItem(slot, extractCount, false);
        }
        return ItemStack.EMPTY;
    }
}

