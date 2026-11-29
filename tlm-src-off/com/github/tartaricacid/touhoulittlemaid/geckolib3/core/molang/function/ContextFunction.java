/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.function;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExecutionContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class ContextFunction<TEntity>
implements Function {
    protected boolean validateContext(IContext<?> context) {
        return true;
    }

    @Override
    @Nullable
    public final Object evaluate(@NotNull ExecutionContext<?> context, @NotNull Function.ArgumentCollection arguments) {
        Object entity = context.entity();
        if (entity instanceof IContext && this.validateContext((IContext)entity)) {
            return this.eval(context, arguments);
        }
        return null;
    }

    protected abstract Object eval(ExecutionContext<IContext<TEntity>> var1, Function.ArgumentCollection var2);
}

