/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Position
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.PathfinderMob
 *  net.minecraft.world.entity.ai.behavior.Behavior
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.MemoryStatus
 *  net.minecraft.world.entity.ai.memory.WalkTarget
 *  net.minecraft.world.entity.ai.util.LandRandomPos
 *  net.minecraft.world.phys.Vec3
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.ai.memory.WalkTarget;
import net.minecraft.world.entity.ai.util.LandRandomPos;
import net.minecraft.world.phys.Vec3;

public class SetWalkTargetAwayFrom<T>
extends Behavior<PathfinderMob> {
    private final MemoryModuleType<T> walkAwayFromMemory;
    private final float speedModifier;
    private final Function<T, Vec3> toPosition;

    public SetWalkTargetAwayFrom(MemoryModuleType<T> walkAwayFromMemory, float speedModifier, boolean ignoreOtherWalkTarget, Function<T, Vec3> toPosition) {
        super((Map)ImmutableMap.of((Object)MemoryModuleType.f_26370_, (Object)(ignoreOtherWalkTarget ? MemoryStatus.REGISTERED : MemoryStatus.VALUE_ABSENT), walkAwayFromMemory, (Object)MemoryStatus.VALUE_PRESENT));
        this.walkAwayFromMemory = walkAwayFromMemory;
        this.speedModifier = speedModifier;
        this.toPosition = toPosition;
    }

    public static SetWalkTargetAwayFrom<BlockPos> pos(MemoryModuleType<BlockPos> memoryModuleType, float speedModifier, boolean ignoreOtherWalkTarget) {
        return new SetWalkTargetAwayFrom<BlockPos>(memoryModuleType, speedModifier, ignoreOtherWalkTarget, Vec3::m_82539_);
    }

    public static SetWalkTargetAwayFrom<? extends Entity> entity(MemoryModuleType<? extends Entity> moduleType, float speedModifier, boolean ignoreOtherWalkTarget) {
        return new SetWalkTargetAwayFrom<Entity>(moduleType, speedModifier, ignoreOtherWalkTarget, Entity::m_20182_);
    }

    private static void moveAwayFrom(PathfinderMob mob, Vec3 vec31, float speed) {
        int radius = (int)mob.m_21535_();
        for (int i = 0; i < 10; ++i) {
            Vec3 vec3 = LandRandomPos.m_148521_((PathfinderMob)mob, (int)radius, (int)7, (Vec3)vec31);
            if (vec3 == null) continue;
            mob.m_6274_().m_21879_(MemoryModuleType.f_26370_, (Object)new WalkTarget(vec3, speed, 0));
            return;
        }
    }

    public boolean checkExtraStartConditions(ServerLevel pLevel, PathfinderMob pOwner) {
        int radius = (int)pOwner.m_21535_();
        return !this.alreadyWalkingAwayFromPosWithSameSpeed(pOwner) && pOwner.m_20182_().m_82509_((Position)this.getPosToAvoid(pOwner), (double)radius);
    }

    private Vec3 getPosToAvoid(PathfinderMob mob) {
        return this.toPosition.apply(mob.m_6274_().m_21952_(this.walkAwayFromMemory).get());
    }

    private boolean alreadyWalkingAwayFromPosWithSameSpeed(PathfinderMob mob) {
        Vec3 vec31;
        if (!mob.m_6274_().m_21874_(MemoryModuleType.f_26370_)) {
            return false;
        }
        WalkTarget walktarget = (WalkTarget)mob.m_6274_().m_21952_(MemoryModuleType.f_26370_).get();
        if (walktarget.m_26421_() != this.speedModifier) {
            return false;
        }
        Vec3 vec3 = walktarget.m_26420_().m_7024_().m_82546_(mob.m_20182_());
        return vec3.m_82526_(vec31 = this.getPosToAvoid(mob).m_82546_(mob.m_20182_())) < 0.0;
    }

    protected void start(ServerLevel pLevel, PathfinderMob pEntity, long pGameTime) {
        SetWalkTargetAwayFrom.moveAwayFrom(pEntity, this.getPosToAvoid(pEntity), this.speedModifier);
    }
}

