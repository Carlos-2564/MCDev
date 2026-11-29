/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.query;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.function.entity.EntityFunction;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExecutionContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class PositionDelta
extends EntityFunction {
    @Override
    protected Object eval(ExecutionContext<IContext<Entity>> context, Function.ArgumentCollection arguments) {
        int axis = arguments.getAsInt(context, 0);
        float partialTicks = context.entity().animationEvent().getPartialTick();
        Entity entity = context.entity().entity();
        switch (axis) {
            case 0: {
                return Mth.lerp((double)partialTicks, (double)entity.xo, (double)entity.getX()) - entity.xo;
            }
            case 1: {
                return Mth.lerp((double)partialTicks, (double)entity.yo, (double)entity.getY()) - entity.yo;
            }
            case 2: {
                return Mth.lerp((double)partialTicks, (double)entity.zo, (double)entity.getZ()) - entity.zo;
            }
        }
        return null;
    }

    @Override
    public boolean validateArgumentSize(int size) {
        return size == 1;
    }
}

