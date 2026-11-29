/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.controller.AnimationControllerContext;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.AnimationContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExpressionEvaluator;
import org.joml.Vector3f;

public abstract class AnimationPoint {
    public final double currentTick;
    public final double totalTick;
    private final AnimationControllerContext context;

    public AnimationPoint(double currentTick, double totalTick, AnimationControllerContext context) {
        this.currentTick = currentTick;
        this.totalTick = totalTick;
        this.context = context;
    }

    protected double getPercentCompleted() {
        return this.totalTick == 0.0 ? 1.0 : this.currentTick / this.totalTick;
    }

    protected void setupControllerContext(ExpressionEvaluator<AnimationContext<?>> evaluator) {
        ((AnimationContext)evaluator.entity()).setAnimationControllerContext(this.context);
    }

    public abstract Vector3f getLerpPoint(ExpressionEvaluator<AnimationContext<?>> var1);
}

