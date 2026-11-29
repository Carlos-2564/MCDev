/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  javax.annotation.Nonnull
 *  javax.annotation.Nullable
 *  net.minecraft.client.renderer.LightTexture
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.resources.ResourceLocation
 *  org.joml.Matrix3f
 *  org.joml.Matrix3fc
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo;

import com.github.tartaricacid.touhoulittlemaid.compat.sodium.SodiumCompat;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.util.Color;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.animated.AnimatedGeoBone;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.animated.AnimatedGeoModel;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.render.built.GeoMesh;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.util.EModelRenderCycle;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.util.IRenderCycle;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.util.RenderUtils;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix3f;
import org.joml.Matrix3fc;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public interface IGeoRenderer<T> {
    public static final Vector3f C000 = new Vector3f();
    public static final Vector3f C100 = new Vector3f();
    public static final Vector3f C110 = new Vector3f();
    public static final Vector3f C010 = new Vector3f();
    public static final Vector3f C001 = new Vector3f();
    public static final Vector3f C101 = new Vector3f();
    public static final Vector3f C111 = new Vector3f();
    public static final Vector3f C011 = new Vector3f();
    public static final Vector3f dx = new Vector3f();
    public static final Vector3f dy = new Vector3f();
    public static final Vector3f dz = new Vector3f();
    public static final Vector3f nx = new Vector3f();
    public static final Vector3f ny = new Vector3f();
    public static final Vector3f nz = new Vector3f();

    public MultiBufferSource getCurrentRTB();

    default public void setCurrentRTB(MultiBufferSource bufferSource) {
    }

    public ResourceLocation getTextureLocation(T var1);

    default public void render(AnimatedGeoModel model, T animatable, float partialTick, RenderType type, PoseStack poseStack, @Nullable MultiBufferSource bufferSource, @Nullable VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.setCurrentRTB(bufferSource);
        this.renderEarly(animatable, poseStack, partialTick, bufferSource, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        if (bufferSource != null) {
            buffer = bufferSource.m_6299_(type);
        }
        this.renderLate(animatable, poseStack, partialTick, bufferSource, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        for (AnimatedGeoBone group : model.topLevelBones()) {
            this.renderRecursively(group, poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        }
        this.setCurrentModelRenderCycle(EModelRenderCycle.REPEATED);
    }

    default public void renderRecursively(AnimatedGeoBone bone, PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        int cubePackedLight = bone.geoBone().glow() ? LightTexture.m_109885_((int)15, (int)15) : packedLight;
        if ((bone.getScaleX() == 0.0f ? 0 : 1) + (bone.getScaleY() == 0.0f ? 0 : 1) + (bone.getScaleZ() == 0.0f ? 0 : 1) < 2) {
            return;
        }
        poseStack.m_85836_();
        RenderUtils.prepMatrixForBone(poseStack, bone);
        if (!SodiumCompat.sodiumRenderCubesOfBone(bone, poseStack, buffer, cubePackedLight, packedOverlay, red, green, blue, alpha)) {
            this.renderCubesOfBone(bone, poseStack, buffer, cubePackedLight, packedOverlay, red, green, blue, alpha);
        }
        this.renderChildBones(bone, poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        poseStack.m_85849_();
    }

    default public void renderCubesOfBone(AnimatedGeoBone bone, PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        if (bone.isHidden()) {
            return;
        }
        if (bone.cubesAreHidden()) {
            return;
        }
        GeoMesh mesh = bone.geoBone().cubes();
        for (int i = 0; i < mesh.getCubeCount(); ++i) {
            boolean mirrored;
            Matrix4f pose = poseStack.m_85850_().m_252922_();
            mesh.position(i).mulPosition((Matrix4fc)pose, C000);
            mesh.dx(i).mulDirection((Matrix4fc)pose, dx);
            mesh.dy(i).mulDirection((Matrix4fc)pose, dy);
            mesh.dz(i).mulDirection((Matrix4fc)pose, dz);
            C000.add((Vector3fc)dx, C100);
            C100.add((Vector3fc)dy, C110);
            C000.add((Vector3fc)dy, C010);
            C000.add((Vector3fc)dz, C001);
            C100.add((Vector3fc)dz, C101);
            C110.add((Vector3fc)dz, C111);
            C010.add((Vector3fc)dz, C011);
            dx.cross((Vector3fc)dy, nz).normalize();
            dy.cross((Vector3fc)dz, nx).normalize();
            dz.cross((Vector3fc)dx, ny).normalize();
            int faces = mesh.faces(i);
            boolean bl = mirrored = (faces & 0x40) != 0;
            if (RenderSystem.getModelViewMatrix().m32() != 0.0f) {
                Matrix3f normal = poseStack.m_85850_().m_252943_();
                mesh.dx(i).cross((Vector3fc)mesh.dy(i), nz);
                mesh.dy(i).cross((Vector3fc)mesh.dz(i), nx);
                mesh.dz(i).cross((Vector3fc)mesh.dx(i), ny);
                nx.mul((Matrix3fc)normal).normalize();
                ny.mul((Matrix3fc)normal).normalize();
                nz.mul((Matrix3fc)normal).normalize();
            }
            if (mirrored) {
                nx.mul(-1.0f);
                ny.mul(-1.0f);
                nz.mul(-1.0f);
            }
            if ((faces & 1) != 0) {
                buffer.m_5954_(IGeoRenderer.C101.x, IGeoRenderer.C101.y, IGeoRenderer.C101.z, red, green, blue, alpha, mesh.downU0(i), mesh.downV1(i), packedOverlay, packedLight, -IGeoRenderer.ny.x, -IGeoRenderer.ny.y, -IGeoRenderer.ny.z);
                buffer.m_5954_(IGeoRenderer.C001.x, IGeoRenderer.C001.y, IGeoRenderer.C001.z, red, green, blue, alpha, mesh.downU1(i), mesh.downV1(i), packedOverlay, packedLight, -IGeoRenderer.ny.x, -IGeoRenderer.ny.y, -IGeoRenderer.ny.z);
                buffer.m_5954_(IGeoRenderer.C000.x, IGeoRenderer.C000.y, IGeoRenderer.C000.z, red, green, blue, alpha, mesh.downU1(i), mesh.downV0(i), packedOverlay, packedLight, -IGeoRenderer.ny.x, -IGeoRenderer.ny.y, -IGeoRenderer.ny.z);
                buffer.m_5954_(IGeoRenderer.C100.x, IGeoRenderer.C100.y, IGeoRenderer.C100.z, red, green, blue, alpha, mesh.downU0(i), mesh.downV0(i), packedOverlay, packedLight, -IGeoRenderer.ny.x, -IGeoRenderer.ny.y, -IGeoRenderer.ny.z);
            }
            if ((faces & 2) != 0) {
                buffer.m_5954_(IGeoRenderer.C110.x, IGeoRenderer.C110.y, IGeoRenderer.C110.z, red, green, blue, alpha, mesh.upU0(i), mesh.upV1(i), packedOverlay, packedLight, IGeoRenderer.ny.x, IGeoRenderer.ny.y, IGeoRenderer.ny.z);
                buffer.m_5954_(IGeoRenderer.C010.x, IGeoRenderer.C010.y, IGeoRenderer.C010.z, red, green, blue, alpha, mesh.upU1(i), mesh.upV1(i), packedOverlay, packedLight, IGeoRenderer.ny.x, IGeoRenderer.ny.y, IGeoRenderer.ny.z);
                buffer.m_5954_(IGeoRenderer.C011.x, IGeoRenderer.C011.y, IGeoRenderer.C011.z, red, green, blue, alpha, mesh.upU1(i), mesh.upV0(i), packedOverlay, packedLight, IGeoRenderer.ny.x, IGeoRenderer.ny.y, IGeoRenderer.ny.z);
                buffer.m_5954_(IGeoRenderer.C111.x, IGeoRenderer.C111.y, IGeoRenderer.C111.z, red, green, blue, alpha, mesh.upU0(i), mesh.upV0(i), packedOverlay, packedLight, IGeoRenderer.ny.x, IGeoRenderer.ny.y, IGeoRenderer.ny.z);
            }
            if ((faces & 4) != 0) {
                buffer.m_5954_(IGeoRenderer.C100.x, IGeoRenderer.C100.y, IGeoRenderer.C100.z, red, green, blue, alpha, mesh.northU0(i), mesh.northV1(i), packedOverlay, packedLight, -IGeoRenderer.nz.x, -IGeoRenderer.nz.y, -IGeoRenderer.nz.z);
                buffer.m_5954_(IGeoRenderer.C000.x, IGeoRenderer.C000.y, IGeoRenderer.C000.z, red, green, blue, alpha, mesh.northU1(i), mesh.northV1(i), packedOverlay, packedLight, -IGeoRenderer.nz.x, -IGeoRenderer.nz.y, -IGeoRenderer.nz.z);
                buffer.m_5954_(IGeoRenderer.C010.x, IGeoRenderer.C010.y, IGeoRenderer.C010.z, red, green, blue, alpha, mesh.northU1(i), mesh.northV0(i), packedOverlay, packedLight, -IGeoRenderer.nz.x, -IGeoRenderer.nz.y, -IGeoRenderer.nz.z);
                buffer.m_5954_(IGeoRenderer.C110.x, IGeoRenderer.C110.y, IGeoRenderer.C110.z, red, green, blue, alpha, mesh.northU0(i), mesh.northV0(i), packedOverlay, packedLight, -IGeoRenderer.nz.x, -IGeoRenderer.nz.y, -IGeoRenderer.nz.z);
            }
            if ((faces & 8) != 0) {
                buffer.m_5954_(IGeoRenderer.C001.x, IGeoRenderer.C001.y, IGeoRenderer.C001.z, red, green, blue, alpha, mesh.southU0(i), mesh.southV1(i), packedOverlay, packedLight, IGeoRenderer.nz.x, IGeoRenderer.nz.y, IGeoRenderer.nz.z);
                buffer.m_5954_(IGeoRenderer.C101.x, IGeoRenderer.C101.y, IGeoRenderer.C101.z, red, green, blue, alpha, mesh.southU1(i), mesh.southV1(i), packedOverlay, packedLight, IGeoRenderer.nz.x, IGeoRenderer.nz.y, IGeoRenderer.nz.z);
                buffer.m_5954_(IGeoRenderer.C111.x, IGeoRenderer.C111.y, IGeoRenderer.C111.z, red, green, blue, alpha, mesh.southU1(i), mesh.southV0(i), packedOverlay, packedLight, IGeoRenderer.nz.x, IGeoRenderer.nz.y, IGeoRenderer.nz.z);
                buffer.m_5954_(IGeoRenderer.C011.x, IGeoRenderer.C011.y, IGeoRenderer.C011.z, red, green, blue, alpha, mesh.southU0(i), mesh.southV0(i), packedOverlay, packedLight, IGeoRenderer.nz.x, IGeoRenderer.nz.y, IGeoRenderer.nz.z);
            }
            if ((faces & 0x10) != 0) {
                buffer.m_5954_(IGeoRenderer.C000.x, IGeoRenderer.C000.y, IGeoRenderer.C000.z, red, green, blue, alpha, mesh.westU0(i), mesh.westV1(i), packedOverlay, packedLight, -IGeoRenderer.nx.x, -IGeoRenderer.nx.y, -IGeoRenderer.nx.z);
                buffer.m_5954_(IGeoRenderer.C001.x, IGeoRenderer.C001.y, IGeoRenderer.C001.z, red, green, blue, alpha, mesh.westU1(i), mesh.westV1(i), packedOverlay, packedLight, -IGeoRenderer.nx.x, -IGeoRenderer.nx.y, -IGeoRenderer.nx.z);
                buffer.m_5954_(IGeoRenderer.C011.x, IGeoRenderer.C011.y, IGeoRenderer.C011.z, red, green, blue, alpha, mesh.westU1(i), mesh.westV0(i), packedOverlay, packedLight, -IGeoRenderer.nx.x, -IGeoRenderer.nx.y, -IGeoRenderer.nx.z);
                buffer.m_5954_(IGeoRenderer.C010.x, IGeoRenderer.C010.y, IGeoRenderer.C010.z, red, green, blue, alpha, mesh.westU0(i), mesh.westV0(i), packedOverlay, packedLight, -IGeoRenderer.nx.x, -IGeoRenderer.nx.y, -IGeoRenderer.nx.z);
            }
            if ((faces & 0x20) == 0) continue;
            buffer.m_5954_(IGeoRenderer.C101.x, IGeoRenderer.C101.y, IGeoRenderer.C101.z, red, green, blue, alpha, mesh.eastU0(i), mesh.eastV1(i), packedOverlay, packedLight, IGeoRenderer.nx.x, IGeoRenderer.nx.y, IGeoRenderer.nx.z);
            buffer.m_5954_(IGeoRenderer.C100.x, IGeoRenderer.C100.y, IGeoRenderer.C100.z, red, green, blue, alpha, mesh.eastU1(i), mesh.eastV1(i), packedOverlay, packedLight, IGeoRenderer.nx.x, IGeoRenderer.nx.y, IGeoRenderer.nx.z);
            buffer.m_5954_(IGeoRenderer.C110.x, IGeoRenderer.C110.y, IGeoRenderer.C110.z, red, green, blue, alpha, mesh.eastU1(i), mesh.eastV0(i), packedOverlay, packedLight, IGeoRenderer.nx.x, IGeoRenderer.nx.y, IGeoRenderer.nx.z);
            buffer.m_5954_(IGeoRenderer.C111.x, IGeoRenderer.C111.y, IGeoRenderer.C111.z, red, green, blue, alpha, mesh.eastU0(i), mesh.eastV0(i), packedOverlay, packedLight, IGeoRenderer.nx.x, IGeoRenderer.nx.y, IGeoRenderer.nx.z);
        }
    }

    default public void renderChildBones(AnimatedGeoBone bone, PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        if (bone.childBonesAreHiddenToo()) {
            return;
        }
        for (AnimatedGeoBone childBone : bone.children()) {
            this.renderRecursively(childBone, poseStack, buffer, packedLight, packedOverlay, red, green, blue, alpha);
        }
    }

    default public void renderEarly(T animatable, PoseStack poseStack, float partialTick, @Nullable MultiBufferSource bufferSource, @Nullable VertexConsumer buffer, int packedLight, int packedOverlayIn, float red, float green, float blue, float alpha) {
        if (this.getCurrentModelRenderCycle() == EModelRenderCycle.INITIAL) {
            float width = this.getWidthScale(animatable);
            float height = this.getHeightScale(animatable);
            poseStack.m_85841_(width, height, width);
        }
    }

    default public void renderLate(T animatable, PoseStack poseStack, float partialTick, MultiBufferSource bufferSource, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
    }

    default public RenderType getRenderType(T animatable, float partialTick, PoseStack poseStack, @Nullable MultiBufferSource bufferSource, @Nullable VertexConsumer buffer, int packedLight, ResourceLocation texture) {
        return RenderType.m_110458_((ResourceLocation)texture);
    }

    default public Color getRenderColor(T animatable, float partialTick, PoseStack poseStack, @Nullable MultiBufferSource bufferSource, @Nullable VertexConsumer buffer, int packedLight) {
        return Color.WHITE;
    }

    @Nonnull
    default public IRenderCycle getCurrentModelRenderCycle() {
        return EModelRenderCycle.INITIAL;
    }

    default public void setCurrentModelRenderCycle(IRenderCycle cycle) {
    }

    default public float getWidthScale(T animatable) {
        return 1.0f;
    }

    default public float getHeightScale(T entity) {
        return 1.0f;
    }
}

