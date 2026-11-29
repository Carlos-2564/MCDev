/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.world.entity.ai.behavior.BehaviorControl
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.sensing.Sensor
 *  net.minecraft.world.entity.ai.sensing.SensorType
 */
package com.github.tartaricacid.touhoulittlemaid.api.entity.ai;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.mojang.datafixers.util.Pair;
import java.util.Collections;
import java.util.List;
import net.minecraft.world.entity.ai.behavior.BehaviorControl;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.sensing.Sensor;
import net.minecraft.world.entity.ai.sensing.SensorType;

public interface IExtraMaidBrain {
    default public List<MemoryModuleType<?>> getExtraMemoryTypes() {
        return Collections.emptyList();
    }

    default public List<SensorType<? extends Sensor<? super EntityMaid>>> getExtraSensorTypes() {
        return Collections.emptyList();
    }

    default public List<Pair<Integer, BehaviorControl<? super EntityMaid>>> getCoreBehaviors() {
        return Collections.emptyList();
    }

    default public List<Pair<Integer, BehaviorControl<? super EntityMaid>>> getPanicBehaviors() {
        return Collections.emptyList();
    }

    default public List<Pair<Integer, BehaviorControl<? super EntityMaid>>> getRideIdleBehaviors() {
        return Collections.emptyList();
    }

    default public List<Pair<Integer, BehaviorControl<? super EntityMaid>>> getRideWorkBehaviors() {
        return Collections.emptyList();
    }

    default public List<Pair<Integer, BehaviorControl<? super EntityMaid>>> getRideRestBehaviors() {
        return Collections.emptyList();
    }

    default public List<Pair<Integer, BehaviorControl<? super EntityMaid>>> getIdleBehaviors() {
        return Collections.emptyList();
    }

    default public List<Pair<Integer, BehaviorControl<? super EntityMaid>>> getWorkBehaviors() {
        return Collections.emptyList();
    }

    default public List<Pair<Integer, BehaviorControl<? super EntityMaid>>> getRestBehaviors() {
        return Collections.emptyList();
    }
}

