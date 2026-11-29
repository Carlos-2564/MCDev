/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.EventPriority
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 */
package com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.curios;

import com.github.tartaricacid.touhoulittlemaid.api.event.MaidPickupEvent;
import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.ContainerRef;
import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.MaidContainerCache;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.Iterator;
import java.util.List;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class ExtraContainerPickupHandler {
    @SubscribeEvent(priority=EventPriority.HIGH)
    public void onMaidPickupPre(MaidPickupEvent.ItemResultPre event) {
        boolean simulate;
        ItemEntity itemEntity;
        EntityMaid maid = event.getMaid();
        if (!this.tryPickup(maid, itemEntity = event.getEntityItem(), simulate = event.isSimulate())) {
            return;
        }
        event.setCanPickup(true);
        event.setCanceled(true);
    }

    private boolean tryPickup(EntityMaid maid, ItemEntity itemEntity, boolean simulate) {
        ContainerRef container;
        if (maid.level.isClientSide || !itemEntity.isAlive() || itemEntity.hasPickUpDelay()) {
            return false;
        }
        ItemStack itemStack = itemEntity.getItem();
        if (!EntityMaid.canInsertItem(itemStack)) {
            return false;
        }
        int originCount = itemStack.getCount();
        List<ContainerRef> containers = MaidContainerCache.getContainers(maid);
        Iterator<ContainerRef> iterator = containers.iterator();
        while (!(!iterator.hasNext() || (container = iterator.next()).containing(maid, itemStack) && (itemStack = container.insert(maid, itemStack, simulate)).isEmpty())) {
        }
        if (!itemStack.isEmpty()) {
            iterator = containers.iterator();
            while (iterator.hasNext() && !(itemStack = (container = iterator.next()).insert(maid, itemStack, simulate)).isEmpty()) {
            }
        }
        if (originCount == itemStack.getCount()) {
            return false;
        }
        if (!simulate) {
            this.handlePickupEffects(maid, itemEntity, itemStack, originCount);
        }
        return true;
    }

    private void handlePickupEffects(EntityMaid maid, ItemEntity itemEntity, ItemStack remaining, int originCount) {
        int pickedCount = originCount - remaining.getCount();
        maid.take((Entity)itemEntity, pickedCount);
        maid.tryPlayMaidPickupSound();
        ItemStack pickedStack = new ItemStack((ItemLike)itemEntity.getItem().getItem(), pickedCount);
        MinecraftForge.EVENT_BUS.post((Event)new MaidPickupEvent.ItemResultPost(maid, pickedStack));
        if (remaining.isEmpty()) {
            itemEntity.discard();
        } else {
            itemEntity.setItem(remaining);
        }
    }
}

