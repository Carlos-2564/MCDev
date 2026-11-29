/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExecutionContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Variable;

public abstract class ContextVariable<TEntity>
implements Variable {
    protected boolean validateContext(IContext<?> context) {
        return true;
    }

    @Override
    public final Object evaluate(ExecutionContext<?> context) {
        Object entity = context.entity();
        if (entity instanceof IContext && this.validateContext((IContext)entity)) {
            return this.evaluate((IContext)entity);
        }
        return null;
    }

    public abstract Object evaluate(IContext<TEntity> var1);
}

