/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.tartaricacid.touhoulittlemaid.molang.parser.ast;

import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.Expression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.ExpressionVisitor;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public final class StatementExpression
implements Expression {
    private final Op op;

    public StatementExpression(@NotNull Op op) {
        this.op = Objects.requireNonNull(op, "op");
    }

    @NotNull
    public Op op() {
        return this.op;
    }

    @Override
    public <R> R visit(@NotNull ExpressionVisitor<R> visitor) {
        return visitor.visitStatement(this);
    }

    public static enum Op {
        BREAK,
        CONTINUE;

    }
}

