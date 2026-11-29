/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraftforge.event.entity.living.LivingEvent
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingEvent;

public class MaidTamedEvent
extends LivingEvent {
    private final EntityMaid maid;
    private final Player player;
    private final boolean isOwnerConversion;

    public MaidTamedEvent(EntityMaid maid, Player player, boolean isOwnerConversion) {
        super((LivingEntity)maid);
        this.maid = maid;
        this.player = player;
        this.isOwnerConversion = isOwnerConversion;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public Player getPlayer() {
        return this.player;
    }

    public boolean isOwnerConversion() {
        return this.isOwnerConversion;
    }
}

