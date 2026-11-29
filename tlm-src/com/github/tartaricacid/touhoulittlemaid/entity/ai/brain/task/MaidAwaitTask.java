/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.ai.Brain
 *  net.minecraft.world.entity.ai.behavior.Behavior
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;

public class MaidAwaitTask
extends Behavior<EntityMaid> {
    public MaidAwaitTask() {
        super((Map)ImmutableMap.of());
    }

    protected void start(ServerLevel worldIn, EntityMaid maid, long gameTimeIn) {
        boolean result;
        Brain<EntityMaid> brain = maid.m_6274_();
        if (brain.m_21874_(MemoryModuleType.f_26370_) && !(result = brain.m_21952_(MemoryModuleType.f_26370_).filter(walkTarget -> maid.m_21444_(walkTarget.m_26420_().m_6675_())).isPresent())) {
            brain.m_21936_(MemoryModuleType.f_26377_);
            brain.m_21936_(MemoryModuleType.f_26370_);
        }
    }
}

