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
public abstract class MaidBaubleChangeEvent
extends LivingEvent {
    private final EntityMaid maid;
    private final ItemStack baubleItem;

    public MaidBaubleChangeEvent(EntityMaid maid, ItemStack baubleItem) {
        super((LivingEntity)maid);
        this.maid = maid;
        this.baubleItem = baubleItem;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public ItemStack getBaubleItem() {
        return this.baubleItem;
    }

    public static class TakeOff
    extends MaidBaubleChangeEvent {
        public TakeOff(EntityMaid maid, ItemStack baubleItem) {
            super(maid, baubleItem);
        }
    }

    public static class PutOn
    extends MaidBaubleChangeEvent {
        public PutOn(EntityMaid maid, ItemStack baubleItem) {
            super(maid, baubleItem);
        }
    }
}

