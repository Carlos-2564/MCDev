/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.behavior.Behavior
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.MemoryStatus
 *  net.minecraft.world.item.BowItem
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;

public class MaidShootTargetAnyItemTask
extends Behavior<EntityMaid> {
    private final int attackCooldown;
    private final int chargeDurationTick;
    private final Predicate<ItemStack> weaponTest;
    private int attackTime = -1;
    private int seeTime;
    private int swingTime;

    public MaidShootTargetAnyItemTask(int attackCooldown, int chargeDurationTick, Predicate<ItemStack> weaponTest) {
        super((Map)ImmutableMap.of((Object)MemoryModuleType.LOOK_TARGET, (Object)MemoryStatus.REGISTERED, (Object)MemoryModuleType.ATTACK_TARGET, (Object)MemoryStatus.VALUE_PRESENT), 1200);
        this.attackCooldown = attackCooldown;
        this.chargeDurationTick = chargeDurationTick;
        this.weaponTest = weaponTest;
    }

    protected boolean checkExtraStartConditions(ServerLevel worldIn, EntityMaid owner) {
        Optional memory = owner.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET);
        if (memory.isPresent()) {
            LivingEntity target = (LivingEntity)memory.get();
            return owner.isHolding(this.weaponTest) && owner.canSee(target);
        }
        return false;
    }

    protected boolean canStillUse(ServerLevel worldIn, EntityMaid entityIn, long gameTimeIn) {
        return entityIn.getBrain().hasMemoryValue(MemoryModuleType.ATTACK_TARGET) && this.checkExtraStartConditions(worldIn, entityIn);
    }

    protected void start(ServerLevel worldIn, EntityMaid entityIn, long gameTimeIn) {
        entityIn.setSwingingArms(true);
    }

    protected void tick(ServerLevel worldIn, EntityMaid owner, long gameTime) {
        owner.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET).ifPresent(target -> {
            boolean itemCanNotUse;
            boolean seeTimeMoreThanZero;
            owner.getLookControl().setLookAt(target.getX(), target.getY(), target.getZ());
            boolean canSee = owner.canSee((LivingEntity)target);
            boolean bl = seeTimeMoreThanZero = this.seeTime > 0;
            if (canSee != seeTimeMoreThanZero) {
                this.seeTime = 0;
            }
            this.seeTime = canSee ? ++this.seeTime : --this.seeTime;
            boolean bl2 = itemCanNotUse = owner.getMainHandItem().getUseDuration() <= 0;
            if (itemCanNotUse) {
                this.tickItemCanNotUse(owner, (LivingEntity)target, canSee);
            } else {
                this.tickItemCanUse(owner, (LivingEntity)target, canSee);
            }
        });
    }

    private void tickItemCanUse(EntityMaid owner, LivingEntity target, boolean canSee) {
        if (owner.isUsingItem()) {
            int ticksUsingItem;
            if (!canSee && this.seeTime < -60) {
                owner.stopUsingItem();
            } else if (canSee && (ticksUsingItem = owner.getTicksUsingItem()) >= this.chargeDurationTick) {
                owner.stopUsingItem();
                int powerTime = Math.max(ticksUsingItem, 20);
                owner.performRangedAttack(target, BowItem.getPowerForTime((int)powerTime));
                this.attackTime = this.attackCooldown;
            }
        } else if (--this.attackTime <= 0 && this.seeTime >= -60) {
            owner.startUsingItem(InteractionHand.MAIN_HAND);
        }
    }

    private void tickItemCanNotUse(EntityMaid owner, LivingEntity target, boolean canSee) {
        if (owner.isSwingingArms()) {
            if (!canSee && this.seeTime < -60) {
                owner.setSwingingArms(false);
                this.swingTime = 0;
            } else if (canSee && this.swingTime >= this.chargeDurationTick) {
                int powerTime = Math.max(this.swingTime, 20);
                owner.performRangedAttack(target, BowItem.getPowerForTime((int)powerTime));
                this.attackTime = this.attackCooldown;
                owner.setSwingingArms(false);
                this.swingTime = 0;
            }
            ++this.swingTime;
        } else if (--this.attackTime <= 0 && this.seeTime >= -60) {
            owner.setSwingingArms(true);
        }
    }

    protected void stop(ServerLevel worldIn, EntityMaid entityIn, long gameTimeIn) {
        this.seeTime = 0;
        this.attackTime = -1;
        this.swingTime = 0;
        entityIn.stopUsingItem();
    }
}

