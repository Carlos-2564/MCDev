/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.createmod.ponder.api.registration.PonderPlugin
 *  net.createmod.ponder.api.registration.PonderSceneRegistrationHelper
 *  net.createmod.ponder.foundation.PonderIndex
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.compat.ponder;

import com.github.tartaricacid.touhoulittlemaid.compat.ponder.MaidPonderScenes;
import net.createmod.ponder.api.registration.PonderPlugin;
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper;
import net.createmod.ponder.foundation.PonderIndex;
import net.minecraft.resources.ResourceLocation;

public class MaidPonderPlugin
implements PonderPlugin {
    static void register() {
        PonderIndex.addPlugin((PonderPlugin)new MaidPonderPlugin());
    }

    public String getModId() {
        return "touhou_little_maid";
    }

    public void registerScenes(PonderSceneRegistrationHelper<ResourceLocation> helper) {
        MaidPonderScenes.register(helper);
    }
}

