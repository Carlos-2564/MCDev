/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.sensing.Sensor
 *  net.minecraft.world.phys.AABB
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.sensor;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.google.common.collect.ImmutableSet;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.phys.AABB;

public class MaidPickupEntitiesSensor
extends Sensor<EntityMaid> {
    public MaidPickupEntitiesSensor() {
        super(30);
    }

    public Set<MemoryModuleType<?>> m_7163_() {
        return ImmutableSet.of((Object)((MemoryModuleType)InitEntities.VISIBLE_PICKUP_ENTITIES.get()));
    }

    protected void doTick(ServerLevel worldIn, EntityMaid maid) {
        if (!maid.m_21824_()) {
            return;
        }
        float radius = maid.m_21535_();
        AABB aabb = maid.m_21536_() ? new AABB(maid.m_21534_()).m_82377_((double)radius, 4.0, (double)radius) : maid.m_20191_().m_82377_((double)radius, 4.0, (double)radius);
        List allEntities = worldIn.m_6443_(Entity.class, aabb, Entity::m_6084_);
        allEntities.sort(Comparator.comparingDouble(arg_0 -> ((EntityMaid)maid).m_20280_(arg_0)));
        List optional = allEntities.stream().filter(e -> maid.canPickup((Entity)e, true)).filter(e -> e.m_19950_((Entity)maid, (double)(radius + 1.0f))).filter(e -> maid.m_21444_(e.m_20183_())).filter(arg_0 -> ((EntityMaid)maid).m_142582_(arg_0)).collect(Collectors.toList());
        maid.m_6274_().m_21879_((MemoryModuleType)InitEntities.VISIBLE_PICKUP_ENTITIES.get(), optional);
    }
}

