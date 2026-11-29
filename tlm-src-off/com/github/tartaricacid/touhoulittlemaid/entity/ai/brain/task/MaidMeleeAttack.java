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
        return BehaviorBuilder.create(context -> context.group((App)context.registered(MemoryModuleType.LOOK_TARGET), (App)context.present(MemoryModuleType.ATTACK_TARGET), (App)context.absent(MemoryModuleType.ATTACK_COOLING_DOWN), (App)context.present(MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES)).apply((Applicative)context, (lookTarget, attackTarget, attackCoolingDown, nearestVisibleLivingEntities) -> (level, maid, gameTime) -> {
            LivingEntity target = (LivingEntity)context.get(attackTarget);
            if (!MaidMeleeAttack.isHoldingUsableProjectileWeapon(maid) && maid.isWithinMeleeAttackRange(target) && ((NearestVisibleLivingEntities)context.get(nearestVisibleLivingEntities)).contains(target)) {
                lookTarget.set((Object)new EntityTracker((Entity)target, true));
                maid.swing(InteractionHand.MAIN_HAND);
                maid.doHurtTarget((Entity)target);
                double attackSpeed = maid.getAttributeValue(Attributes.ATTACK_SPEED);
                if (attackSpeed > 0.0) {
                    attackCoolingDown.setWithExpiry((Object)true, (long)((double)cooldownBetweenAttacks / attackSpeed));
                } else {
                    attackCoolingDown.setWithExpiry((Object)true, (long)cooldownBetweenAttacks);
                }
                return true;
            }
            return false;
        }));
    }

    private static boolean isHoldingUsableProjectileWeapon(EntityMaid maid) {
        return maid.isHolding(itemStack -> {
            ProjectileWeaponItem projectile;
            Item item = itemStack.getItem();
            return item instanceof ProjectileWeaponItem && maid.canFireProjectileWeapon(projectile = (ProjectileWeaponItem)item);
        });
    }
}

