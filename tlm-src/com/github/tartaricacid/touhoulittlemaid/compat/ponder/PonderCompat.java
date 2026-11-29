/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.fml.ModList
 */
package com.github.tartaricacid.touhoulittlemaid.compat.ponder;

import com.github.tartaricacid.touhoulittlemaid.compat.ponder.MaidPonderPlugin;
import net.minecraftforge.fml.ModList;

public class PonderCompat {
    public static final String MOD_ID = "ponder";

    public static void register() {
        if (ModList.get().isLoaded(MOD_ID)) {
            MaidPonderPlugin.register();
        }
    }
}

