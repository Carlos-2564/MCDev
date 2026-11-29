/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  fonnymunkey.simplehats.common.item.HatItem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.item.ItemDisplayContext
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.compat.simplehats;

import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.BedrockModel;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.processor.ILocationBone;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.util.RenderUtils;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import fonnymunkey.simplehats.common.item.HatItem;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class SimpleHatsRenderer {
    static void renderHat(PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn, Mob mob, ItemStack stack, BedrockModel<Mob> model) {
        if (!stack.isEmpty() && stack.getItem() instanceof HatItem) {
            poseStack.pushPose();
            model.getHead().translateAndRotate(poseStack);
            poseStack.translate(0.0f, -0.25f, 0.0f);
            poseStack.mulPose(Axis.YP.rotationDegrees(180.0f));
            poseStack.scale(0.63f, -0.63f, -0.63f);
            Minecraft.getInstance().getEntityRenderDispatcher().getItemInHandRenderer().renderItem((LivingEntity)mob, stack, ItemDisplayContext.HEAD, false, poseStack, bufferIn, packedLightIn);
            poseStack.popPose();
        }
    }

    static void renderGeckoHat(PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn, Mob mob, ItemStack stack, List<? extends ILocationBone> model) {
        if (!stack.isEmpty() && stack.getItem() instanceof HatItem) {
            poseStack.pushPose();
            RenderUtils.prepMatrixForLocator(poseStack, model);
            poseStack.translate(0.0, 0.25, 0.0);
            poseStack.scale(0.71f, 0.71f, 0.71f);
            Minecraft.getInstance().getEntityRenderDispatcher().getItemInHandRenderer().renderItem((LivingEntity)mob, stack, ItemDisplayContext.HEAD, false, poseStack, bufferIn, packedLightIn);
            poseStack.popPose();
        }
    }
}

