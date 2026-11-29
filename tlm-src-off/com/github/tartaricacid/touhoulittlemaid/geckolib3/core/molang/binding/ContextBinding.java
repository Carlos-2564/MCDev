/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ReferenceOpenHashMap
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.TamableAnimal
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockBehaviour
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.binding;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.IValueEvaluator;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.LambdaVariable;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.block.AbstractBlockVariable;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.block.BlockStateVariable;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.block.BlockVariable;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.entity.EntityVariable;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.entity.LivingEntityVariable;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.entity.MaidEntityVariable;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.entity.MobEntityVariable;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.entity.TamableEntityVariable;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.item.ItemStackVariable;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.item.ItemVariable;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.Function;
import com.github.tartaricacid.touhoulittlemaid.molang.runtime.binding.ObjectBinding;
import it.unimi.dsi.fastutil.objects.Object2ReferenceOpenHashMap;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class ContextBinding
implements ObjectBinding {
    private final Object2ReferenceOpenHashMap<String, Object> bindings = new Object2ReferenceOpenHashMap();

    @Override
    public Object getProperty(String name) {
        return this.bindings.get((Object)name);
    }

    public void function(String name, Function function) {
        this.bindings.put((Object)name, (Object)function);
    }

    public void constValue(String name, Object value) {
        this.bindings.put((Object)name, value);
    }

    public void var(String name, IValueEvaluator<?, IContext<Object>> evaluator) {
        this.bindings.put((Object)name, new LambdaVariable<Object>(evaluator));
    }

    public void entityVar(String name, IValueEvaluator<?, IContext<Entity>> evaluator) {
        this.bindings.put((Object)name, (Object)new EntityVariable(evaluator));
    }

    public void livingEntityVar(String name, IValueEvaluator<?, IContext<LivingEntity>> evaluator) {
        this.bindings.put((Object)name, (Object)new LivingEntityVariable(evaluator));
    }

    public void mobEntityVar(String name, IValueEvaluator<?, IContext<Mob>> evaluator) {
        this.bindings.put((Object)name, (Object)new MobEntityVariable(evaluator));
    }

    public void tamableEntityVar(String name, IValueEvaluator<?, IContext<TamableAnimal>> evaluator) {
        this.bindings.put((Object)name, (Object)new TamableEntityVariable(evaluator));
    }

    public void maidEntityVar(String name, IValueEvaluator<?, IContext<EntityMaid>> evaluator) {
        this.bindings.put((Object)name, (Object)new MaidEntityVariable(evaluator));
    }

    public void itemVar(String name, IValueEvaluator<?, IContext<Item>> evaluator) {
        this.bindings.put((Object)name, (Object)new ItemVariable(evaluator));
    }

    public void itemStackVar(String name, IValueEvaluator<?, IContext<ItemStack>> evaluator) {
        this.bindings.put((Object)name, (Object)new ItemStackVariable(evaluator));
    }

    public void blockStateVar(String name, IValueEvaluator<?, IContext<BlockState>> evaluator) {
        this.bindings.put((Object)name, (Object)new BlockStateVariable(evaluator));
    }

    public void blockVar(String name, IValueEvaluator<?, IContext<Block>> evaluator) {
        this.bindings.put((Object)name, (Object)new BlockVariable(evaluator));
    }

    public void abstractBlockVar(String name, IValueEvaluator<?, IContext<BlockBehaviour>> evaluator) {
        this.bindings.put((Object)name, (Object)new AbstractBlockVariable(evaluator));
    }
}

