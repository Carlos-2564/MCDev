/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.util.Pair
 *  net.minecraftforge.eventbus.api.Cancelable
 *  net.minecraftforge.eventbus.api.Event
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.api.task.IMaidTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.function.Predicate;
import net.minecraftforge.eventbus.api.Cancelable;
import net.minecraftforge.eventbus.api.Event;

@Cancelable
public class MaidTaskEnableEvent
extends Event {
    private final IMaidTask targetTask;
    private final EntityMaid entityMaid;
    private final List<Pair<String, Predicate<EntityMaid>>> enableConditionDesc;

    public MaidTaskEnableEvent(IMaidTask targetTask, EntityMaid entityMaid, List<Pair<String, Predicate<EntityMaid>>> enableConditionDesc) {
        this.targetTask = targetTask;
        this.entityMaid = entityMaid;
        this.enableConditionDesc = enableConditionDesc;
    }

    public MaidTaskEnableEvent(IMaidTask targetTask, EntityMaid entityMaid) {
        this.targetTask = targetTask;
        this.entityMaid = entityMaid;
        this.enableConditionDesc = Lists.newArrayList();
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

