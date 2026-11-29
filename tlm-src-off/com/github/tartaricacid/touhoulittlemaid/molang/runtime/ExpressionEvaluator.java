/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.molang.runtime;

import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.Expression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.ExpressionVisitor;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExecutionContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExpressionEvaluatorImpl;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.binding.ObjectBinding;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ExpressionEvaluator<TEntity>
extends ExecutionContext<TEntity>,
ExpressionVisitor<Object> {
    @NotNull
    public static <TEntity> ExpressionEvaluator<TEntity> evaluator(@Nullable TEntity entity) {
        return new ExpressionEvaluatorImpl<TEntity>(entity);
    }

    @NotNull
    public static ExpressionEvaluator evaluator() {
        return ExpressionEvaluator.evaluator(ObjectBinding.EMPTY);
    }

    @Override
    @Nullable
    default public Object eval(@NotNull Expression expression) {
        return expression.visit(this);
    }

    @NotNull
    public ExpressionEvaluator<TEntity> createChild();

    @NotNull
    public <TNewEntity> ExpressionEvaluator<TNewEntity> createChild(@Nullable TNewEntity var1);

    @Nullable
    public Object popReturnValue();
}

