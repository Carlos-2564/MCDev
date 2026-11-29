/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.block.HorizontalDirectionalBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.variable;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.variable.IValueEvaluator;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class LadderFacingVariable
implements IValueEvaluator<Integer, IContext<LivingEntity>> {
    @Override
    public Integer eval(IContext<LivingEntity> ctx) {
        BlockState blockState;
        Optional optionalValue;
        Optional climbablePos = ctx.entity().m_21227_();
        if (climbablePos.isPresent() && (optionalValue = (blockState = ctx.entity().m_9236_().m_8055_((BlockPos)climbablePos.get())).m_61145_((Property)HorizontalDirectionalBlock.f_54117_)).isPresent()) {
            return ((Direction)optionalValue.get()).m_122416_();
        }
        return 0;
    }
}

