/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  mcjty.theoneprobe.api.IBlockDisplayOverride
 *  mcjty.theoneprobe.api.IProbeInfoEntityProvider
 *  mcjty.theoneprobe.api.ITheOneProbe
 */
package com.github.tartaricacid.touhoulittlemaid.compat.top;

import com.github.tartaricacid.touhoulittlemaid.compat.top.provider.MaidProvider;
import com.github.tartaricacid.touhoulittlemaid.compat.top.provider.ShrineLampProvider;
import java.util.function.Function;
import javax.annotation.Nullable;
import mcjty.theoneprobe.api.IBlockDisplayOverride;
import mcjty.theoneprobe.api.IProbeInfoEntityProvider;
import mcjty.theoneprobe.api.ITheOneProbe;

public final class TheOneProbeInfo
implements Function<ITheOneProbe, Void> {
    @Override
    @Nullable
    public Void apply(@Nullable ITheOneProbe probe) {
        if (probe != null) {
            probe.registerEntityProvider((IProbeInfoEntityProvider)new MaidProvider());
            probe.registerBlockDisplayOverride((IBlockDisplayOverride)new ShrineLampProvider());
        }
        return null;
    }
}

