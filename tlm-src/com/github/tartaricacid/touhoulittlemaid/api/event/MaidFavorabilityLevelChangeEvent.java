/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.event.entity.living.LivingEvent
 *  org.jetbrains.annotations.ApiStatus$AvailableSince
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingEvent;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.AvailableSince(value="1.4.2")
public class MaidFavorabilityLevelChangeEvent
extends LivingEvent {
    private final EntityMaid maid;
    private final int oldLevel;
    private final int newLevel;

    public MaidFavorabilityLevelChangeEvent(EntityMaid maid, int oldLevel, int newLevel) {
        super((LivingEntity)maid);
        this.maid = maid;
        this.oldLevel = oldLevel;
        this.newLevel = newLevel;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public int getOldLevel() {
        return this.oldLevel;
    }

    public int getNewLevel() {
        return this.newLevel;
    }
}

