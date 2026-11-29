/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraft.world.entity.ai.attributes.AttributeInstance
 *  net.minecraft.world.entity.ai.behavior.CrossbowAttack
 *  net.minecraft.world.entity.ai.behavior.CrossbowAttack$CrossbowState
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.projectile.ProjectileUtil
 *  net.minecraft.world.item.CrossbowItem
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitAttribute;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.behavior.CrossbowAttack;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;

public class MaidCrossbowAttack
extends CrossbowAttack<EntityMaid, EntityMaid> {
    protected boolean checkExtraStartConditions(ServerLevel level, EntityMaid maid) {
        return maid.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET).map(target -> maid.isHolding(this::isCrossbow) && maid.canSee((LivingEntity)target)).orElse(false);
    }

    private boolean isCrossbow(ItemStack stack) {
        return stack.getItem() instanceof CrossbowItem;
    }

    public void crossbowAttack(EntityMaid shooter, LivingEntity target) {
        if (this.crossbowState == CrossbowAttack.CrossbowState.UNCHARGED) {
            shooter.startUsingItem(ProjectileUtil.getWeaponHoldingHand((LivingEntity)shooter, item -> item instanceof CrossbowItem));
            this.crossbowState = CrossbowAttack.CrossbowState.CHARGING;
            shooter.setChargingCrossbow(true);
        } else if (this.crossbowState == CrossbowAttack.CrossbowState.CHARGING) {
            ItemStack crossbowStack;
            int useTicks;
            if (!shooter.isUsingItem()) {
                this.crossbowState = CrossbowAttack.CrossbowState.UNCHARGED;
            }
            if ((useTicks = shooter.getTicksUsingItem()) >= CrossbowItem.getChargeDuration((ItemStack)(crossbowStack = shooter.getUseItem()))) {
                shooter.releaseUsingItem();
                this.crossbowState = CrossbowAttack.CrossbowState.CHARGED;
                this.attackDelay = 20 + shooter.getRandom().nextInt(20);
                AttributeInstance attribute = shooter.getAttribute((Attribute)InitAttribute.MAID_CROSSBOW_ATTACK_SPEED.get());
                if (attribute != null) {
                    this.attackDelay = (int)((double)this.attackDelay / attribute.getValue());
                }
                shooter.setChargingCrossbow(false);
            }
        } else if (this.crossbowState == CrossbowAttack.CrossbowState.CHARGED) {
            --this.attackDelay;
            if (this.attackDelay <= 0) {
                this.crossbowState = CrossbowAttack.CrossbowState.READY_TO_ATTACK;
            }
        } else if (this.crossbowState == CrossbowAttack.CrossbowState.READY_TO_ATTACK) {
            shooter.performRangedAttack(target, 1.0f);
            ItemStack usedCrossbowStack = shooter.getItemInHand(ProjectileUtil.getWeaponHoldingHand((LivingEntity)shooter, item -> item instanceof CrossbowItem));
            CrossbowItem.setCharged((ItemStack)usedCrossbowStack, (boolean)false);
            this.crossbowState = CrossbowAttack.CrossbowState.UNCHARGED;
        }
    }
}

