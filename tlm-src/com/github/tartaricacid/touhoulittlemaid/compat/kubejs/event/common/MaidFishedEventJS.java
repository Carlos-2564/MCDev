/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.event.EventJS
 *  javax.annotation.Nonnegative
 *  net.minecraft.core.NonNullList
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common;

import com.github.tartaricacid.touhoulittlemaid.api.event.MaidFishedEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.projectile.MaidFishingHook;
import dev.latvian.mods.kubejs.event.EventJS;
import javax.annotation.Nonnegative;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;

public class MaidFishedEventJS
extends EventJS {
    private final EntityMaid maid;
    private final NonNullList<ItemStack> drops = NonNullList.m_122779_();
    private final MaidFishingHook hook;
    private int rodDamage;

    public MaidFishedEventJS(MaidFishedEvent event) {
        this.maid = event.getMaid();
        this.drops.addAll(event.getDrops());
        this.hook = event.getHook();
        this.rodDamage = event.getRodDamage();
    }

    public void damageRodBy(@Nonnegative int rodDamage) {
        this.rodDamage = rodDamage;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public NonNullList<ItemStack> getDrops() {
        return this.drops;
    }

    public MaidFishingHook getHook() {
        return this.hook;
    }

    public int getRodDamage() {
        return this.rodDamage;
    }
}

