/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.util.functional;

@FunctionalInterface
public interface TriFunction<T, U, V, R> {
    public R apply(T var1, U var2, V var3);

    default public <W> TriFunction<T, U, V, W> andThen(TriFunction<? super R, ? super U, ? super V, ? extends W> after) {
        return (t, u, v) -> after.apply((R)this.apply(t, u, v), (U)u, (V)v);
    }
}

