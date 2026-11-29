/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.util.functional;

@FunctionalInterface
public interface TriPredicate<T, U, V> {
    public boolean test(T var1, U var2, V var3);

    default public TriPredicate<T, U, V> and(TriPredicate<? super T, ? super U, ? super V> other) {
        return (t, u, v) -> this.test(t, u, v) && other.test(t, u, v);
    }
}

