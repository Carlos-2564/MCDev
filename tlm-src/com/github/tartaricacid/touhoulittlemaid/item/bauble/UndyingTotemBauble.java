/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.tags.DamageTypeTags
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.item.bauble;

import com.github.tartaricacid.touhoulittlemaid.api.bauble.IMaidBauble;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitTrigger;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class UndyingTotemBauble
implements IMaidBauble {
    @Override
    public boolean onDeath(EntityMaid maid, ItemStack baubleItem, DamageSource source) {
        if (!source.m_269533_(DamageTypeTags.f_268738_)) {
            baubleItem.m_41774_(1);
            maid.m_21153_(1.0f);
            maid.m_21219_();
            maid.m_7292_(new MobEffectInstance(MobEffects.f_19605_, 900, 1));
            maid.m_7292_(new MobEffectInstance(MobEffects.f_19617_, 100, 1));
            maid.m_7292_(new MobEffectInstance(MobEffects.f_19607_, 800, 0));
            maid.f_19853_.m_7605_((Entity)maid, (byte)35);
            LivingEntity livingEntity = maid.m_269323_();
            if (livingEntity instanceof ServerPlayer) {
                ServerPlayer serverPlayer = (ServerPlayer)livingEntity;
                InitTrigger.MAID_EVENT.trigger(serverPlayer, "use_undead_bauble");
            }
            return true;
        }
        return false;
    }
}

