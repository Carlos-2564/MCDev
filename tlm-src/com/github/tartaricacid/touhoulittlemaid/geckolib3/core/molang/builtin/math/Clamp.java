/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.math;

import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExecutionContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;
import net.minecraft.util.Mth;

public class Clamp
implements Function {
    @Override
    public Object evaluate(ExecutionContext<?> context, Function.ArgumentCollection arguments) {
        return Mth.m_14008_((double)arguments.getAsDouble(context, 0), (double)arguments.getAsDouble(context, 1), (double)arguments.getAsDouble(context, 2));
    }

    @Override
    public boolean validateArgumentSize(int size) {
        return size == 3;
    }
}

