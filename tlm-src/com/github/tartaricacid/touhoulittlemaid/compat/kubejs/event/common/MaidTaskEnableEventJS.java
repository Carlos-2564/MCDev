/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  dev.latvian.mods.kubejs.event.EventJS
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common;

import com.github.tartaricacid.touhoulittlemaid.api.event.MaidTaskEnableEvent;
import com.github.tartaricacid.touhoulittlemaid.api.task.IMaidTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.mojang.datafixers.util.Pair;
import dev.latvian.mods.kubejs.event.EventJS;
import java.util.List;
import java.util.function.Predicate;

public class MaidTaskEnableEventJS
extends EventJS {
    private final IMaidTask targetTask;
    private final EntityMaid entityMaid;
    private final List<Pair<String, Predicate<EntityMaid>>> enableConditionDesc;

    public MaidTaskEnableEventJS(MaidTaskEnableEvent event) {
        this.targetTask = event.getTargetTask();
        this.entityMaid = event.getEntityMaid();
        this.enableConditionDesc = event.getEnableConditionDesc();
    }

    public IMaidTask getTargetTask() {
        return this.targetTask;
    }

    public EntityMaid getEntityMaid() {
        return this.entityMaid;
    }

    public List<Pair<String, Predicate<EntityMaid>>> getEnableConditionDesc() {
        return this.enableConditionDesc;
    }

    public void addEnableConditionDesc(String desc, Predicate<EntityMaid> predicate) {
        this.enableConditionDesc.add((Pair<String, Predicate<EntityMaid>>)Pair.of((Object)desc, predicate));
    }
}

