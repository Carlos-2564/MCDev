/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ReferenceMap
 *  it.unimi.dsi.fastutil.objects.Object2ReferenceOpenHashMap
 *  org.jetbrains.annotations.NotNull
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.binding.variable;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.AssignableVariable;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.ExecutionContext;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.binding.ObjectBinding;
import it.unimi.dsi.fastutil.objects.Object2ReferenceMap;
import it.unimi.dsi.fastutil.objects.Object2ReferenceOpenHashMap;
import org.jetbrains.annotations.NotNull;

public class TempVariableBinding
implements ObjectBinding {
    private final Object2ReferenceMap<String, TempVariable> variableMap = new Object2ReferenceOpenHashMap();
    private int topPointer = 0;

    @Override
    public Object getProperty(String name) {
        return this.variableMap.computeIfAbsent((Object)name, k -> new TempVariable(this.topPointer++));
    }

    public void reset() {
        this.variableMap.clear();
        this.topPointer = 0;
    }

    private record TempVariable(int address) implements AssignableVariable
    {
        @Override
        public Object evaluate(@NotNull ExecutionContext<?> context) {
            return ((IContext)context.entity()).tempStorage().getTemp(this.address);
        }

        @Override
        public void assign(@NotNull ExecutionContext<?> context, Object value) {
            ((IContext)context.entity()).tempStorage().setTemp(this.address, value);
        }
    }
}

