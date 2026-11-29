/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.fml.ModList
 */
package com.github.tartaricacid.touhoulittlemaid.compat.patpat;

import com.github.tartaricacid.touhoulittlemaid.compat.patpat.PatPatRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.fml.ModList;

public class PatPatCompat {
    private static final String PATPAT_ID = "patpat";
    private static boolean isLoaded = false;

    public static void init() {
        isLoaded = ModList.get().isLoaded(PATPAT_ID);
    }

    public static void renderPat(LivingEntity livingEntity, PoseStack matrixStack, float tickDelta) {
        if (isLoaded) {
            PatPatRenderer.scaleEntityIfPatted(livingEntity, matrixStack, tickDelta);
        }
    }
}

