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
            if (extracted.m_41619_()) continue;
            ItemStack remaining = this.transferToMaidInv(maid, extracted);
            if (remaining.m_41613_() == extracted.m_41613_() && this.transferToBackpack(maid, containers)) {
                remaining = this.transferToMaidInv(maid, extracted);
            }
            if (remaining.m_41613_() < extracted.m_41613_()) {
                int insertedCount = extracted.m_41613_() - remaining.m_41613_();
                ItemStack result = extracted.m_255036_(insertedCount);
                if (!remaining.m_41619_()) {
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
        ItemStack targetStack = ItemStack.f_41583_;
        for (int i2 = inv.getSlots() - 1; i2 >= 0; --i2) {
            ItemStack stack;
            if (i2 == 5 || (stack = inv.getStackInSlot(i2)).m_41619_()) continue;
            targetSlot = i2;
            targetStack = stack;
            break;
        }
        if (targetSlot < 0 || targetStack.m_41619_()) {
            return false;
        }
        ItemStack remaining = targetStack.m_41777_();
        int slotToEmpty = targetSlot;
        ItemStack originStack = targetStack;
        for (i = 1; !(i >= containers.size() || (ref = containers.get(i)).containing(maid, remaining) && (remaining = ref.insert(maid, remaining, false)).m_41619_()); ++i) {
        }
        if (!remaining.m_41619_()) {
            for (i = 1; i < containers.size() && !(remaining = (ref = containers.get(i)).insert(maid, remaining, false)).m_41619_(); ++i) {
            }
        }
        if (remaining.m_41613_() < originStack.m_41613_()) {
            if (remaining.m_41619_()) {
                inv.extractItem(slotToEmpty, originStack.m_41613_(), false);
            } else {
                inv.extractItem(slotToEmpty, originStack.m_41613_() - remaining.m_41613_(), false);
            }
            ItemStack stack = inv.getStackInSlot(slotToEmpty);
            return stack.m_41619_() || stack.m_41613_() < stack.m_41741_();
        }
        return false;
    }
}

