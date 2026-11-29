/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.PoseStack$Pose
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.math.Axis
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.entity.EntityRenderer
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.texture.OverlayTexture
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.joml.Matrix3f
 *  org.joml.Matrix4f
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.entity;

import com.github.tartaricacid.touhoulittlemaid.compat.oculus.OculusCompat;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.projectile.MaidFishingHook;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

@OnlyIn(value=Dist.CLIENT)
public class MaidFishingHookRenderer<T extends MaidFishingHook>
extends EntityRenderer<T> {
    private static final ResourceLocation TEXTURE_LOCATION = new ResourceLocation("textures/entity/fishing_hook.png");
    private static final RenderType RENDER_TYPE = RenderType.entityCutout((ResourceLocation)TEXTURE_LOCATION);

    public MaidFishingHookRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    public void render(T fishingHook, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        EntityMaid maid = ((MaidFishingHook)((Object)fishingHook)).getMaidOwner();
        if (maid == null) {
            return;
        }
        poseStack.pushPose();
        this.renderBobber(fishingHook, poseStack, buffer, packedLight);
        this.renderFishingLine(fishingHook, partialTicks, poseStack, buffer, maid);
        poseStack.popPose();
        super.render(fishingHook, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    protected void renderBobber(T fishingHook, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.scale(0.5f, 0.5f, 0.5f);
        poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
        poseStack.mulPose(Axis.YP.rotationDegrees(180.0f));
        PoseStack.Pose lasted = poseStack.last();
        Matrix4f lastedPose = lasted.pose();
        Matrix3f lastedNormal = lasted.normal();
        VertexConsumer consumer = buffer.getBuffer(RENDER_TYPE);
        this.vertex(consumer, lastedPose, lastedNormal, packedLight, 0.0f, 0, 0, 1);
        this.vertex(consumer, lastedPose, lastedNormal, packedLight, 1.0f, 0, 1, 1);
        this.vertex(consumer, lastedPose, lastedNormal, packedLight, 1.0f, 1, 1, 0);
        this.vertex(consumer, lastedPose, lastedNormal, packedLight, 0.0f, 1, 0, 0);
        poseStack.popPose();
    }

    protected float[] getLineColor(T fishingHook) {
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    protected void renderFishingLine(T fishingHook, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, EntityMaid maid) {
        float lerpBodyRot;
        Entity entity = maid.getVehicle();
        if (entity instanceof LivingEntity) {
            LivingEntity vehicle = (LivingEntity)entity;
            lerpBodyRot = Mth.lerp((float)partialTicks, (float)vehicle.yBodyRotO, (float)vehicle.yBodyRot) * ((float)Math.PI / 180);
        } else {
            lerpBodyRot = Mth.lerp((float)partialTicks, (float)maid.yBodyRotO, (float)maid.yBodyRot) * ((float)Math.PI / 180);
        }
        double sin = Mth.sin((float)lerpBodyRot);
        double cos = Mth.cos((float)lerpBodyRot);
        double x1 = Mth.lerp((double)partialTicks, (double)maid.xo, (double)maid.getX()) - cos * 0.35 - sin * 0.8;
        double y1 = maid.yo + (double)maid.getEyeHeight() + (maid.getY() - maid.yo) * (double)partialTicks - 0.45;
        double z1 = Mth.lerp((double)partialTicks, (double)maid.zo, (double)maid.getZ()) - sin * 0.35 + cos * 0.8;
        double x2 = Mth.lerp((double)partialTicks, (double)((MaidFishingHook)((Object)fishingHook)).xo, (double)fishingHook.getX());
        double y2 = Mth.lerp((double)partialTicks, (double)((MaidFishingHook)((Object)fishingHook)).yo, (double)fishingHook.getY()) + 0.25;
        double z2 = Mth.lerp((double)partialTicks, (double)((MaidFishingHook)((Object)fishingHook)).zo, (double)fishingHook.getZ());
        float x = (float)(x1 - x2);
        float y = (float)(y1 - y2) - 0.1875f;
        float z = (float)(z1 - z2);
        float[] colors = this.getLineColor(fishingHook);
        VertexConsumer lineConsumer = buffer.getBuffer(RenderType.lineStrip());
        PoseStack.Pose lasted = poseStack.last();
        for (int i = 0; i <= 16; ++i) {
            this.stringVertex(x, y, z, lineConsumer, lasted, this.fraction(i), this.fraction(i + 1), colors[0], colors[1], colors[2]);
        }
        if (OculusCompat.isOculusInstalled()) {
            lineConsumer.vertex(0.0, 0.0, 0.0).color(0, 0, 0, 255).normal(0.0f, 0.0f, 0.0f).endVertex();
        }
    }

    protected float fraction(int numerator) {
        return (float)numerator / 16.0f;
    }

    protected void vertex(VertexConsumer consumer, Matrix4f pose, Matrix3f normal, int lightMapUV, float pX, int pY, int pU, int pV) {
        consumer.vertex(pose, pX - 0.5f, (float)pY - 0.5f, 0.0f).color(255, 255, 255, 255).uv((float)pU, (float)pV).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(lightMapUV).normal(normal, 0.0f, 1.0f, 0.0f).endVertex();
    }

    protected static void renderPosTexture(VertexConsumer builder, Matrix4f matrix4f, Matrix3f matrix3f, int lightMapUV, float x, int y, int u, int v) {
        builder.vertex(matrix4f, x - 0.5f, (float)y - 0.5f, 0.0f).color(255, 255, 255, 255).uv((float)u, (float)v).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(lightMapUV).normal(matrix3f, 0.0f, 1.0f, 0.0f).endVertex();
    }

    protected static void vertex(VertexConsumer builder, Matrix4f matrix4f, Matrix3f matrix3f, int lightMapUV, float x, int y, int u, int v, float r, float g, float b) {
        builder.vertex(matrix4f, x - 0.5f, (float)y - 0.5f, 0.0f).color(r, g, b, 1.0f).uv((float)u, (float)v).overlayCoords(OverlayTexture.NO_OVERLAY).uv2(lightMapUV).normal(matrix3f, 0.0f, 1.0f, 0.0f).endVertex();
    }

    protected void stringVertex(float pX, float pY, float pZ, VertexConsumer consumer, PoseStack.Pose pose, float fraction1, float fraction2, float r, float g, float b) {
        float x = pX * fraction1;
        float y = pY * (fraction1 * fraction1 + fraction1) * 0.5f + 0.25f;
        float z = pZ * fraction1;
        float nx = pX * fraction2 - x;
        float ny = pY * (fraction2 * fraction2 + fraction2) * 0.5f + 0.25f - y;
        float nz = pZ * fraction2 - z;
        float sqrt = Mth.sqrt((float)(nx * nx + ny * ny + nz * nz));
        consumer.vertex(pose.pose(), x, y, z).color(r, g, b, 1.0f).normal(pose.normal(), nx /= sqrt, ny /= sqrt, nz /= sqrt).endVertex();
    }

    public ResourceLocation getTextureLocation(T pEntity) {
        return TEXTURE_LOCATION;
    }
}

