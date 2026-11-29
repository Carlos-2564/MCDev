/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm;

import com.mojang.serialization.Codec;

public enum Role {
    SYSTEM("system"),
    USER("user"),
    ASSISTANT("assistant"),
    TOOL("tool"),
    DEVELOPER("developer");

    public static final Codec<Role> CODEC;
    private final String id;

    private Role(String id) {
        this.id = id;
    }

    public static Role byId(String id) {
        for (Role role : Role.values()) {
            if (!role.id.equals(id)) continue;
            return role;
        }
        return ASSISTANT;
    }

    public String getId() {
        return this.id;
    }

    static {
        CODEC = Codec.STRING.xmap(Role::byId, Role::getId);
    }
}

