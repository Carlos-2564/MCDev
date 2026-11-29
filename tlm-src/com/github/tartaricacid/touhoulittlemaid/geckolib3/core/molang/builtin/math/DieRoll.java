/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.function.ContextFunction;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExecutionContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;
import java.util.Random;

public class DieRoll
extends ContextFunction<Object> {
    @Override
    public boolean validateArgumentSize(int size) {
        return size == 3;
    }

    @Override
    protected Object eval(ExecutionContext<IContext<Object>> context, Function.ArgumentCollection arguments) {
        double range;
        int i = arguments.getAsInt(context, 0);
        double min = arguments.getAsDouble(context, 1);
        if (min > (range = arguments.getAsDouble(context, 2))) {
            double temp = min;
            min = range;
            range = temp - range;
        } else {
            range -= min;
        }
        double total = 0.0;
        Random rnd = context.entity().random();
        while (i-- > 0) {
            total += min + rnd.nextDouble() * range;
        }
        return total;
    }
}

