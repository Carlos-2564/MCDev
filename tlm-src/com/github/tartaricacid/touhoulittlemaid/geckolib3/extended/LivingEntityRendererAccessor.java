/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.world.entity.LivingEntity
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.extended;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;

public interface LivingEntityRendererAccessor {
    public void tlm$renderNameTag(LivingEntity var1, float var2, float var3, PoseStack var4, MultiBufferSource var5, int var6);
}

