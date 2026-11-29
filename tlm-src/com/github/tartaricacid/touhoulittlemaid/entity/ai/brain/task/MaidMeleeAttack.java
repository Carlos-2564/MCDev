/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.ai.behavior.EntityTracker
 *  net.minecraft.world.entity.ai.behavior.OneShot
 *  net.minecraft.world.entity.ai.behavior.declarative.BehaviorBuilder
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.NearestVisibleLivingEntities
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ProjectileWeaponItem
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.behavior.EntityTracker;
import net.minecraft.world.entity.ai.behavior.OneShot;
import net.minecraft.world.entity.ai.behavior.declarative.BehaviorBuilder;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.NearestVisibleLivingEntities;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ProjectileWeaponItem;

public class MaidMeleeAttack {
    public static OneShot<EntityMaid> create(int cooldownBetweenAttacks) {
        return BehaviorBuilder.m_258034_(context -> context.group((App)context.m_257492_(MemoryModuleType.f_26371_), (App)context.m_257495_(MemoryModuleType.f_26372_), (App)context.m_258080_(MemoryModuleType.f_26373_), (App)context.m_257495_(MemoryModuleType.f_148205_)).apply((Applicative)context, (lookTarget, attackTarget, attackCoolingDown, nearestVisibleLivingEntities) -> (level, maid, gameTime) -> {
            LivingEntity target = (LivingEntity)context.m_258051_(attackTarget);
            if (!MaidMeleeAttack.isHoldingUsableProjectileWeapon(maid) && maid.m_217066_(target) && ((NearestVisibleLivingEntities)context.m_258051_(nearestVisibleLivingEntities)).m_186107_(target)) {
                lookTarget.m_257512_((Object)new EntityTracker((Entity)target, true));
                maid.m_6674_(InteractionHand.MAIN_HAND);
                maid.m_7327_((Entity)target);
                double attackSpeed = maid.m_21133_(Attributes.f_22283_);
                if (attackSpeed > 0.0) {
                    attackCoolingDown.m_257465_((Object)true, (long)((double)cooldownBetweenAttacks / attackSpeed));
                } else {
                    attackCoolingDown.m_257465_((Object)true, (long)cooldownBetweenAttacks);
                }
                return true;
            }
            return false;
        }));
    }

    private static boolean isHoldingUsableProjectileWeapon(EntityMaid maid) {
        return maid.m_21093_(itemStack -> {
            ProjectileWeaponItem projectile;
            Item item = itemStack.m_41720_();
            return item instanceof ProjectileWeaponItem && maid.m_5886_(projectile = (ProjectileWeaponItem)item);
        });
    }
}

