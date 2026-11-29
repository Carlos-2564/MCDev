/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.entity.LivingEntityEventJS
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.eventbus.api.Cancelable
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common;

import com.github.tartaricacid.touhoulittlemaid.api.event.MaidDeathEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import dev.latvian.mods.kubejs.entity.LivingEntityEventJS;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.eventbus.api.Cancelable;

@Cancelable
public class MaidDeathEventJS
extends LivingEntityEventJS {
    private final EntityMaid maid;
    private final DamageSource source;

    public MaidDeathEventJS(MaidDeathEvent event) {
        this.maid = event.getMaid();
        this.source = event.getSource();
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public DamageSource getSource() {
        return this.source;
    }

    public LivingEntity getEntity() {
        return this.maid;
    }
}

