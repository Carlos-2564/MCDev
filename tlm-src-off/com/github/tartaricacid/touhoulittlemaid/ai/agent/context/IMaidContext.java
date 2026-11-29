/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.context;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;

public interface IMaidContext {
    public String key();

    public String label();

    public String getValue(EntityMaid var1);
}

