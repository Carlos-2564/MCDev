/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.functions;

import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.PhysicsManager;
import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.functions.physics.IPhysics;
import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.functions.physics.SecondOrder;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.function.entity.EntityFunction;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExecutionContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;
import net.minecraft.world.entity.Entity;
import org.apache.commons.lang3.StringUtils;

public class SecondOrderFunction
extends EntityFunction {
    @Override
    protected Object eval(ExecutionContext<IContext<Entity>> context, Function.ArgumentCollection arguments) {
        PhysicsManager manager;
        IPhysics physicsValue;
        String key = arguments.getAsString(context, 0);
        if (StringUtils.isBlank((CharSequence)key)) {
            return 0;
        }
        float input = arguments.getAsFloat(context, 1);
        int size = arguments.size();
        float frequency = 1.0f;
        float coefficient = 1.0f;
        float response = 1.0f;
        if (size >= 3) {
            frequency = arguments.getAsFloat(context, 2);
        }
        if (size >= 4) {
            coefficient = arguments.getAsFloat(context, 3);
        }
        if (size >= 5) {
            response = arguments.getAsFloat(context, 4);
        }
        if ((physicsValue = (manager = context.entity().geoInstance().getPhysicsManager()).get(key)) == null) {
            SecondOrder secondOrder = new SecondOrder(input, frequency, coefficient, response);
            manager.put(key, secondOrder);
            return Float.valueOf(input);
        }
        physicsValue.setArgs(input, frequency, coefficient, response);
        return Float.valueOf(physicsValue.getValue());
    }

    @Override
    public boolean validateArgumentSize(int size) {
        return size >= 2;
    }
}

