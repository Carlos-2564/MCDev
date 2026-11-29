/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.binding.ContextBinding;

public class TLMBinding
extends ContextBinding {
    public static final TLMBinding INSTANCE = new TLMBinding();

    private TLMBinding() {
        this.maidEntityVar("is_begging", ctx -> ((EntityMaid)ctx.entity()).isBegging());
        this.maidEntityVar("is_sitting", ctx -> ((EntityMaid)ctx.entity()).isMaidInSittingPose());
        this.maidEntityVar("has_backpack", ctx -> ((EntityMaid)ctx.entity()).hasBackpack());
    }
}

