/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.tags.DamageTypeTags
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.item.bauble;

import com.github.tartaricacid.touhoulittlemaid.api.bauble.IMaidBauble;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitTrigger;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.SpawnParticleMessage;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public class ExtraLifeBauble
implements IMaidBauble {
    @Override
    public boolean onDeath(EntityMaid maid, ItemStack baubleItem, DamageSource source) {
        if (!source.m_269533_(DamageTypeTags.f_268738_)) {
            baubleItem.m_41622_(1, (LivingEntity)maid, m -> maid.sendItemBreakMessage(baubleItem));
            maid.m_21153_(maid.m_21233_());
            NetworkHandler.sendToNearby((Entity)maid, new SpawnParticleMessage(maid.m_19879_(), SpawnParticleMessage.Type.HEART));
            maid.m_5496_(SoundEvents.f_11983_, 1.0f, 1.0f);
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

