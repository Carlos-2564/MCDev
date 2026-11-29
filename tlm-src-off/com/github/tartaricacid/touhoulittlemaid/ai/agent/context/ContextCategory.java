/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.context;

import com.google.common.collect.Sets;
import java.util.Set;

public final class ContextCategory {
    private final String id;
    private final String summary;
    private final boolean promptContext;
    private final Set<String> contextKeys = Sets.newLinkedHashSet();

    public ContextCategory(String id, String summary, boolean promptContext) {
        this.id = id;
        this.summary = summary;
        this.promptContext = promptContext;
    }

    public String id() {
        return this.id;
    }

    public String summary() {
        return this.summary;
    }

    public boolean isPromptContext() {
        return this.promptContext;
    }

    void addContextKey(String key) {
        this.contextKeys.add(key);
    }

    Set<String> contextKeys() {
        return this.contextKeys;
    }
}

