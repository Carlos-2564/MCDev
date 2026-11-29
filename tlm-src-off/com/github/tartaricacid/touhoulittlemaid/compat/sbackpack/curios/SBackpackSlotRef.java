/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.common.util.LazyOptional
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.ItemHandlerHelper
 *  net.p3pp3rf1y.sophisticatedbackpacks.api.CapabilityBackpackWrapper
 *  net.p3pp3rf1y.sophisticatedcore.inventory.ITrackedContentsItemHandler
 */
package com.github.tartaricacid.touhoulittlemaid.compat.sbackpack.curios;

import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.curios.CuriosSlotRef;
import com.github.tartaricacid.touhoulittlemaid.compat.sbackpack.SBackpackCompat;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.p3pp3rf1y.sophisticatedbackpacks.api.CapabilityBackpackWrapper;
import net.p3pp3rf1y.sophisticatedcore.inventory.ITrackedContentsItemHandler;

public class SBackpackSlotRef
extends CuriosSlotRef {
    public SBackpackSlotRef(String slotType, int slotIndex) {
        super(slotType, slotIndex);
    }

    public ItemStack getBackpackStack(EntityMaid maid) {
        ItemStack stack = this.getCuriosStack(maid);
        if (SBackpackCompat.isBackpack(stack)) {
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
        LazyOptional capability = backpackStack.getCapability(CapabilityBackpackWrapper.getCapabilityInstance());
        return capability.map(wrapper -> {
            ITrackedContentsItemHandler inv = wrapper.getInventoryForUpgradeProcessing();
            Set trackedStacks = inv.getTrackedStacks();
            return trackedStacks.stream().anyMatch(key -> ItemStack.isSameItemSameTags((ItemStack)key.getStack(), (ItemStack)itemToCheck));
        }).orElse(false);
    }

    @Override
    public ItemStack insert(EntityMaid maid, ItemStack itemStack, boolean simulate) {
        ItemStack backpackStack = this.getBackpackStack(maid);
        if (backpackStack.isEmpty()) {
            return itemStack;
        }
        LazyOptional capability = backpackStack.getCapability(CapabilityBackpackWrapper.getCapabilityInstance());
        return capability.map(wrapper -> {
            ITrackedContentsItemHandler inv = wrapper.getInventoryForUpgradeProcessing();
            return ItemHandlerHelper.insertItemStacked((IItemHandler)inv, (ItemStack)itemStack, (boolean)simulate);
        }).orElse(itemStack);
    }

    @Override
    public ItemStack extract(EntityMaid maid, Predicate<ItemStack> filter, int maxCount) {
        ItemStack backpackStack = this.getBackpackStack(maid);
        if (backpackStack.isEmpty()) {
            return ItemStack.EMPTY;
        }
        Capability instance = CapabilityBackpackWrapper.getCapabilityInstance();
        LazyOptional capability = backpackStack.getCapability(instance);
        return capability.map(wrapper -> {
            ITrackedContentsItemHandler inv = wrapper.getInventoryForUpgradeProcessing();
            for (int slot = 0; slot < inv.getSlots(); ++slot) {
                ItemStack stackInSlot = inv.getStackInSlot(slot);
                if (stackInSlot.isEmpty() || !filter.test(stackInSlot)) continue;
                int itemMaxStack = stackInSlot.getMaxStackSize();
                int effectiveMaxCount = maxCount == -1 ? itemMaxStack : Math.min(maxCount, itemMaxStack);
                int extractCount = Math.min(effectiveMaxCount, stackInSlot.getCount());
                return inv.extractItem(slot, extractCount, false);
            }
            return ItemStack.EMPTY;
        }).orElse(ItemStack.EMPTY);
    }
}

