/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math;

import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExecutionContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;

public class MinAngle
implements Function {
    @Override
    public Object evaluate(ExecutionContext<?> context, Function.ArgumentCollection arguments) {
        double angle = arguments.getAsDouble(context, 0) % 360.0;
        if (angle >= 180.0) {
            return angle - 360.0;
        }
        if (angle < -180.0) {
            return angle + 360.0;
        }
        return angle;
    }

    @Override
    public boolean validateArgumentSize(int size) {
        return size == 1;
    }
}

