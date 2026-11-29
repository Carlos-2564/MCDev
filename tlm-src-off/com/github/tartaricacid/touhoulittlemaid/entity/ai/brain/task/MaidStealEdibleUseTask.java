/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.core.BlockPos
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.ai.Brain
 *  net.minecraft.world.entity.ai.behavior.Behavior
 *  net.minecraft.world.entity.ai.behavior.PositionTracker
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.MemoryStatus
 *  net.minecraft.world.entity.ai.memory.WalkTarget
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.api.block.IMaidEdibleBlock;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.edible.MaidEdibleBlockAction;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.edible.MaidEdibleBlockManager;
import com.github.tartaricacid.touhoulittlemaid.entity.favorability.Type;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.behavior.PositionTracker;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.ai.memory.WalkTarget;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;

public class MaidStealEdibleUseTask
extends Behavior<EntityMaid> {
    private final double closeEnoughDist;

    public MaidStealEdibleUseTask(double closeEnoughDist) {
        super((Map)ImmutableMap.of((Object)((MemoryModuleType)InitEntities.TARGET_POS.get()), (Object)MemoryStatus.VALUE_PRESENT, (Object)((MemoryModuleType)InitEntities.MAID_EDIBLE_BLOCK_ACTION.get()), (Object)MemoryStatus.VALUE_PRESENT));
        this.closeEnoughDist = closeEnoughDist;
    }

    protected boolean checkExtraStartConditions(ServerLevel worldIn, EntityMaid owner) {
        Brain<EntityMaid> brain = owner.getBrain();
        return brain.getMemory((MemoryModuleType)InitEntities.TARGET_POS.get()).map(targetPos -> {
            Vec3 targetV3d = targetPos.currentPosition();
            if (owner.distanceToSqr(targetV3d) > Math.pow(this.closeEnoughDist, 2.0)) {
                Optional walkTarget = brain.getMemory(MemoryModuleType.WALK_TARGET);
                if (walkTarget.isEmpty() || !((WalkTarget)walkTarget.get()).getTarget().currentPosition().equals((Object)targetV3d)) {
                    brain.eraseMemory((MemoryModuleType)InitEntities.TARGET_POS.get());
                }
                return false;
            }
            return true;
        }).orElse(false);
    }

    protected void start(ServerLevel world, EntityMaid maid, long gameTimeIn) {
        Brain<EntityMaid> brain = maid.getBrain();
        brain.getMemory((MemoryModuleType)InitEntities.TARGET_POS.get()).ifPresent(posWrapper -> brain.getMemory((MemoryModuleType)InitEntities.MAID_EDIBLE_BLOCK_ACTION.get()).ifPresent(action -> this.handle(world, maid, (PositionTracker)posWrapper, (MaidEdibleBlockAction)((Object)((Object)action)))));
    }

    private void handle(ServerLevel world, EntityMaid maid, PositionTracker posWrapper, MaidEdibleBlockAction action) {
        BlockPos blockPos = posWrapper.currentBlockPosition();
        BlockState blockState = world.getBlockState(blockPos);
        if (action == MaidEdibleBlockAction.TRY_STEAL) {
            for (IMaidEdibleBlock edibleBlock : MaidEdibleBlockManager.getEdibleBlocks()) {
                if (!edibleBlock.shouldMoveTo(maid, blockPos, blockState)) continue;
                boolean result = edibleBlock.consume(maid, blockPos, blockState);
                if (result) {
                    int points = edibleBlock.getFavorabilityPoints(maid, blockPos, blockState);
                    maid.getFavorabilityManager().apply(Type.STEAL_EDIBLE_BLOCK, points);
                    maid.swing(InteractionHand.MAIN_HAND);
                }
                maid.getBrain().eraseMemory((MemoryModuleType)InitEntities.TARGET_POS.get());
                maid.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
                return;
            }
        } else {
            CombinedInvWrapper inv = maid.getAvailableInv(true);
            for (int i = 0; i < inv.getSlots(); ++i) {
                ItemStack stack = inv.getStackInSlot(i);
                if (stack.isEmpty()) continue;
                for (IMaidEdibleBlock edibleBlock : MaidEdibleBlockManager.getEdibleBlocks()) {
                    if (!edibleBlock.canPlaceAsFood(maid, stack, i)) continue;
                    boolean result = edibleBlock.placeAsFood(maid, blockPos, stack, i);
                    if (result) {
                        maid.swing(InteractionHand.MAIN_HAND);
                    }
                    maid.getBrain().eraseMemory((MemoryModuleType)InitEntities.TARGET_POS.get());
                    maid.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
                    return;
                }
            }
        }
    }
}

