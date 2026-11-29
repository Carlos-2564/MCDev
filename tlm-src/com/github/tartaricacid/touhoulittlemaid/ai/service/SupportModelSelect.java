/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service;

import java.util.Map;

public interface SupportModelSelect {
    public Map<String, String> models();

    default public void addModel(String id, String name) {
        this.models().put(id, name);
    }

    default public void removeModel(String id) {
        this.models().remove(id);
    }

    default public String getDefaultModel() {
        return this.models().keySet().iterator().next();
    }

    default public String getModel(String id) {
        if (this.models().containsKey(id)) {
            return id;
        }
        return this.getDefaultModel();
    }

    default public String getModelName(String id) {
        return this.models().get(id);
    }
}

