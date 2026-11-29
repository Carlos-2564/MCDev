/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$AvailableSince
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.api.animation;

import com.github.tartaricacid.touhoulittlemaid.api.animation.IMagicCastingState;
import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.builder.AnimationBuilder;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@ApiStatus.AvailableSince(value="1.4.7")
public interface IMagicCastingAnimationProvider {
    @Nullable
    public IMagicCastingState getMagicCastingState(IMaid var1);

    @Nullable
    public AnimationBuilder getAnimationBuilder(IMaid var1, IMagicCastingState var2);

    default public int getPriority() {
        return 100;
    }
}

