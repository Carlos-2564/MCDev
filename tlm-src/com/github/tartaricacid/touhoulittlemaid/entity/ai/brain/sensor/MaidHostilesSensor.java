/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableSet
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.NearestVisibleLivingEntities
 *  net.minecraft.world.entity.ai.sensing.Sensor
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.sensor;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.util.Optional;
import java.util.Set;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.NearestVisibleLivingEntities;
import net.minecraft.world.entity.ai.sensing.Sensor;

public class MaidHostilesSensor
extends Sensor<LivingEntity> {
    private static final ImmutableMap<EntityType<?>, Float> ACCEPTABLE_DISTANCE_FROM_HOSTILES = ImmutableMap.builder().put((Object)EntityType.f_20558_, (Object)Float.valueOf(8.0f)).build();

    public Set<MemoryModuleType<?>> m_7163_() {
        return ImmutableSet.of((Object)MemoryModuleType.f_26323_);
    }

    protected void m_5578_(ServerLevel worldIn, LivingEntity entityIn) {
        entityIn.m_6274_().m_21886_(MemoryModuleType.f_26323_, this.getNearestHostile(entityIn));
    }

    private Optional<LivingEntity> getNearestHostile(LivingEntity livingEntity) {
        return this.getVisibleEntities(livingEntity).flatMap(entities -> entities.m_186128_(enemy -> this.isHostile((LivingEntity)enemy) && this.isClose(livingEntity, (LivingEntity)enemy)).min((enemy1, enemy2) -> this.compareMobDistance(livingEntity, (LivingEntity)enemy1, (LivingEntity)enemy2)));
    }

    private Optional<NearestVisibleLivingEntities> getVisibleEntities(LivingEntity livingEntity) {
        return livingEntity.m_6274_().m_21952_(MemoryModuleType.f_148205_);
    }

    private int compareMobDistance(LivingEntity livingEntity, LivingEntity target1, LivingEntity target2) {
        return Mth.m_14107_((double)(target1.m_20280_((Entity)livingEntity) - target2.m_20280_((Entity)livingEntity)));
    }

    private boolean isClose(LivingEntity livingEntity, LivingEntity target) {
        float distance = ((Float)ACCEPTABLE_DISTANCE_FROM_HOSTILES.get((Object)target.m_6095_())).floatValue();
        return target.m_19950_((Entity)livingEntity, (double)distance);
    }

    private boolean isHostile(LivingEntity livingEntity) {
        return ACCEPTABLE_DISTANCE_FROM_HOSTILES.containsKey((Object)livingEntity.m_6095_());
    }
}

