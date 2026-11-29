/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.molang.runtime.binding;

import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.AssignableVariableExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.ExecutionScopeExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.Expression;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.ExpressionVisitor;
import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.StatementExpression;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.AssignableVariable;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;
import java.util.Arrays;

public final class StandardBindings {
    private static final int MAX_LOOP_ROUND = 1024;
    public static final Function LOOP_FUNC = (ctx, args) -> {
        Function callable;
        if (args.size() < 2) {
            return null;
        }
        int n = Math.min((int)Math.round(args.getAsDouble(ctx, 0)), 1024);
        Expression expr = args.getExpression(1);
        if (expr instanceof ExecutionScopeExpression && (callable = ((ExecutionScopeExpression)expr).buildFunction((ExpressionVisitor)((Object)ctx))) != null) {
            Object value;
            for (int i = 0; i < n && (value = callable.evaluate(ctx, Function.EMPTY_ARGUMENT)) != StatementExpression.Op.BREAK; ++i) {
            }
        }
        return null;
    };
    public static final Function FOR_EACH_FUNC = (ctx, args) -> {
        Function callable;
        Iterable<Object> arrayIterable;
        if (args.size() < 3) {
            return null;
        }
        Expression variableExpr = args.getExpression(0);
        if (!(variableExpr instanceof AssignableVariableExpression)) {
            return null;
        }
        AssignableVariable variableAccess = ((AssignableVariableExpression)variableExpr).target();
        Object array = args.getValue(ctx, 1);
        if (array instanceof Object[]) {
            arrayIterable = Arrays.asList((Object[])array);
        } else if (array instanceof Iterable) {
            arrayIterable = (Iterable)array;
        } else {
            return null;
        }
        Expression expr = args.getExpression(2);
        if (expr instanceof ExecutionScopeExpression && (callable = ((ExecutionScopeExpression)expr).buildFunction((ExpressionVisitor)((Object)ctx))) != null) {
            for (Object val : arrayIterable) {
                variableAccess.assign(ctx, val);
                Object returnValue = callable.evaluate(ctx, Function.EMPTY_ARGUMENT);
                if (returnValue != StatementExpression.Op.BREAK) continue;
                break;
            }
        }
        return null;
    };
}

