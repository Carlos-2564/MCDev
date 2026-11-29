/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.behavior.Swim
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.behavior.Swim;

public class MaidSwimJumpTask
extends Swim {
    public MaidSwimJumpTask(float chance) {
        super(chance);
    }

    protected boolean canStillUse(ServerLevel level, Mob mob, long gameTime) {
        return super.canStillUse(level, mob, gameTime) && !mob.isUnderWater() && mob.getNavigation().isDone();
    }
}

