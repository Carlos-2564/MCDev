/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.MultiBufferSource$BufferSource
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.fml.ModList
 */
package com.github.tartaricacid.touhoulittlemaid.compat.carryon;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fml.ModList;

public class RenderFixer {
    private static final String CARRY_ON_ID = "carryon";

    public static boolean isCarryOnRender(ItemStack stack, MultiBufferSource bufferSource) {
        if (stack.hasFoil() && ModList.get().isLoaded(CARRY_ON_ID) && bufferSource instanceof MultiBufferSource.BufferSource) {
            MultiBufferSource.BufferSource buffer = (MultiBufferSource.BufferSource)bufferSource;
            return buffer.fixedBuffers.size() == 5;
        }
        return false;
    }
}

