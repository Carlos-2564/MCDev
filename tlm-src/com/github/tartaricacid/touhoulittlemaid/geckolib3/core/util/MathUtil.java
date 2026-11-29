/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3f
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.util;

import org.joml.Vector3f;

public class MathUtil {
    private static final float DEGREES_TO_RADIANS = (float)Math.PI / 180;
    private static final float RADIANS_TO_DEGREES = 57.295776f;

    public static Vector3f lerpValues(double percentCompleted, Vector3f begin, Vector3f end) {
        return new Vector3f(MathUtil.lerpValues(percentCompleted, begin.x(), end.x()), MathUtil.lerpValues(percentCompleted, begin.y(), end.y()), MathUtil.lerpValues(percentCompleted, begin.z(), end.z()));
    }

    public static float lerpValues(double percentCompleted, double startValue, double endValue) {
        return (float)(startValue + percentCompleted * (endValue - startValue));
    }

    public static Vector3f catmullRom(double percentCompleted, Vector3f left, Vector3f begin, Vector3f end, Vector3f right) {
        return new Vector3f(MathUtil.catmullRom(percentCompleted, left.x(), begin.x(), end.x(), right.x()), MathUtil.catmullRom(percentCompleted, left.y(), begin.y(), end.y(), right.y()), MathUtil.catmullRom(percentCompleted, left.z(), begin.z(), end.z(), right.z()));
    }

    public static float catmullRom(double percent, double left, double begin, double end, double right) {
        double v0 = (end - left) * 0.5;
        double v1 = (right - begin) * 0.5;
        double t2 = percent * percent;
        double t3 = percent * t2;
        return (float)((2.0 * begin - 2.0 * end + v0 + v1) * t3 + (-3.0 * begin + 3.0 * end - 2.0 * v0 - v1) * t2 + v0 * percent + begin);
    }

    public static float degreesToRadians(float degrees) {
        return degrees * ((float)Math.PI / 180);
    }

    public static float radiansToDegrees(float degrees) {
        return degrees * 57.295776f;
    }
}

