/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.entity.LivingEntityEventJS
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common;

import com.github.tartaricacid.touhoulittlemaid.api.event.MaidTamedEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import dev.latvian.mods.kubejs.entity.LivingEntityEventJS;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class MaidTamedEventJS
extends LivingEntityEventJS {
    private final EntityMaid maid;
    private final Player player;
    private final boolean isOwnerConversion;

    public MaidTamedEventJS(MaidTamedEvent event) {
        this.maid = event.getMaid();
        this.player = event.getPlayer();
        this.isOwnerConversion = event.isOwnerConversion();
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

    public LivingEntity getEntity() {
        return this.maid;
    }
}

