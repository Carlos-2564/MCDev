/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.function.ContextFunction;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExecutionContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;

public class Random
extends ContextFunction<Object> {
    @Override
    public boolean validateArgumentSize(int size) {
        return size == 2 || size == 3;
    }

    @Override
    protected Object eval(ExecutionContext<IContext<Object>> context, Function.ArgumentCollection arguments) {
        double range;
        double min = arguments.getAsDouble(context, 0);
        if (min > (range = arguments.getAsDouble(context, 1))) {
            double temp = min;
            min = range;
            range = temp - range;
        } else {
            range -= min;
        }
        return min + context.entity().random().nextDouble() * range;
    }
}

