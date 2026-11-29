/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.event;

public class EventKeyFrame<T> {
    private final T eventData;
    private final double startTick;

    public EventKeyFrame(double startTick, T eventData) {
        this.startTick = startTick;
        this.eventData = eventData;
    }

    public T getEventData() {
        return this.eventData;
    }

    public double getStartTick() {
        return this.startTick;
    }
}

