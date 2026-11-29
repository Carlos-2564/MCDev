/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.event.EventGroup
 *  net.minecraftforge.eventbus.api.Event
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import dev.latvian.mods.kubejs.event.EventGroup;
import net.minecraftforge.eventbus.api.Event;

public class RegisterKubeJSEvent
extends Event {
    private final EventGroup group;

    public RegisterKubeJSEvent(EventGroup group) {
        this.group = group;
    }

    public EventGroup getGroup() {
        return this.group;
    }
}

