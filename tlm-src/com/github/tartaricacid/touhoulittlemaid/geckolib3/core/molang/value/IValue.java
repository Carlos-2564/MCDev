/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.value;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExpressionEvaluator;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.binding.ValueConversions;

public interface IValue {
    default public double evalAsDouble(ExpressionEvaluator<?> evaluator) {
        try {
            Object result = this.evalUnsafe(evaluator);
            double value = ValueConversions.asDouble(result);
            if (!Double.isNaN(value)) {
                return value;
            }
        }
        catch (Exception e) {
            TouhouLittleMaid.LOGGER.error("Failed to evaluate molang value.", (Throwable)e);
        }
        return 0.0;
    }

    default public boolean evalAsBoolean(ExpressionEvaluator<?> evaluator) {
        try {
            Object result = this.evalUnsafe(evaluator);
            return ValueConversions.asBoolean(result);
        }
        catch (Exception e) {
            TouhouLittleMaid.LOGGER.error("Failed to evaluate molang value.", (Throwable)e);
            return false;
        }
    }

    public Object evalUnsafe(ExpressionEvaluator<?> var1) throws Exception;
}

