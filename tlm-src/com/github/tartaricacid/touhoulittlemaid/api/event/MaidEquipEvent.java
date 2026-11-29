/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.event.entity.living.LivingEvent
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEvent;

public class MaidEquipEvent
extends LivingEvent {
    private final EntityMaid maid;
    private final EquipmentSlot slot;
    private final ItemStack stack;

    public MaidEquipEvent(EntityMaid maid, EquipmentSlot slot, ItemStack stack) {
        super((LivingEntity)maid);
        this.maid = maid;
        this.slot = slot;
        this.stack = stack;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public EquipmentSlot getSlot() {
        return this.slot;
    }

    public ItemStack getStack() {
        return this.stack;
    }
}

