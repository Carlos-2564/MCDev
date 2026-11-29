/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  mods.flammpfeil.slashblade.capability.slashblade.CapabilitySlashBlade
 *  mods.flammpfeil.slashblade.client.renderer.model.BladeModelManager
 *  mods.flammpfeil.slashblade.client.renderer.model.obj.WavefrontObject
 *  mods.flammpfeil.slashblade.client.renderer.util.BladeRenderState
 *  mods.flammpfeil.slashblade.item.ItemSlashBlade
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.HumanoidArm
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.github.tartaricacid.touhoulittlemaid.compat.slashblade;

import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.BedrockModel;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.animated.ILocationModel;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.util.RenderUtils;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import mods.flammpfeil.slashblade.capability.slashblade.CapabilitySlashBlade;
import mods.flammpfeil.slashblade.client.renderer.model.BladeModelManager;
import mods.flammpfeil.slashblade.client.renderer.model.obj.WavefrontObject;
import mods.flammpfeil.slashblade.client.renderer.util.BladeRenderState;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(value=Dist.CLIENT)
public class SlashBladeRender {
    private static final ResourceLocation RESOURCE_DEFAULT_MODEL = new ResourceLocation("slashblade", "model/blade.obj");
    private static final ResourceLocation RESOURCE_DEFAULT_TEXTURE = new ResourceLocation("slashblade", "model/blade.png");

    public static void renderSlashBlade(PoseStack matrixStack, MultiBufferSource bufferIn, int lightIn, ItemStack stack) {
        if (stack.isEmpty()) {
            return;
        }
        stack.getCapability(CapabilitySlashBlade.BLADESTATE).ifPresent(bladeState -> {
            ResourceLocation texture = bladeState.getTexture().orElse(RESOURCE_DEFAULT_TEXTURE);
            WavefrontObject obj = BladeModelManager.getInstance().getModel((ResourceLocation)bladeState.getModel().orElse(null));
            String part = bladeState.isBroken() ? "blade_damaged" : "blade";
            BladeRenderState.renderOverrided((ItemStack)stack, (WavefrontObject)obj, (String)part, (ResourceLocation)texture, (PoseStack)matrixStack, (MultiBufferSource)bufferIn, (int)lightIn);
            BladeRenderState.renderOverridedLuminous((ItemStack)stack, (WavefrontObject)obj, (String)(part + "_luminous"), (ResourceLocation)texture, (PoseStack)matrixStack, (MultiBufferSource)bufferIn, (int)lightIn);
            BladeRenderState.renderOverrided((ItemStack)stack, (WavefrontObject)obj, (String)"sheath", (ResourceLocation)texture, (PoseStack)matrixStack, (MultiBufferSource)bufferIn, (int)lightIn);
            BladeRenderState.renderOverridedLuminous((ItemStack)stack, (WavefrontObject)obj, (String)"sheath_luminous", (ResourceLocation)texture, (PoseStack)matrixStack, (MultiBufferSource)bufferIn, (int)lightIn);
        });
    }

    public static void renderMaidBackSlashBlade(PoseStack matrixStack, MultiBufferSource bufferIn, int lightIn, ItemStack stack) {
        matrixStack.translate(0.9, -0.25, 0.05);
        matrixStack.mulPose(Axis.ZN.rotationDegrees(15.0f));
        matrixStack.scale(0.007f, 0.007f, 0.007f);
        SlashBladeRender.renderSlashBlade(matrixStack, bufferIn, lightIn, stack);
    }

    public static void renderGeckoMaidBackSlashBlade(PoseStack matrixStack, MultiBufferSource bufferIn, int lightIn, ItemStack stack) {
        matrixStack.translate(1.25, -0.25, 0.0);
        matrixStack.mulPose(Axis.ZN.rotationDegrees(15.0f));
        matrixStack.scale(0.01f, 0.01f, 0.01f);
        SlashBladeRender.renderSlashBlade(matrixStack, bufferIn, lightIn, stack);
    }

