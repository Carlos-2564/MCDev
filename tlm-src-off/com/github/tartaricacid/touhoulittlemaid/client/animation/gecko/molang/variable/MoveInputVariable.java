/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.variable;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.util.MathUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class MoveInputVariable {
    public static double getVertical(IContext<Entity> context) {
        double z;
        Entity entity = context.entity();
        float partialTick = context.animationEvent().getPartialTick();
        double x = Mth.lerp((double)partialTick, (double)entity.xo, (double)entity.getX()) - entity.xo;
        if (Math.sqrt(x * x + (z = Mth.lerp((double)partialTick, (double)entity.zo, (double)entity.getZ()) - entity.zo) * z) < 1.0E-4) {
            return 0.0;
        }
        float moveAngleDeg = MathUtil.radiansToDegrees((float)Mth.atan2((double)z, (double)x));
        float entityYawDeg = 90.0f - Mth.wrapDegrees((float)(-entity.getViewYRot(partialTick)));
        float relativeAnglesDeg = Mth.wrapDegrees((float)(moveAngleDeg - entityYawDeg));
        return Mth.cos((float)MathUtil.degreesToRadians(relativeAnglesDeg));
    }

    public static double getHorizontal(IContext<Entity> context) {
        double z;
        Entity entity = context.entity();
        float partialTick = context.animationEvent().getPartialTick();
        double x = Mth.lerp((double)partialTick, (double)entity.xo, (double)entity.getX()) - entity.xo;
        if (Math.sqrt(x * x + (z = Mth.lerp((double)partialTick, (double)entity.zo, (double)entity.getZ()) - entity.zo) * z) < 1.0E-4) {
            return 0.0;
        }
        float moveAngleDeg = MathUtil.radiansToDegrees((float)Mth.atan2((double)z, (double)x));
        float entityYawDeg = 90.0f - Mth.wrapDegrees((float)(-entity.getViewYRot(partialTick)));
        float relativeAnglesDeg = Mth.wrapDegrees((float)(moveAngleDeg - entityYawDeg));
        return Mth.sin((float)MathUtil.degreesToRadians(relativeAnglesDeg));
    }
}

