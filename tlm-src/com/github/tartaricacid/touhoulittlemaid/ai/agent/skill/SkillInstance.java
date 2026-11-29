/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.skill;

import java.util.Map;
import javax.annotation.Nullable;

public record SkillInstance(String name, String description, @Nullable Map<String, String> metadata, String body, Map<String, String> references) {
    public static final String TLM_TYPE = "tlm-type";
    public static final String KNOWLEDGE = "knowledge";

    public boolean isKnowledgeType() {
        if (this.metadata == null || this.metadata.isEmpty() || !this.metadata.containsKey(TLM_TYPE)) {
            return false;
        }
        String type = this.metadata.get(TLM_TYPE);
        return KNOWLEDGE.equalsIgnoreCase(type);
    }
}

