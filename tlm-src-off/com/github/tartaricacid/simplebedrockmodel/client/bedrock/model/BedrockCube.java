/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack$Pose
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  org.joml.Vector3f
 */
package com.github.tartaricacid.simplebedrockmodel.client.bedrock.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.joml.Vector3f;

public interface BedrockCube {
    public static final int NUM_CUBE_FACES = 6;
    public static final int VERTEX_X1_Y1_Z1 = 0;
    public static final int VERTEX_X2_Y1_Z1 = 1;
    public static final int VERTEX_X2_Y2_Z1 = 2;
    public static final int VERTEX_X1_Y2_Z1 = 3;
    public static final int VERTEX_X1_Y1_Z2 = 4;
    public static final int VERTEX_X2_Y1_Z2 = 5;
    public static final int VERTEX_X2_Y2_Z2 = 6;
    public static final int VERTEX_X1_Y2_Z2 = 7;
    public static final int[][] VERTEX_ORDER = new int[][]{{5, 4, 0, 1}, {2, 3, 7, 6}, {1, 0, 3, 2}, {4, 5, 6, 7}, {0, 4, 7, 3}, {5, 1, 2, 6}};

    public void compile(PoseStack.Pose var1, Vector3f[] var2, VertexConsumer var3, int var4, int var5, float var6, float var7, float var8, float var9);
}

