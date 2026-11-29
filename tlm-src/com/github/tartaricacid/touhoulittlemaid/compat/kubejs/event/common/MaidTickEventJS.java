/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.entity.LivingEntityEventJS
 *  net.minecraft.world.entity.LivingEntity
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common;

import com.github.tartaricacid.touhoulittlemaid.api.event.MaidTickEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import dev.latvian.mods.kubejs.entity.LivingEntityEventJS;
import net.minecraft.world.entity.LivingEntity;

public class MaidTickEventJS
extends LivingEntityEventJS {
    private final EntityMaid maid;

    public MaidTickEventJS(MaidTickEvent event) {
        this.maid = event.getMaid();
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public LivingEntity getEntity() {
        return this.maid;
    }
}

