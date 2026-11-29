/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.eventbus.api.Event
 */
package com.github.tartaricacid.touhoulittlemaid.api.event.client;

import com.github.tartaricacid.touhoulittlemaid.api.task.IMaidTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraftforge.eventbus.api.Event;

public class OpenPatchouliBookEvent
extends Event {
    private final EntityMaid maid;
    private final IMaidTask task;

    public OpenPatchouliBookEvent(EntityMaid maid, IMaidTask task) {
        this.maid = maid;
        this.task = task;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public IMaidTask getTask() {
        return this.task;
    }
}

