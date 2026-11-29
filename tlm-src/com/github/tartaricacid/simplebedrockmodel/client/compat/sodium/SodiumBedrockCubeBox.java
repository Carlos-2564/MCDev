/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack$Pose
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  me.jellysquid.mods.sodium.client.render.vertex.VertexConsumerUtils
 *  net.caffeinemc.mods.sodium.api.vertex.buffer.VertexBufferWriter
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 */
package com.github.tartaricacid.simplebedrockmodel.client.compat.sodium;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.model.BedrockCubeBox;
import com.github.tartaricacid.simplebedrockmodel.client.compat.sodium.ISodiumVertexWriter;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import me.jellysquid.mods.sodium.client.render.vertex.VertexConsumerUtils;
import net.caffeinemc.mods.sodium.api.vertex.buffer.VertexBufferWriter;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class SodiumBedrockCubeBox
extends BedrockCubeBox
implements ISodiumVertexWriter {
    public SodiumBedrockCubeBox(float texOffX, float texOffY, float x, float y, float z, float width, float height, float depth, float delta, boolean mirror, float texWidth, float texHeight) {
        super(texOffX, texOffY, x, y, z, width, height, depth, delta, mirror, texWidth, texHeight);
    }

    @Override
    public void compile(PoseStack.Pose pose, Vector3f[] normals, VertexConsumer consumer, int lightmap, int overlay, float r, float g, float b, float a) {
        VertexBufferWriter writer = VertexConsumerUtils.convertOrLog((VertexConsumer)consumer);
        if (writer == null) {
            super.compile(pose, normals, consumer, lightmap, overlay, r, g, b, a);
            return;
        }
        Matrix4f matrix4f = pose.m_252922_();
        this.prepareVertices(matrix4f);
        this.prepareNormals(normals);
        int color = (int)(a * 255.0f) << 24 | (int)(b * 255.0f) << 16 | (int)(g * 255.0f) << 8 | (int)(r * 255.0f);
        int vertexCount = 0;
        long ptr = SCRATCH_BUFFER;
        for (int i = 0; i < 6; ++i) {
            this.emitVertex(ptr, SodiumBedrockCubeBox.VERTICES[SodiumBedrockCubeBox.VERTEX_ORDER[i][0]].x, SodiumBedrockCubeBox.VERTICES[SodiumBedrockCubeBox.VERTEX_ORDER[i][0]].y, SodiumBedrockCubeBox.VERTICES[SodiumBedrockCubeBox.VERTEX_ORDER[i][0]].z, color, this.uvs[this.uvOrder[i][1]], this.uvs[this.uvOrder[i][2]], overlay, lightmap, NORMALS[i]);
            this.emitVertex(ptr += 36L, SodiumBedrockCubeBox.VERTICES[SodiumBedrockCubeBox.VERTEX_ORDER[i][1]].x, SodiumBedrockCubeBox.VERTICES[SodiumBedrockCubeBox.VERTEX_ORDER[i][1]].y, SodiumBedrockCubeBox.VERTICES[SodiumBedrockCubeBox.VERTEX_ORDER[i][1]].z, color, this.uvs[this.uvOrder[i][0]], this.uvs[this.uvOrder[i][2]], overlay, lightmap, NORMALS[i]);
            this.emitVertex(ptr += 36L, SodiumBedrockCubeBox.VERTICES[SodiumBedrockCubeBox.VERTEX_ORDER[i][2]].x, SodiumBedrockCubeBox.VERTICES[SodiumBedrockCubeBox.VERTEX_ORDER[i][2]].y, SodiumBedrockCubeBox.VERTICES[SodiumBedrockCubeBox.VERTEX_ORDER[i][2]].z, color, this.uvs[this.uvOrder[i][0]], this.uvs[this.uvOrder[i][3]], overlay, lightmap, NORMALS[i]);
            this.emitVertex(ptr += 36L, SodiumBedrockCubeBox.VERTICES[SodiumBedrockCubeBox.VERTEX_ORDER[i][3]].x, SodiumBedrockCubeBox.VERTICES[SodiumBedrockCubeBox.VERTEX_ORDER[i][3]].y, SodiumBedrockCubeBox.VERTICES[SodiumBedrockCubeBox.VERTEX_ORDER[i][3]].z, color, this.uvs[this.uvOrder[i][1]], this.uvs[this.uvOrder[i][3]], overlay, lightmap, NORMALS[i]);
            ptr += 36L;
            vertexCount += 4;
        }
        this.flush(writer, vertexCount);
    }
}

