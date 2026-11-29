/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.ai.Brain
 *  net.minecraft.world.entity.ai.behavior.Behavior
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.MemoryStatus
 *  net.minecraft.world.entity.schedule.Activity
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.schedule.Activity;

public class MaidPanicTask
extends Behavior<EntityMaid> {
    public MaidPanicTask() {
        super((Map)ImmutableMap.of((Object)MemoryModuleType.f_26323_, (Object)MemoryStatus.REGISTERED, (Object)MemoryModuleType.f_26381_, (Object)MemoryStatus.REGISTERED));
    }

    public static boolean hasHostile(EntityMaid maid) {
        return maid.m_6274_().m_21874_(MemoryModuleType.f_26323_);
    }

    public static boolean isHurt(EntityMaid maid) {
        return maid.m_6274_().m_21874_(MemoryModuleType.f_26381_);
    }

    public static boolean canPanic(EntityMaid maid) {
        return maid.getTask().enablePanic(maid);
    }

    protected void start(ServerLevel worldIn, EntityMaid maid, long gameTimeIn) {
        boolean hurtOrHostile;
        boolean bl = hurtOrHostile = MaidPanicTask.isHurt(maid) || MaidPanicTask.hasHostile(maid);
        if (MaidPanicTask.canPanic(maid) && hurtOrHostile) {
            Brain<EntityMaid> brain = maid.m_6274_();
            if (!brain.m_21954_(Activity.f_37984_)) {
                brain.m_21936_(MemoryModuleType.f_26377_);
                brain.m_21936_(MemoryModuleType.f_26370_);
                brain.m_21936_(MemoryModuleType.f_26371_);
            }
            brain.m_21889_(Activity.f_37984_);
        }
    }
}

