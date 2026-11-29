/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.util.functional;

@FunctionalInterface
public interface QuadFunction<T, U, V, W, R> {
    public R apply(T var1, U var2, V var3, W var4);

    default public <X> QuadFunction<T, U, V, W, X> andThen(QuadFunction<? super R, ? super U, ? super V, ? super W, ? extends X> after) {
        return (t, u, v, w) -> after.apply((R)this.apply(t, u, v, w), (U)u, (V)v, (W)w);
    }
}

