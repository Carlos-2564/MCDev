/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.context;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.IMaidContext;

public abstract class AbstractMaidContext
implements IMaidContext {
    private final String key;
    private final String label;

    protected AbstractMaidContext(String key, String label) {
        this.key = key;
        this.label = label;
    }

    @Override
    public final String key() {
        return this.key;
    }

    @Override
    public final String label() {
        return this.label;
    }
}

