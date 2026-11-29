/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.eventbus.api.Event
 *  org.jetbrains.annotations.ApiStatus$AvailableSince
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.function.Predicate;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.Event;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.AvailableSince(value="1.5.1")
public class MaidRequestItemEvent
extends Event {
    private final EntityMaid maid;
    private final Predicate<ItemStack> itemFilter;
    private final int maxCount;
    private ItemStack requestedItem = ItemStack.f_41583_;

    public MaidRequestItemEvent(EntityMaid maid, Predicate<ItemStack> itemFilter, int maxCount) {
        this.maid = maid;
        this.itemFilter = itemFilter;
        this.maxCount = maxCount;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public Predicate<ItemStack> getItemFilter() {
        return this.itemFilter;
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public ItemStack getRequestedItem() {
        return this.requestedItem;
    }

    public void setRequestedItem(ItemStack requestedItem) {
        this.requestedItem = requestedItem;
    }

    public boolean hasRequestedItem() {
        return !this.requestedItem.m_41619_();
    }

    public boolean isCancelable() {
        return true;
    }
}

