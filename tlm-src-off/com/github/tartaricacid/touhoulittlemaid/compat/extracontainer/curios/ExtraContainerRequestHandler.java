/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.ItemHandlerHelper
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 */
package com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.curios;

import com.github.tartaricacid.touhoulittlemaid.api.event.MaidRequestItemEvent;
import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.ContainerRef;
import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.MaidContainerCache;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;

public class ExtraContainerRequestHandler {
    @SubscribeEvent
    public void onMaidRequestItem(MaidRequestItemEvent event) {
        EntityMaid maid = event.getMaid();
        Predicate<ItemStack> filter = event.getItemFilter();
        int maxCount = event.getMaxCount();
        List<ContainerRef> containers = MaidContainerCache.getContainers(maid);
        if (containers.size() <= 1) {
            return;
        }
        for (int i = 1; i < containers.size(); ++i) {
            ContainerRef ref = containers.get(i);
            ItemStack extracted = ref.extract(maid, filter, maxCount);
            if (extracted.isEmpty()) continue;
            ItemStack remaining = this.transferToMaidInv(maid, extracted);
            if (remaining.getCount() == extracted.getCount() && this.transferToBackpack(maid, containers)) {
                remaining = this.transferToMaidInv(maid, extracted);
            }
            if (remaining.getCount() < extracted.getCount()) {
                int insertedCount = extracted.getCount() - remaining.getCount();
                ItemStack result = extracted.copyWithCount(insertedCount);
                if (!remaining.isEmpty()) {
                    ref.insert(maid, remaining, false);
                }
                event.setRequestedItem(result);
                event.setCanceled(true);
                return;
            }
            ref.insert(maid, extracted, false);
        }
    }

    private ItemStack transferToMaidInv(EntityMaid maid, ItemStack stack) {
        CombinedInvWrapper inv = maid.getAvailableInv(false);
        return ItemHandlerHelper.insertItemStacked((IItemHandler)inv, (ItemStack)stack, (boolean)false);
    }

    private boolean transferToBackpack(EntityMaid maid, List<ContainerRef> containers) {
        ContainerRef ref;
        int i;
        CombinedInvWrapper inv = maid.getAvailableBackpackInv();
        int targetSlot = -1;
        ItemStack targetStack = ItemStack.EMPTY;
        for (int i2 = inv.getSlots() - 1; i2 >= 0; --i2) {
            ItemStack stack;
            if (i2 == 5 || (stack = inv.getStackInSlot(i2)).isEmpty()) continue;
            targetSlot = i2;
            targetStack = stack;
            break;
        }
        if (targetSlot < 0 || targetStack.isEmpty()) {
            return false;
        }
        ItemStack remaining = targetStack.copy();
        int slotToEmpty = targetSlot;
        ItemStack originStack = targetStack;
        for (i = 1; !(i >= containers.size() || (ref = containers.get(i)).containing(maid, remaining) && (remaining = ref.insert(maid, remaining, false)).isEmpty()); ++i) {
        }
        if (!remaining.isEmpty()) {
            for (i = 1; i < containers.size() && !(remaining = (ref = containers.get(i)).insert(maid, remaining, false)).isEmpty(); ++i) {
            }
        }
        if (remaining.getCount() < originStack.getCount()) {
            if (remaining.isEmpty()) {
                inv.extractItem(slotToEmpty, originStack.getCount(), false);
            } else {
                inv.extractItem(slotToEmpty, originStack.getCount() - remaining.getCount(), false);
            }
            ItemStack stack = inv.getStackInSlot(slotToEmpty);
            return stack.isEmpty() || stack.getCount() < stack.getMaxStackSize();
        }
        return false;
    }
}

