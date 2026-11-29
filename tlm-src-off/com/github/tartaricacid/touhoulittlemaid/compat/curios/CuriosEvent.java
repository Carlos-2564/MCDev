/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.eventbus.api.EventPriority
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.DistExecutor
 *  top.theillusivec4.curios.api.CuriosApi
 *  top.theillusivec4.curios.api.event.SlotModifiersUpdatedEvent
 *  top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler
 *  top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler
 */
package com.github.tartaricacid.touhoulittlemaid.compat.curios;

import com.github.tartaricacid.touhoulittlemaid.api.event.MaidTombstoneEvent;
import com.github.tartaricacid.touhoulittlemaid.compat.curios.CuriosCompat;
import com.github.tartaricacid.touhoulittlemaid.compat.curios.menu.CuriosContainer;
import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.MaidContainerCache;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityTombstone;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.Collection;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DistExecutor;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.event.SlotModifiersUpdatedEvent;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

public class CuriosEvent {
    @SubscribeEvent
    public void onSlotUpdate(SlotModifiersUpdatedEvent event) {
        EntityMaid maid;
        LivingEntity livingEntity;
        LivingEntity entity = event.getEntity();
        if (entity instanceof EntityMaid && (livingEntity = (maid = (EntityMaid)entity).getOwner()) instanceof Player) {
            Player player = (Player)livingEntity;
            MaidContainerCache.invalidate(maid);
            AbstractContainerMenu abstractContainerMenu = player.containerMenu;
            if (abstractContainerMenu instanceof CuriosContainer) {
                CuriosContainer container = (CuriosContainer)abstractContainerMenu;
                container.resetPage(player);
                if (entity.level.isClientSide) {
                    DistExecutor.safeRunWhenOn((Dist)Dist.CLIENT, () -> CuriosCompat::clientResetPage);
                }
            }
        }
    }

    @SubscribeEvent(priority=EventPriority.LOWEST)
    public void onMaidTombstone(MaidTombstoneEvent event) {
        if (event.isCanceled()) {
            return;
        }
        if (!CuriosCompat.isLoadedOrEnable()) {
            return;
        }
        EntityTombstone tombstone = event.getTombstone();
        EntityMaid maid = event.getMaid();
        CuriosApi.getCuriosInventory((LivingEntity)maid).ifPresent(handler -> {
            Collection values = handler.getCurios().values();
            for (ICurioStacksHandler stacksHandler : values) {
                IDynamicStackHandler stacks = stacksHandler.getStacks();
                for (int i = 0; i < stacks.getSlots(); ++i) {
                    ItemStack stack = stacks.extractItem(i, stacks.getSlotLimit(i), false);
                    if (stack.isEmpty()) continue;
                    tombstone.insertItem(stack);
                }
            }
        });
    }
}

