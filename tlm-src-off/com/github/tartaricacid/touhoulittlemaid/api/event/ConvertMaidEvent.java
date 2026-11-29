/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Mob
 *  net.minecraftforge.eventbus.api.Event
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import net.minecraft.world.entity.Mob;
import net.minecraftforge.eventbus.api.Event;
import org.jetbrains.annotations.Nullable;

public class ConvertMaidEvent
extends Event {
    private final Mob mob;
    @Nullable
    private IMaid maid;

    public ConvertMaidEvent(Mob mob) {
        this.mob = mob;
    }

    public Mob getEntity() {
        return this.mob;
    }

    public void setMaid(IMaid maid) {
        this.maid = maid;
    }

    @Nullable
    public IMaid getMaid() {
        return this.maid;
    }
}

