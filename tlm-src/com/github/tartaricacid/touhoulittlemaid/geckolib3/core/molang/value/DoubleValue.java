/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.value;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.value.IValue;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExpressionEvaluator;

public class DoubleValue
implements IValue {
    public static final DoubleValue ONE = new DoubleValue(1.0);
    public static final DoubleValue ZERO = new DoubleValue(0.0);
    private final double value;

    public DoubleValue(double value) {
        this.value = value;
    }

    @Override
    public double evalAsDouble(ExpressionEvaluator<?> evaluator) {
        return this.value;
    }

    @Override
    public boolean evalAsBoolean(ExpressionEvaluator<?> evaluator) {
        return this.value != 0.0;
    }

    @Override
    public Object evalUnsafe(ExpressionEvaluator<?> evaluator) {
        return this.value;
    }

    public double value() {
        return this.value;
    }
}

