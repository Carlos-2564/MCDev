/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.event;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.controller.AnimationController;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.event.KeyframeEvent;

public class ParticleKeyFrameEvent<T>
extends KeyframeEvent<T> {
    public final String effect;
    public final String locator;
    public final String script;

    public ParticleKeyFrameEvent(T entity, double animationTick, String effect, String locator, String script, AnimationController controller) {
        super(entity, animationTick, controller);
        this.effect = effect;
        this.locator = locator;
        this.script = script;
    }
}

