/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.common.util.LazyOptional
 *  top.theillusivec4.curios.api.CuriosApi
 *  top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler
 */
package com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.curios;

import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.ContainerRef;
import com.github.tartaricacid.touhoulittlemaid.compat.extracontainer.ExtraContainerManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.util.LazyOptional;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

public abstract class CuriosSlotRef
implements ContainerRef {
    public final String slotType;
    public final int slotIndex;
    public final int priority;

    protected CuriosSlotRef(String slotType, int slotIndex) {
        this.slotType = slotType;
        this.slotIndex = slotIndex;
        this.priority = ExtraContainerManager.getSlotPriority(slotType);
    }

    protected ItemStack getCuriosStack(EntityMaid maid) {
        LazyOptional inventory = CuriosApi.getCuriosInventory((LivingEntity)maid);
        return inventory.map(handler -> handler.getStacksHandler(this.slotType).map(stacksHandler -> {
            IDynamicStackHandler stacks = stacksHandler.getStacks();
            if (this.slotIndex >= stacks.getSlots()) {
                return ItemStack.f_41583_;
            }
            return stacks.getStackInSlot(this.slotIndex);
        }).orElse(ItemStack.f_41583_)).orElse(ItemStack.f_41583_);
    }

    public int compareTo(CuriosSlotRef other) {
        int pc = Integer.compare(this.priority, other.priority);
        return pc != 0 ? pc : Integer.compare(this.slotIndex, other.slotIndex);
    }
}

