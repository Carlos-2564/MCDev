/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.Brain
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.NearestVisibleLivingEntities
 *  net.minecraft.world.entity.ai.sensing.Sensor
 *  net.minecraft.world.phys.AABB
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.sensor;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.ImmutableSet;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.NearestVisibleLivingEntities;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.phys.AABB;

public class MaidNearestLivingEntitySensor
extends Sensor<EntityMaid> {
    protected void doTick(ServerLevel world, EntityMaid maid) {
        AABB aabb = maid.searchDimension();
        List list = world.m_6443_(LivingEntity.class, aabb, entity -> entity != maid && entity.m_6084_());
        list.sort(Comparator.comparingDouble(arg_0 -> ((EntityMaid)maid).m_20280_(arg_0)));
        Brain<EntityMaid> brain = maid.m_6274_();
        brain.m_21879_(MemoryModuleType.f_148204_, (Object)list);
        brain.m_21879_(MemoryModuleType.f_148205_, (Object)new NearestVisibleLivingEntities((LivingEntity)maid, list));
    }

    public Set<MemoryModuleType<?>> m_7163_() {
        return ImmutableSet.of((Object)MemoryModuleType.f_148204_, (Object)MemoryModuleType.f_148205_);
    }
}

