/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.tartaricacid.touhoulittlemaid.molang.parser.ast;

import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.Expression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.ExpressionVisitor;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.AssignableVariable;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class AssignableVariableExpression
implements Expression {
    private final AssignableVariable target;

    public AssignableVariableExpression(AssignableVariable target) {
        Objects.requireNonNull(target, "target");
        this.target = target;
    }

    public AssignableVariable target() {
        return this.target;
    }

    @Override
    public <R> R visit(@NotNull ExpressionVisitor<R> visitor) {
        return visitor.visitAssignableVariable(this);
    }

    public String toString() {
        return this.target.toString();
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        AssignableVariableExpression that = (AssignableVariableExpression)o;
        return this.target.equals(that.target);
    }

    public int hashCode() {
        return this.target.hashCode();
    }
}

