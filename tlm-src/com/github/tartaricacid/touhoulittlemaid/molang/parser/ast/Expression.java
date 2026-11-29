/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.tartaricacid.touhoulittlemaid.molang.parser.ast;

import com.github.tartaricacid.touhoulittlemaid.molang.parser.ast.ExpressionVisitor;
import org.jetbrains.annotations.NotNull;

public interface Expression {
    public <R> R visit(@NotNull ExpressionVisitor<R> var1);
}

