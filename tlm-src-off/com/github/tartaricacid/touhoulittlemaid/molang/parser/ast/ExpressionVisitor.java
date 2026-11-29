/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.tartaricacid.touhoulittlemaid.molang.parser.ast;

import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.AssignableVariableExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.BinaryExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.CallExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.DoubleExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.ExecutionScopeExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.Expression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.IdentifierExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.StatementExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.StringExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.StructAccessExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.TernaryConditionalExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.UnaryExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.VariableExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;
import org.jetbrains.annotations.NotNull;

public interface ExpressionVisitor<R> {
    public R visit(@NotNull Expression var1);

    default public R visitDouble(@NotNull DoubleExpression expression) {
        return this.visit(expression);
    }

    default public R visitString(@NotNull StringExpression expression) {
        return this.visit(expression);
    }

    default public R visitIdentifier(@NotNull IdentifierExpression expression) {
        return this.visit(expression);
    }

    default public R visitVariable(@NotNull VariableExpression expression) {
        return this.visit(expression);
    }

    default public R visitAssignableVariable(@NotNull AssignableVariableExpression expression) {
        return this.visit(expression);
    }

    default public R visitStruct(@NotNull StructAccessExpression expression) {
        return this.visit(expression);
    }

    default public R visitTernaryConditional(@NotNull TernaryConditionalExpression expression) {
        return this.visit(expression);
    }

    default public R visitUnary(@NotNull UnaryExpression expression) {
        return this.visit(expression);
    }

    default public R visitExecutionScope(@NotNull ExecutionScopeExpression expression) {
        return this.visit(expression);
    }

    default public Function buildExecutionScopeFunction(@NotNull ExecutionScopeExpression expression) {
        throw new UnsupportedOperationException("Unsupported expression type: " + expression);
    }

    default public R visitBinary(@NotNull BinaryExpression expression) {
        return this.visit(expression);
    }

    default public R visitCall(@NotNull CallExpression expression) {
        return this.visit(expression);
    }

    default public R visitStatement(@NotNull StatementExpression expression) {
        return this.visit(expression);
    }
}

