/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.ai.behavior.Behavior
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidPanicTask;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidUpdateActivityFromSchedule;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;

public class MaidClearHurtTask
extends Behavior<EntityMaid> {
    public MaidClearHurtTask() {
        super((Map)ImmutableMap.of());
    }

    protected void start(ServerLevel worldIn, EntityMaid maid, long gameTimeIn) {
        boolean hurtOrHostile;
        boolean bl = hurtOrHostile = MaidPanicTask.isHurt(maid) || MaidPanicTask.hasHostile(maid);
        if (!MaidPanicTask.canPanic(maid) || !hurtOrHostile) {
            maid.getBrain().eraseMemory(MemoryModuleType.HURT_BY);
            maid.getBrain().eraseMemory(MemoryModuleType.HURT_BY_ENTITY);
            MaidUpdateActivityFromSchedule.updateActivityFromSchedule(maid);
        }
    }
}

