/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.api.animation;

import com.github.tartaricacid.touhoulittlemaid.api.animation.IEntityData;

public interface IChairData
extends IEntityData {
    public boolean isRidingPlayer();

    public boolean hasPassenger();

    public float getPassengerYaw();

    public float getPassengerPitch();

    public float getYaw();
}

