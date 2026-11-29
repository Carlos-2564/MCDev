/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  mcjty.theoneprobe.api.IProbeHitEntityData
 *  mcjty.theoneprobe.api.IProbeInfo
 *  mcjty.theoneprobe.api.ProbeMode
 *  net.minecraftforge.eventbus.api.Event
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import mcjty.theoneprobe.api.IProbeHitEntityData;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import net.minecraftforge.eventbus.api.Event;

public class AddTopInfoEvent
extends Event {
    private final EntityMaid maid;
    private final ProbeMode probeMode;
    private final IProbeInfo probeInfo;
    private final IProbeHitEntityData hitEntityData;

    public AddTopInfoEvent(EntityMaid maid, ProbeMode probeMode, IProbeInfo probeInfo, IProbeHitEntityData hitEntityData) {
        this.maid = maid;
        this.probeMode = probeMode;
        this.probeInfo = probeInfo;
        this.hitEntityData = hitEntityData;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public ProbeMode getProbeMode() {
        return this.probeMode;
    }

    public IProbeInfo getProbeInfo() {
        return this.probeInfo;
    }

    public IProbeHitEntityData getHitEntityData() {
        return this.hitEntityData;
    }
}

