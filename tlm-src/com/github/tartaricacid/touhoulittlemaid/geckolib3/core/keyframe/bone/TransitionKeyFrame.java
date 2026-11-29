/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.bone;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.bone.BoneKeyFrame;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.bone.Vector3v;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExpressionEvaluator;
import org.joml.Vector3f;

public class TransitionKeyFrame
extends BoneKeyFrame {
    private final Vector3v postPoint;

    public TransitionKeyFrame(double firstStartTick, Vector3v firstPoint, Vector3v postPoint) {
        super(0.0, firstStartTick, firstPoint);
        this.postPoint = postPoint;
    }

    @Override
    public Vector3f getLerpPoint(ExpressionEvaluator<?> evaluator, double percentCompleted) {
        if (!TransitionKeyFrame.isEnd(percentCompleted)) {
            return this.beginPoint.eval(evaluator);
        }
        return this.postPoint.eval(evaluator);
    }
}