    public static void renderMaidMainhandSlashBlade(Mob maid, BedrockModel<Mob> model, PoseStack matrixStack, MultiBufferSource bufferIn, int lightIn, ItemStack stack, float partialTicks) {
        if (stack.getItem() instanceof ItemSlashBlade) {
            matrixStack.pushPose();
            if (model.hasWaistPositioningModel(HumanoidArm.LEFT)) {
                model.translateToPositioningWaist(HumanoidArm.LEFT, matrixStack);
            } else {
                matrixStack.translate(0.25, 0.85, 0.0);
                matrixStack.mulPose(Axis.XP.rotationDegrees(-20.0f));
            }
            matrixStack.translate(0.0, 0.0, -0.5);
            matrixStack.scale(0.007f, 0.007f, 0.007f);
            matrixStack.mulPose(Axis.YP.rotationDegrees(90.0f));
            if (stack.isEmpty()) {
                return;
            }
            stack.getCapability(CapabilitySlashBlade.BLADESTATE).ifPresent(bladeState -> {
                ResourceLocation texture = bladeState.getTexture().orElse(RESOURCE_DEFAULT_TEXTURE);
                WavefrontObject obj = BladeModelManager.getInstance().getModel(bladeState.getModel().orElse(RESOURCE_DEFAULT_MODEL));
                String part = bladeState.isBroken() ? "blade_damaged" : "blade";
                BladeRenderState.renderOverrided((ItemStack)stack, (WavefrontObject)obj, (String)"sheath", (ResourceLocation)texture, (PoseStack)matrixStack, (MultiBufferSource)bufferIn, (int)lightIn);
                BladeRenderState.renderOverridedLuminous((ItemStack)stack, (WavefrontObject)obj, (String)"sheath_luminous", (ResourceLocation)texture, (PoseStack)matrixStack, (MultiBufferSource)bufferIn, (int)lightIn);
                long time = maid.level.getGameTime() - bladeState.getLastActionTime();
                if (time < 5L) {
                    float i = (float)time + partialTicks;
                    matrixStack.translate(0.0, 0.0, -71.42857142857143);
                    matrixStack.mulPose(Axis.YP.rotationDegrees(60.0f + i * 48.0f));
                    matrixStack.mulPose(Axis.XP.rotationDegrees(90.0f));
                }
                BladeRenderState.renderOverrided((ItemStack)stack, (WavefrontObject)obj, (String)part, (ResourceLocation)texture, (PoseStack)matrixStack, (MultiBufferSource)bufferIn, (int)lightIn);
                BladeRenderState.renderOverridedLuminous((ItemStack)stack, (WavefrontObject)obj, (String)(part + "_luminous"), (ResourceLocation)texture, (PoseStack)matrixStack, (MultiBufferSource)bufferIn, (int)lightIn);
            });
            matrixStack.popPose();
        }
    }

