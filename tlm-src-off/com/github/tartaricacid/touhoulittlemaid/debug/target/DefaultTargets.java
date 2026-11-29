/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.VisibleForDebug
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 */
package com.github.tartaricacid.touhoulittlemaid.debug.target;

import com.github.tartaricacid.touhoulittlemaid.debug.target.DebugTarget;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import java.util.List;
import java.util.function.Function;
import net.minecraft.util.VisibleForDebug;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;

@VisibleForDebug
public class DefaultTargets {
    private static final int COLOR = -1610612992;
    private static final String TEXT = "Target Pos";
    private static final int LIFE_TIME = 2000;

    public static List<Function<EntityMaid, List<DebugTarget>>> getDefaultTargets() {
        return List.of(DefaultTargets::getDefaultTargets);
    }

    public static List<DebugTarget> getDefaultTargets(EntityMaid maid) {
        return maid.getBrain().getMemory((MemoryModuleType)InitEntities.TARGET_POS.get()).map(tracker -> List.of(new DebugTarget(tracker.currentBlockPosition(), -1610612992, TEXT, 2000))).orElseGet(List::of);
    }
}

