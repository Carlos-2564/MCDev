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
        double x = Mth.m_14139_((double)partialTick, (double)entity.f_19854_, (double)entity.m_20185_()) - entity.f_19854_;
        if (Math.sqrt(x * x + (z = Mth.m_14139_((double)partialTick, (double)entity.f_19856_, (double)entity.m_20189_()) - entity.f_19856_) * z) < 1.0E-4) {
            return 0.0;
        }
        float moveAngleDeg = MathUtil.radiansToDegrees((float)Mth.m_14136_((double)z, (double)x));
        float entityYawDeg = 90.0f - Mth.m_14177_((float)(-entity.m_5675_(partialTick)));
        float relativeAnglesDeg = Mth.m_14177_((float)(moveAngleDeg - entityYawDeg));
        return Mth.m_14089_((float)MathUtil.degreesToRadians(relativeAnglesDeg));
    }

    public static double getHorizontal(IContext<Entity> context) {
        double z;
        Entity entity = context.entity();
        float partialTick = context.animationEvent().getPartialTick();
        double x = Mth.m_14139_((double)partialTick, (double)entity.f_19854_, (double)entity.m_20185_()) - entity.f_19854_;
        if (Math.sqrt(x * x + (z = Mth.m_14139_((double)partialTick, (double)entity.f_19856_, (double)entity.m_20189_()) - entity.f_19856_) * z) < 1.0E-4) {
            return 0.0;
        }
        float moveAngleDeg = MathUtil.radiansToDegrees((float)Mth.m_14136_((double)z, (double)x));
        float entityYawDeg = 90.0f - Mth.m_14177_((float)(-entity.m_5675_(partialTick)));
        float relativeAnglesDeg = Mth.m_14177_((float)(moveAngleDeg - entityYawDeg));
        return Mth.m_14031_((float)MathUtil.degreesToRadians(relativeAnglesDeg));
    }
}

