/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap$Entry
 *  it.unimi.dsi.fastutil.ints.Int2ObjectRBTreeMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap
 *  it.unimi.dsi.fastutil.ints.IntBidirectionalIterator
 *  it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator
 *  javax.annotation.Nonnull
 *  javax.annotation.Nullable
 *  net.minecraft.core.NonNullList
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.items.ItemStackHandler
 *  org.jetbrains.annotations.ApiStatus$AvailableSince
 */
package com.github.tartaricacid.touhoulittlemaid.inventory.handler;

import com.github.tartaricacid.touhoulittlemaid.api.bauble.IMaidBauble;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.item.bauble.BaubleManager;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectRBTreeMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectSortedMap;
import it.unimi.dsi.fastutil.ints.IntBidirectionalIterator;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.stream.IntStream;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.ApiStatus;

public class BaubleItemHandler
extends ItemStackHandler {
    private final Int2ObjectSortedMap<IMaidBauble> baubles = new Int2ObjectRBTreeMap();
    private final Set<Item> baubleItemsCache = Sets.newHashSet();

    public BaubleItemHandler() {
        this(1);
    }

    public BaubleItemHandler(int size) {
        super(size);
    }

    public BaubleItemHandler(NonNullList<ItemStack> stacks) {
        super(stacks);
        IntStream.range(0, this.getSlots()).forEach(this::onContentsChanged);
    }

    private void setBaubleInSlot(int slot, @Nullable IMaidBauble bauble) {
        this.validateSlotIndex(slot);
        if (bauble == null) {
            this.baubles.remove(slot);
        } else {
            this.baubles.put(slot, (Object)bauble);
        }
    }

    @Nullable
    public IMaidBauble getBaubleInSlot(int slot) {
        ItemStack stack = this.getStackInSlot(slot);
        if (stack.m_41619_()) {
            return null;
        }
        return (IMaidBauble)this.baubles.get(slot);
    }

    protected void onContentsChanged(int slot) {
        this.updateBaubles(slot);
        this.updateBaublesCache();
    }

    protected void updateBaubles(int slot) {
        ItemStack stack = this.getStackInSlot(slot);
        if (stack.m_41619_()) {
            this.setBaubleInSlot(slot, null);
        } else {
            this.setBaubleInSlot(slot, BaubleManager.getBauble(stack));
        }
    }

    protected void updateBaublesCache() {
        this.baubleItemsCache.clear();
        IntBidirectionalIterator intBidirectionalIterator = this.baubles.keySet().iterator();
        while (intBidirectionalIterator.hasNext()) {
            int baubleSlot = (Integer)intBidirectionalIterator.next();
            ItemStack stack = this.getStackInSlot(baubleSlot);
            if (stack.m_41619_()) continue;
            this.baubleItemsCache.add(stack.m_41720_());
        }
    }

    public boolean isItemValid(int slot, @Nonnull ItemStack stack) {
        return BaubleManager.getBauble(stack) != null;
    }

    @Nonnull
    public ItemStack insertItem(int slot, @Nonnull ItemStack stack, boolean simulate) {
        if (this.isItemValid(slot, stack)) {
            return super.insertItem(slot, stack, simulate);
        }
        return stack;
    }

    protected void onLoad() {
        IntStream.range(0, this.getSlots()).forEach(this::updateBaubles);
        this.updateBaublesCache();
    }

    public boolean fireEvent(BiPredicate<IMaidBauble, ItemStack> function) {
        ObjectBidirectionalIterator iterator = this.baubles.int2ObjectEntrySet().iterator();
        while (iterator.hasNext()) {
            Int2ObjectMap.Entry entry = (Int2ObjectMap.Entry)iterator.next();
            int slot = entry.getIntKey();
            IMaidBauble bauble = (IMaidBauble)entry.getValue();
            ItemStack stack = this.getStackInSlot(slot);
            if (stack.m_41619_()) {
                iterator.remove();
                continue;
            }
            if (!function.test(bauble, stack)) continue;
            return true;
        }
        return false;
    }

    public int getBaubleSlot(IMaidBauble bauble) {
        for (Int2ObjectMap.Entry entry : this.baubles.int2ObjectEntrySet()) {
            if (entry.getValue() != bauble) continue;
            return entry.getIntKey();
        }
        return -1;
    }

    @ApiStatus.AvailableSince(value="1.4.3")
    public boolean containsItem(Item item) {
        return this.baubleItemsCache.contains(item);
    }

    @ApiStatus.AvailableSince(value="1.4.7")
    public void clearAll() {
        this.stacks.clear();
        this.baubles.clear();
        this.baubleItemsCache.clear();
    }

    @ApiStatus.AvailableSince(value="1.4.7")
    public Int2ObjectSortedMap<ItemStack> getSyncClientBauble(EntityMaid maid) {
        Int2ObjectRBTreeMap sync = new Int2ObjectRBTreeMap();
        for (Int2ObjectMap.Entry entry : this.baubles.int2ObjectEntrySet()) {
            int index = entry.getIntKey();
            ItemStack stack = this.getStackInSlot(index);
            if (!((IMaidBauble)entry.getValue()).syncClient(maid, stack)) continue;
            sync.put(index, (Object)stack);
        }
        return sync;
    }
}

