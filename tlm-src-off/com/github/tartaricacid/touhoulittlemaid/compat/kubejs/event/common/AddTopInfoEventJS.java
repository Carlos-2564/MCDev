/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.event.EventJS
 *  mcjty.theoneprobe.api.IProbeHitEntityData
 *  mcjty.theoneprobe.api.IProbeInfo
 *  mcjty.theoneprobe.api.ProbeMode
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common;

import com.github.tartaricacid.touhoulittlemaid.api.event.AddTopInfoEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import dev.latvian.mods.kubejs.event.EventJS;
import mcjty.theoneprobe.api.IProbeHitEntityData;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;

public class AddTopInfoEventJS
extends EventJS {
    private final EntityMaid maid;
    private final ProbeMode probeMode;
    private final IProbeInfo probeInfo;
    private final IProbeHitEntityData hitEntityData;

    public AddTopInfoEventJS(AddTopInfoEvent event) {
        this.maid = event.getMaid();
        this.probeMode = event.getProbeMode();
        this.probeInfo = event.getProbeInfo();
        this.hitEntityData = event.getHitEntityData();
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

