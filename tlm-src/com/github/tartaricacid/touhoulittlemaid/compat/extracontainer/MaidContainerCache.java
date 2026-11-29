/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  top.theillusivec4.curios.api.CuriosApi
 *  top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler
 *  top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler
 */
package com.github.tartaricacid.touhoulittlemaid.compat.extracontainer;

import com.github.tartaricacid.touhoulittlemaid.compat.curios.CuriosCompat;
import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.ContainerRef;
import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.ExtraContainerManager;
import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.MaidInventoryRef;
import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.curios.CuriosSlotRef;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

public class MaidContainerCache {
    private static final WeakHashMap<EntityMaid, List<ContainerRef>> CACHE = new WeakHashMap();

    public static List<ContainerRef> getContainers(EntityMaid maid) {
        List<ContainerRef> containers = CACHE.get(maid);
        if (containers == null) {
            containers = MaidContainerCache.buildContainerRefs(maid);
            CACHE.put(maid, containers);
        }
        return containers;
    }

    public static void onEquipped(EntityMaid maid, ItemStack stack, String slotType, int slotIndex) {
        List<ContainerRef> containers = MaidContainerCache.getContainers(maid);
        ContainerRef newRef = ExtraContainerManager.tryCreateSlotRef(stack, slotType, slotIndex);
        if (newRef == null || !(newRef instanceof CuriosSlotRef)) {
            return;
        }
        CuriosSlotRef newSlotRef = (CuriosSlotRef)newRef;
        for (int i = 1; i < containers.size(); ++i) {
            ContainerRef ref = containers.get(i);
            if (!(ref instanceof CuriosSlotRef)) continue;
            CuriosSlotRef slotRef = (CuriosSlotRef)ref;
            if (!slotRef.slotType.equals(slotType) || slotRef.slotIndex != slotIndex) continue;
            return;
        }
        int insertIndex = containers.size();
        for (int i = 1; i < containers.size(); ++i) {
            CuriosSlotRef slotRef;
            ContainerRef ref = containers.get(i);
            if (!(ref instanceof CuriosSlotRef) || newSlotRef.compareTo(slotRef = (CuriosSlotRef)ref) >= 0) continue;
            insertIndex = i;
            break;
        }
        containers.add(insertIndex, newSlotRef);
    }

    public static void onUnequipped(EntityMaid maid, String slotType, int slotIndex) {
        List<ContainerRef> containers = MaidContainerCache.getContainers(maid);
        containers.removeIf(ref -> {
            if (ref instanceof CuriosSlotRef) {
                CuriosSlotRef slotRef = (CuriosSlotRef)ref;
                return slotRef.slotType.equals(slotType) && slotRef.slotIndex == slotIndex;
            }
            return false;
        });
    }

    public static void invalidate(EntityMaid maid) {
        CACHE.remove(maid);
    }

    public static int getCacheSize() {
        return CACHE.size();
    }

    private static List<ContainerRef> buildContainerRefs(EntityMaid maid) {
        ArrayList containers = Lists.newArrayList();
        containers.add(new MaidInventoryRef());
        if (!CuriosCompat.isLoadedOrEnable()) {
            return containers;
        }
        ArrayList slotRefs = Lists.newArrayList();
        CuriosApi.getCuriosInventory((LivingEntity)maid).ifPresent(handler -> {
            for (Map.Entry entry : handler.getCurios().entrySet()) {
                String slotType = (String)entry.getKey();
                ICurioStacksHandler stacksHandler = (ICurioStacksHandler)entry.getValue();
                IDynamicStackHandler stacks = stacksHandler.getStacks();
                for (int i = 0; i < stacks.getSlots(); ++i) {
                    ItemStack stack = stacks.getStackInSlot(i);
                    ContainerRef ref = ExtraContainerManager.tryCreateSlotRef(stack, slotType, i);
                    if (!(ref instanceof CuriosSlotRef)) continue;
                    CuriosSlotRef curiosRef = (CuriosSlotRef)ref;
                    slotRefs.add(curiosRef);
                }
            }
        });
        for (CuriosSlotRef newRef : slotRefs) {
            int insertIndex = containers.size();
            for (int i = 1; i < containers.size(); ++i) {
                CuriosSlotRef slotRef;
                ContainerRef ref = (ContainerRef)containers.get(i);
                if (!(ref instanceof CuriosSlotRef) || newRef.compareTo(slotRef = (CuriosSlotRef)ref) >= 0) continue;
                insertIndex = i;
                break;
            }
            containers.add(insertIndex, newRef);
        }
        return containers;
    }
}

