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
        if (maid.f_19853_.f_46443_ || !itemEntity.m_6084_() || itemEntity.m_32063_()) {
            return false;
        }
        ItemStack itemStack = itemEntity.m_32055_();
        if (!EntityMaid.canInsertItem(itemStack)) {
            return false;
        }
        int originCount = itemStack.m_41613_();
        List<ContainerRef> containers = MaidContainerCache.getContainers(maid);
        Iterator<ContainerRef> iterator = containers.iterator();
        while (!(!iterator.hasNext() || (container = iterator.next()).containing(maid, itemStack) && (itemStack = container.insert(maid, itemStack, simulate)).m_41619_())) {
        }
        if (!itemStack.m_41619_()) {
            iterator = containers.iterator();
            while (iterator.hasNext() && !(itemStack = (container = iterator.next()).insert(maid, itemStack, simulate)).m_41619_()) {
            }
        }
        if (originCount == itemStack.m_41613_()) {
            return false;
        }
        if (!simulate) {
            this.handlePickupEffects(maid, itemEntity, itemStack, originCount);
        }
        return true;
    }

    private void handlePickupEffects(EntityMaid maid, ItemEntity itemEntity, ItemStack remaining, int originCount) {
        int pickedCount = originCount - remaining.m_41613_();
        maid.m_7938_((Entity)itemEntity, pickedCount);
        maid.tryPlayMaidPickupSound();
        ItemStack pickedStack = new ItemStack((ItemLike)itemEntity.m_32055_().m_41720_(), pickedCount);
        MinecraftForge.EVENT_BUS.post((Event)new MaidPickupEvent.ItemResultPost(maid, pickedStack));
        if (remaining.m_41619_()) {
            itemEntity.m_146870_();
        } else {
            itemEntity.m_32045_(remaining);
        }
    }
}

