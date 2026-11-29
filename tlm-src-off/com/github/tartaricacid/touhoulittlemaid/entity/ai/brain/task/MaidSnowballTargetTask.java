/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.behavior.Behavior
 *  net.minecraft.world.entity.ai.behavior.BehaviorUtils
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.MemoryStatus
 *  net.minecraft.world.entity.projectile.Snowball
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.SnowballItem
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.MaidAnimationMessage;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.projectile.Snowball;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SnowballItem;

public class MaidSnowballTargetTask
extends Behavior<EntityMaid> {
    private static final float CHANCE_STOPPING = 0.03125f;
    private final int attackCooldown;
    private boolean canThrow = false;
    private int attackTime = -1;
    private int playPickUpAnimationDelayTime = -1;

    public MaidSnowballTargetTask(int attackCooldown) {
        super((Map)ImmutableMap.of((Object)MemoryModuleType.LOOK_TARGET, (Object)MemoryStatus.REGISTERED, (Object)MemoryModuleType.ATTACK_TARGET, (Object)MemoryStatus.VALUE_PRESENT), 1200);
        this.attackCooldown = attackCooldown;
    }

    protected boolean checkExtraStartConditions(ServerLevel worldIn, EntityMaid owner) {
        Optional memory = owner.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET);
        if (memory.isPresent()) {
            LivingEntity target = (LivingEntity)memory.get();
            return owner.isHolding(item -> item.getItem() instanceof SnowballItem || item.isEmpty()) && BehaviorUtils.canSee((LivingEntity)owner, (LivingEntity)target) && this.inMaxDistance(owner);
        }
        return false;
    }

    protected boolean canStillUse(ServerLevel worldIn, EntityMaid entityIn, long gameTimeIn) {
        return this.chanceStop((LivingEntity)entityIn) && entityIn.getBrain().hasMemoryValue(MemoryModuleType.ATTACK_TARGET) && this.isCurrentTargetInSameLevel((LivingEntity)entityIn) && this.isCurrentTargetAlive((LivingEntity)entityIn) && this.checkExtraStartConditions(worldIn, entityIn);
    }

    protected void start(ServerLevel worldIn, EntityMaid entityIn, long gameTimeIn) {
        if (entityIn.getMainHandItem().isEmpty()) {
            entityIn.setItemInHand(InteractionHand.MAIN_HAND, Items.SNOWBALL.getDefaultInstance());
            NetworkHandler.sendToTrackingEntity(MaidAnimationMessage.pickUpSnowball(entityIn), (Entity)entityIn);
            return;
        }
        if (!(entityIn.getMainHandItem().getItem() instanceof SnowballItem) && entityIn.getOffhandItem().isEmpty()) {
            entityIn.setItemInHand(InteractionHand.OFF_HAND, Items.SNOWBALL.getDefaultInstance());
            NetworkHandler.sendToTrackingEntity(MaidAnimationMessage.pickUpSnowball(entityIn), (Entity)entityIn);
        }
    }

    protected void tick(ServerLevel worldIn, EntityMaid owner, long gameTime) {
        owner.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET).ifPresent(target -> {
            boolean canSee = BehaviorUtils.canSee((LivingEntity)owner, (LivingEntity)target);
            if (this.canThrow && canSee) {
                this.canThrow = false;
                if (owner.getMainHandItem().getItem() instanceof SnowballItem) {
                    owner.swing(InteractionHand.MAIN_HAND);
                } else {
                    owner.swing(InteractionHand.OFF_HAND);
                }
                BehaviorUtils.lookAtEntity((LivingEntity)owner, (LivingEntity)target);
                this.performRangedAttack(owner, (LivingEntity)target);
                this.attackTime = this.attackCooldown + owner.getRandom().nextInt(this.attackCooldown);
                this.playPickUpAnimationDelayTime = 25;
            } else if (--this.attackTime <= 0) {
                this.canThrow = true;
            }
            if (this.playPickUpAnimationDelayTime >= 0) {
                --this.playPickUpAnimationDelayTime;
            }
            if (this.playPickUpAnimationDelayTime == 0) {
                NetworkHandler.sendToTrackingEntity(MaidAnimationMessage.pickUpSnowball(owner), (Entity)owner);
            }
            if (owner.animationId == 1) {
                if (System.currentTimeMillis() - owner.animationRecordTime > 1750L) {
                    owner.animationId = 0;
                    owner.animationRecordTime = -1L;
                }
                owner.getNavigation().stop();
            }
        });
    }

    private void performRangedAttack(EntityMaid shooter, LivingEntity target) {
        Snowball snowball = new Snowball(shooter.level(), shooter.getX(), shooter.getY(), shooter.getZ());
        double x = target.getX() - shooter.getX();
        double y = target.getBoundingBox().minY + (double)(target.getBbHeight() / 3.0f) - snowball.position().y;
        double z = target.getZ() - shooter.getZ();
        double pitch = Math.sqrt(x * x + z * z) * 0.15;
        snowball.shoot(x, y + pitch, z, 1.6f, 1.0f);
        shooter.playSound(SoundEvents.SNOWBALL_THROW, 0.5f, 0.4f / (shooter.getRandom().nextFloat() * 0.4f + 0.8f));
        shooter.level().addFreshEntity((Entity)snowball);
    }

    protected void stop(ServerLevel worldIn, EntityMaid entityIn, long gameTimeIn) {
        this.canThrow = false;
        this.clearAttackTarget((LivingEntity)entityIn);
    }

    private boolean isCurrentTargetInSameLevel(LivingEntity entity) {
        Optional optional = entity.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET);
        return optional.isPresent() && ((LivingEntity)optional.get()).level() == entity.level();
    }

    private boolean isCurrentTargetAlive(LivingEntity entity) {
        Optional optional = entity.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET);
        return optional.isPresent() && ((LivingEntity)optional.get()).isAlive();
    }

    private boolean inMaxDistance(EntityMaid maid) {
        Optional optional = maid.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET);
        return optional.isPresent() && maid.isWithinRestriction(((LivingEntity)optional.get()).blockPosition());
    }

    private boolean chanceStop(LivingEntity entity) {
        return entity.getRandom().nextFloat() > 0.03125f;
    }

    private void clearAttackTarget(LivingEntity entity) {
        entity.getBrain().eraseMemory(MemoryModuleType.ATTACK_TARGET);
    }
}

