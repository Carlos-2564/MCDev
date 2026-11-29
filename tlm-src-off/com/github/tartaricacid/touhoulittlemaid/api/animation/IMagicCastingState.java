/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$AvailableSince
 */
package com.github.tartaricacid.touhoulittlemaid.api.animation;

import org.jetbrains.annotations.ApiStatus;

@ApiStatus.AvailableSince(value="1.4.7")
public interface IMagicCastingState {
    public CastingPhase getCurrentPhase();

    public boolean isCancelled();

    public void setCancelled(boolean var1);

    public static enum CastingPhase {
        NONE,
        INSTANT,
        START,
        CASTING,
        END;

    }
}

