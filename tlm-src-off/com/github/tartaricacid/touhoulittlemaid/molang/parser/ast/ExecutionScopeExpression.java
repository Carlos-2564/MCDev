/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.tartaricacid.touhoulittlemaid.molang.parser.ast;

import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.Expression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.ExpressionVisitor;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;
import java.util.List;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public final class ExecutionScopeExpression
implements Expression {
    private final List<Expression> expressions;

    public ExecutionScopeExpression(@NotNull List<Expression> expressions) {
        this.expressions = Objects.requireNonNull(expressions, "expressions");
    }

    @NotNull
    public List<Expression> expressions() {
        return this.expressions;
    }

    @Override
    public <R> R visit(@NotNull ExpressionVisitor<R> visitor) {
        return visitor.visitExecutionScope(this);
    }

    public Function buildFunction(@NotNull ExpressionVisitor<?> visitor) {
        return visitor.buildExecutionScopeFunction(this);
    }

    public String toString() {
        return "ExecutionScope(" + this.expressions + ")";
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        ExecutionScopeExpression that = (ExecutionScopeExpression)o;
        return this.expressions.equals(that.expressions);
    }

    public int hashCode() {
        return Objects.hash(this.expressions);
    }
}

