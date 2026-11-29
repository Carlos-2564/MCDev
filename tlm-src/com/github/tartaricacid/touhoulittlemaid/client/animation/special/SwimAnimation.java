/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Mob
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.special;

import com.github.tartaricacid.touhoulittlemaid.api.animation.ICustomAnimation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;

public class SwimAnimation
implements ICustomAnimation<Mob> {
    @Override
    public void setupRotations(Mob mob, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks) {
        boolean inSwimFluidType = mob.isInFluidType((type, height) -> mob.canSwimInFluidType(type));
        boolean inSwim = mob.m_20069_() || inSwimFluidType;
        float xRot = 90.0f + (inSwim ? mob.m_146909_() : 0.0f);
        float xRotLerp = Mth.m_14179_((float)mob.m_20998_(partialTicks), (float)0.0f, (float)(-xRot));
        poseStack.m_252781_(Axis.f_252529_.m_252977_(xRotLerp));
        if (mob.m_6067_()) {
            poseStack.m_252880_(0.0f, -1.0f, 0.3f);
        }
    }
}

