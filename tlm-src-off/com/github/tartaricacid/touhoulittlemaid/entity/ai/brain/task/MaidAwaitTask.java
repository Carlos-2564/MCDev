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
        Brain<EntityMaid> brain = maid.getBrain();
        if (brain.hasMemoryValue(MemoryModuleType.WALK_TARGET) && !(result = brain.getMemory(MemoryModuleType.WALK_TARGET).filter(walkTarget -> maid.isWithinRestriction(walkTarget.getTarget().currentBlockPosition())).isPresent())) {
            brain.eraseMemory(MemoryModuleType.PATH);
            brain.eraseMemory(MemoryModuleType.WALK_TARGET);
        }
    }
}

