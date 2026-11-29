/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  immersive_melodies.item.InstrumentItem
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.compat.immersivemelodies.server;

import immersive_melodies.item.InstrumentItem;
import net.minecraft.world.item.ItemStack;

public class ImmersiveMelodiesCompatServerInner {
    static boolean isInstrumentItem(ItemStack stack) {
        return stack.m_41720_() instanceof InstrumentItem;
    }
}

