/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.bone;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.bone.Vector3v;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.util.MathUtil;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExpressionEvaluator;
import org.joml.Vector3f;

public abstract class BoneKeyFrame {
    protected final double startTick;
    protected final double totalTick;
    protected final Vector3v beginPoint;

    public BoneKeyFrame(double startTick, double totalTick, Vector3v beginPoint) {
        this.startTick = startTick;
        this.totalTick = totalTick;
        this.beginPoint = beginPoint;
    }

    public double getStartTick() {
        return this.startTick;
    }

    public double getTotalTick() {
        return this.totalTick;
    }

    public abstract Vector3f getLerpPoint(ExpressionEvaluator<?> var1, double var2);

    public Vector3f getTransitionPoint(ExpressionEvaluator<?> evaluator, Vector3f offsetPoint, double percentCompleted) {
        if (BoneKeyFrame.isBegin(percentCompleted)) {
            return offsetPoint;
        }
        if (BoneKeyFrame.isEnd(percentCompleted)) {
            return this.beginPoint.eval(evaluator);
        }
        return MathUtil.lerpValues(percentCompleted, offsetPoint, this.beginPoint.eval(evaluator));
    }

    protected static boolean isBegin(double percentCompleted) {
        return percentCompleted < 1.0E-5;
    }

    protected static boolean isEnd(double percentCompleted) {
        return percentCompleted > 0.99999;
    }
}