    public static void renderMaidMainhandSlashBlade(LivingEntity maid, ILocationModel model, PoseStack matrixStack, MultiBufferSource bufferIn, int lightIn, ItemStack stack, float partialTicks) {
        if (stack.getItem() instanceof ItemSlashBlade) {
            matrixStack.pushPose();
            if (!model.leftWaistBones().isEmpty()) {
                SlashBladeRender.translateToWaist(HumanoidArm.LEFT, matrixStack, model);
            } else {
                matrixStack.translate(-0.25, 1.25, 0.0);
                matrixStack.mulPose(Axis.XP.rotationDegrees(20.0f));
            }
            matrixStack.translate(0.0, 0.0, -0.7);
            matrixStack.scale(0.01f, 0.01f, 0.01f);
            matrixStack.mulPose(Axis.YP.rotationDegrees(-90.0f));
            matrixStack.mulPose(Axis.ZP.rotationDegrees(180.0f));
            if (stack.isEmpty()) {
                return;
            }
            stack.getCapability(CapabilitySlashBlade.BLADESTATE).ifPresent(bladeState -> {
                ResourceLocation texture = bladeState.getTexture().orElse(RESOURCE_DEFAULT_TEXTURE);
                WavefrontObject obj = BladeModelManager.getInstance().getModel(bladeState.getModel().orElse(RESOURCE_DEFAULT_MODEL));
                String part = bladeState.isBroken() ? "blade_damaged" : "blade";
                BladeRenderState.renderOverrided((ItemStack)stack, (WavefrontObject)obj, (String)"sheath", (ResourceLocation)texture, (PoseStack)matrixStack, (MultiBufferSource)bufferIn, (int)lightIn);
                BladeRenderState.renderOverridedLuminous((ItemStack)stack, (WavefrontObject)obj, (String)"sheath_luminous", (ResourceLocation)texture, (PoseStack)matrixStack, (MultiBufferSource)bufferIn, (int)lightIn);
                long time = maid.level.getGameTime() - bladeState.getLastActionTime();
                if (time < 5L) {
                    float i = (float)time + partialTicks;
                    matrixStack.translate(0.0, 0.0, -71.42857142857143);
                    matrixStack.mulPose(Axis.YP.rotationDegrees(60.0f + i * 48.0f));
                    matrixStack.mulPose(Axis.XP.rotationDegrees(90.0f));
                }
                BladeRenderState.renderOverrided((ItemStack)stack, (WavefrontObject)obj, (String)part, (ResourceLocation)texture, (PoseStack)matrixStack, (MultiBufferSource)bufferIn, (int)lightIn);
                BladeRenderState.renderOverridedLuminous((ItemStack)stack, (WavefrontObject)obj, (String)(part + "_luminous"), (ResourceLocation)texture, (PoseStack)matrixStack, (MultiBufferSource)bufferIn, (int)lightIn);
            });
            matrixStack.popPose();
        }
    }

    public static void renderMaidOffhandSlashBlade(BedrockModel<?> model, PoseStack matrixStack, MultiBufferSource bufferIn, int lightIn, ItemStack stack) {
        if (stack.getItem() instanceof ItemSlashBlade) {
            matrixStack.pushPose();
            if (model.hasWaistPositioningModel(HumanoidArm.RIGHT)) {
                model.translateToPositioningWaist(HumanoidArm.RIGHT, matrixStack);
            } else {
                matrixStack.translate(-0.25, 0.85, 0.0);
                matrixStack.mulPose(Axis.XP.rotationDegrees(-5.0f));
            }
            matrixStack.translate(0.0, 0.0, -0.5);
            matrixStack.scale(0.007f, 0.007f, 0.007f);
            matrixStack.mulPose(Axis.YP.rotationDegrees(90.0f));
            SlashBladeRender.renderSlashBlade(matrixStack, bufferIn, lightIn, stack);
            matrixStack.popPose();
        }
    }

    public static void renderMaidOffhandSlashBlade(ILocationModel model, PoseStack matrixStack, MultiBufferSource bufferIn, int lightIn, ItemStack stack) {
        if (stack.getItem() instanceof ItemSlashBlade) {
            matrixStack.pushPose();
            if (!model.rightWaistBones().isEmpty()) {
                SlashBladeRender.translateToWaist(HumanoidArm.RIGHT, matrixStack, model);
            } else {
                matrixStack.translate(0.25, 1.25, 0.0);
                matrixStack.mulPose(Axis.XP.rotationDegrees(5.0f));
            }
            matrixStack.translate(0.0, 0.0, -0.7);
            matrixStack.scale(0.01f, 0.01f, 0.01f);
            matrixStack.mulPose(Axis.YP.rotationDegrees(-90.0f));
            matrixStack.mulPose(Axis.ZP.rotationDegrees(180.0f));
            SlashBladeRender.renderSlashBlade(matrixStack, bufferIn, lightIn, stack);
            matrixStack.popPose();
        }
    }

    private static void translateToWaist(HumanoidArm arm, PoseStack poseStack, ILocationModel geoModel) {
        if (arm == HumanoidArm.LEFT) {
            RenderUtils.prepMatrixForLocator(poseStack, geoModel.leftWaistBones());
        } else {
            RenderUtils.prepMatrixForLocator(poseStack, geoModel.rightWaistBones());
        }
    }
}

