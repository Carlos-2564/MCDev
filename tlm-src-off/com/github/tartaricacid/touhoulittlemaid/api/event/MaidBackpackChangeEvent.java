/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.event.entity.living.LivingEvent
 *  org.jetbrains.annotations.ApiStatus$AvailableSince
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingEvent;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.AvailableSince(value="1.4.3")
public abstract class MaidBackpackChangeEvent
extends LivingEvent {
    private final EntityMaid maid;
    private final ItemStack itemStack;

    public MaidBackpackChangeEvent(EntityMaid maid, ItemStack itemStack) {
        super((LivingEntity)maid);
        this.maid = maid;
        this.itemStack = itemStack;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public ItemStack getItemStack() {
        return this.itemStack;
    }

    public static class TakeOff
    extends MaidBackpackChangeEvent {
        public TakeOff(EntityMaid maid, ItemStack itemStack) {
            super(maid, itemStack);
        }
    }

    public static class PutOn
    extends MaidBackpackChangeEvent {
        public PutOn(EntityMaid maid, ItemStack itemStack) {
            super(maid, itemStack);
        }
    }
}

