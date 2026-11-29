/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events;

import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.DumperOptions;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.error.Mark;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.CollectionStartEvent;
import com.github.tartaricacid.touhoulittlemaid.libs.snakeyaml.events.Event;

public final class SequenceStartEvent
extends CollectionStartEvent {
    public SequenceStartEvent(String anchor, String tag, boolean implicit, Mark startMark, Mark endMark, DumperOptions.FlowStyle flowStyle) {
        super(anchor, tag, implicit, startMark, endMark, flowStyle);
    }

    @Override
    public Event.ID getEventId() {
        return Event.ID.SequenceStart;
    }
}

