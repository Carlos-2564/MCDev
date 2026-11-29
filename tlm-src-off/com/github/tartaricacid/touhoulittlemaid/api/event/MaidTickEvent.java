/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.event.entity.living.LivingEvent
 *  net.minecraftforge.eventbus.api.Cancelable
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.Cancelable;

@Cancelable
public class MaidTickEvent
extends LivingEvent {
    private final EntityMaid maid;

    public MaidTickEvent(EntityMaid maid) {
        super((LivingEntity)maid);
        this.maid = maid;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }
}

