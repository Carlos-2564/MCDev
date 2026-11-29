/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.gecko;

import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.builder.ILoopType;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.event.predicate.AnimationEvent;
import java.util.function.BiPredicate;
import net.minecraft.util.Mth;

public class AnimationState {
    private final String animationName;
    private final ILoopType loopType;
    private final int priority;
    private final BiPredicate<IMaid, AnimationEvent<?>> predicate;

    public AnimationState(String animationName, ILoopType loopType, int priority, BiPredicate<IMaid, AnimationEvent<?>> predicate) {
        this.animationName = animationName;
        this.loopType = loopType;
        this.priority = Mth.m_14045_((int)priority, (int)0, (int)4);
        this.predicate = predicate;
    }

    public BiPredicate<IMaid, AnimationEvent<?>> getPredicate() {
        return this.predicate;
    }

    public String getAnimationName() {
        return this.animationName;
    }

    public ILoopType getLoopType() {
        return this.loopType;
    }

    public int getPriority() {
        return this.priority;
    }
}

