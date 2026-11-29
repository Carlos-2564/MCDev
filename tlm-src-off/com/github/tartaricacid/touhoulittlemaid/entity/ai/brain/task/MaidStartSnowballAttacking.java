/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.behavior.Behavior
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.MemoryStatus
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;

public class MaidStartSnowballAttacking<E extends Mob>
extends Behavior<E> {
    private final Predicate<E> canAttackPredicate;
    private final Function<E, Optional<? extends LivingEntity>> targetFinderFunction;

    public MaidStartSnowballAttacking(Predicate<E> predicate, Function<E, Optional<? extends LivingEntity>> function) {
        super((Map)ImmutableMap.of((Object)MemoryModuleType.ATTACK_TARGET, (Object)MemoryStatus.VALUE_ABSENT, (Object)MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE, (Object)MemoryStatus.REGISTERED));
        this.canAttackPredicate = predicate;
        this.targetFinderFunction = function;
    }

    public MaidStartSnowballAttacking(Function<E, Optional<? extends LivingEntity>> function) {
        this(f -> true, function);
    }

    protected boolean checkExtraStartConditions(ServerLevel pLevel, E owner) {
        if (!this.canAttackPredicate.test(owner)) {
            return false;
        }
        Optional<? extends LivingEntity> optional = this.targetFinderFunction.apply(owner);
        return optional.isPresent() && optional.get().isAlive();
    }

    protected void start(ServerLevel pLevel, E pEntity, long pGameTime) {
        this.targetFinderFunction.apply(pEntity).ifPresent(entity -> this.setAttackTarget(pEntity, (LivingEntity)entity));
    }

    private void setAttackTarget(E owner, LivingEntity entity) {
        owner.getBrain().setMemory(MemoryModuleType.ATTACK_TARGET, (Object)entity);
        owner.getBrain().eraseMemory(MemoryModuleType.CANT_REACH_WALK_TARGET_SINCE);
    }
}

