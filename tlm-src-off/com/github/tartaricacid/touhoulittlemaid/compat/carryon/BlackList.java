/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraftforge.fml.InterModComms
 *  net.minecraftforge.registries.ForgeRegistries
 */
package com.github.tartaricacid.touhoulittlemaid.compat.carryon;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.fml.InterModComms;
import net.minecraftforge.registries.ForgeRegistries;

public class BlackList {
    private static final String CARRY_ON_ID = "carryon";

    public static void addBlackList() {
        ForgeRegistries.BLOCKS.getKeys().stream().filter(id -> id.getNamespace().equals("touhou_little_maid")).forEach(id -> InterModComms.sendTo((String)CARRY_ON_ID, (String)"blacklistBlock", () -> ((ResourceLocation)id).toString()));
        InterModComms.sendTo((String)CARRY_ON_ID, (String)"blacklistEntity", () -> "touhou_little_maid:tombstone");
        InterModComms.sendTo((String)CARRY_ON_ID, (String)"blacklistEntity", () -> "touhou_little_maid:sit");
        InterModComms.sendTo((String)CARRY_ON_ID, (String)"blacklistEntity", () -> "touhou_little_maid:broom");
    }
}

