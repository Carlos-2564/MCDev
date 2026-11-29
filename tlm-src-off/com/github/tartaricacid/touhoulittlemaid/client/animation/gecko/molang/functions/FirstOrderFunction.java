/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.functions;

import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.PhysicsManager;
import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.functions.physics.FirstOrder;
import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.functions.physics.IPhysics;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.function.entity.EntityFunction;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExecutionContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;
import net.minecraft.world.entity.Entity;
import org.apache.commons.lang3.StringUtils;

public class FirstOrderFunction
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
        float response = 1.0f;
        if (size >= 3) {
            response = arguments.getAsFloat(context, 2);
        }
        if ((physicsValue = (manager = context.entity().geoInstance().getPhysicsManager()).get(key)) == null) {
            FirstOrder firstOrder = new FirstOrder(input, response);
            manager.put(key, firstOrder);
            return Float.valueOf(input);
        }
        physicsValue.setArgs(input, response, 0.0f, 0.0f);
        return Float.valueOf(physicsValue.getValue());
    }

    @Override
    public boolean validateArgumentSize(int size) {
        return size >= 2;
    }
}

