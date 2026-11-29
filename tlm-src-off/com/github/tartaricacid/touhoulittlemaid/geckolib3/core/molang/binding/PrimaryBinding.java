/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ReferenceOpenHashMap
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.binding;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.binding.variable.ForeignVariableBinding;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.binding.variable.ScopedVariableBinding;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.binding.variable.TempVariableBinding;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.MathBinding;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.builtin.QueryBinding;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.binding.ObjectBinding;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.binding.StandardBindings;
import it.unimi.dsi.fastutil.objects.Object2ReferenceOpenHashMap;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

public class PrimaryBinding
implements ObjectBinding {
    protected final Object2ReferenceOpenHashMap<String, Object> bindings = new Object2ReferenceOpenHashMap();
    protected final ScopedVariableBinding scopedBinding = new ScopedVariableBinding();
    protected final ForeignVariableBinding foreignBinding = new ForeignVariableBinding();
    protected final TempVariableBinding tempBinding = new TempVariableBinding();

    public PrimaryBinding(@Nullable Map<String, ObjectBinding> extraBindings) {
        if (extraBindings != null) {
            this.bindings.putAll(extraBindings);
        }
        this.bindings.put((Object)"math", (Object)MathBinding.INSTANCE);
        this.bindings.put((Object)"query", (Object)QueryBinding.INSTANCE);
        this.bindings.put((Object)"q", (Object)QueryBinding.INSTANCE);
        this.bindings.put((Object)"loop", (Object)StandardBindings.LOOP_FUNC);
        this.bindings.put((Object)"for_each", (Object)StandardBindings.FOR_EACH_FUNC);
        this.bindings.put((Object)"variable", (Object)this.scopedBinding);
        this.bindings.put((Object)"v", (Object)this.scopedBinding);
        this.bindings.put((Object)"context", (Object)this.foreignBinding);
        this.bindings.put((Object)"c", (Object)this.foreignBinding);
        this.bindings.put((Object)"temp", (Object)this.tempBinding);
        this.bindings.put((Object)"t", (Object)this.tempBinding);
    }

    @Override
    public Object getProperty(String name) {
        return this.bindings.get((Object)name);
    }

    public void reset() {
        this.scopedBinding.reset();
        this.foreignBinding.reset();
        this.tempBinding.reset();
    }

    public void popStackFrame() {
        this.tempBinding.reset();
    }
}

