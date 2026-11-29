/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  vazkii.patchouli.api.PatchouliAPI
 */
package com.github.tartaricacid.touhoulittlemaid.compat.patchouli;

import com.github.tartaricacid.touhoulittlemaid.api.event.client.OpenPatchouliBookEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import vazkii.patchouli.api.PatchouliAPI;

public final class OpenDefaultBook {
    @SubscribeEvent
    public void onPatchouliBookEvent(OpenPatchouliBookEvent event) {
        ResourceLocation uid = event.getTask().getUid();
        if (uid.getNamespace().equals("touhou_little_maid")) {
            ResourceLocation location = new ResourceLocation("touhou_little_maid", "memorizable_gensokyo");
            PatchouliAPI.get().openBookGUI(location);
        }
    }
}

