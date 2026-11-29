/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.util.functional;

@FunctionalInterface
public interface QuadPredicate<T, U, V, W> {
    public boolean test(T var1, U var2, V var3, W var4);

    default public QuadPredicate<T, U, V, W> and(QuadPredicate<? super T, ? super U, ? super V, ? super W> other) {
        return (t, u, v, w) -> this.test(t, u, v, w) && other.test(t, u, v, w);
    }
}

