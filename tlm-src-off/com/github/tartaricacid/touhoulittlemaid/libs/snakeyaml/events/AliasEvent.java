/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events;

import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.error.Mark;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.Event;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.NodeEvent;

public final class AliasEvent
extends NodeEvent {
    public AliasEvent(String anchor, Mark startMark, Mark endMark) {
        super(anchor, startMark, endMark);
        if (anchor == null) {
            throw new NullPointerException("anchor is not specified for alias");
        }
    }

    @Override
    public Event.ID getEventId() {
        return Event.ID.Alias;
    }
}

