/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.mojang.datafixers.util.Pair
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffectUtil
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.behavior.Behavior
 *  net.minecraft.world.entity.ai.behavior.BehaviorUtils
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.WalkTarget
 *  net.minecraft.world.food.FoodProperties
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.PotionItem
 *  net.minecraft.world.item.alchemy.PotionUtils
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.pathfinder.NodeEvaluator
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.MaidPathFindingBFS;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.inventory.handler.BaubleItemHandler;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.SpawnParticleMessage;
import com.github.tartaricacid.touhoulittlemaid.util.HandUtils;
import com.github.tartaricacid.touhoulittlemaid.util.ItemsUtil;
import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.WalkTarget;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.NodeEvaluator;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;

public class MaidBreathAirTask
extends Behavior<EntityMaid> {
    private static final int MAX_PROBABILITY = 5;
    private static final int AIR_SEARCH_RANGE = 16;

    public MaidBreathAirTask() {
        super((Map)ImmutableMap.of());
    }

    protected boolean checkExtraStartConditions(ServerLevel level, EntityMaid maid) {
        BlockPos target;
        if (maid.getSwimManager().isEatBreatheItem()) {
            return false;
        }
        if (maid.getSwimManager().isGoingToBreath() && maid.getBrain().hasMemoryValue(MemoryModuleType.WALK_TARGET) && this.givesAir(maid, target = ((WalkTarget)maid.getBrain().getMemory(MemoryModuleType.WALK_TARGET).get()).getTarget().currentBlockPosition()) && (!maid.getNavigation().isDone() || maid.blockPosition().distManhattan((Vec3i)target) <= 1)) {
            return false;
        }
        if (maid.getAirSupply() >= 100) {
            return false;
        }
        if (MobEffectUtil.hasWaterBreathing((LivingEntity)maid)) {
            return false;
        }
        if (this.hasDrownBauble(maid)) {
            return false;
        }
        return !maid.isUsingItem();
    }

    protected void start(ServerLevel level, EntityMaid maid, long gameTime) {
        if (this.eatBreatheItem(maid)) {
            return;
        }
        this.findAirPosition(level, maid);
    }

    private boolean hasDrownBauble(EntityMaid maid) {
        BaubleItemHandler maidBauble = maid.getMaidBauble();
        for (int i = 0; i < maidBauble.getSlots(); ++i) {
            if (!maidBauble.getStackInSlot(i).is((Item)InitItems.DROWN_PROTECT_BAUBLE.get())) continue;
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private boolean eatBreatheItem(EntityMaid maid) {
        for (InteractionHand interactionHand : HandUtils.NATIVE_HANDS) {
            ItemStack itemInHand = maid.getItemInHand(interactionHand);
            if (itemInHand.isEmpty() || !this.isBreatheFood(maid, itemInHand)) continue;
            this.startEatBreatheItem(maid, itemInHand, interactionHand);
            return true;
        }
        InteractionHand eanHand = InteractionHand.OFF_HAND;
        for (InteractionHand hand : HandUtils.NATIVE_HANDS) {
            if (!maid.getItemInHand(hand).isEmpty()) continue;
            eanHand = hand;
            break;
        }
        ItemStack itemStack = maid.getItemInHand(eanHand);
        boolean hasFood = false;
        CombinedInvWrapper backpackInv = maid.getAvailableBackpackInv();
        ItemsUtil.findStackSlot((IItemHandler)backpackInv, stack -> this.isBreatheFood(maid, (ItemStack)stack));
        for (int i = 0; i < backpackInv.getSlots(); ++i) {
            ItemStack stack2 = backpackInv.getStackInSlot(i);
            if (stack2.isEmpty() || !this.isBreatheFood(maid, stack2)) continue;
            ItemStack foodStack = backpackInv.extractItem(i, backpackInv.getStackInSlot(i).getCount(), false);
            ItemStack handStack = itemStack.copy();
            maid.setItemInHand(eanHand, foodStack);
            maid.memoryHandItemStack(handStack);
            ItemStack itemStack2 = maid.getItemInHand(eanHand);
            hasFood = true;
            break;
        }
        if (hasFood) {
            void var3_7;
            this.startEatBreatheItem(maid, (ItemStack)var3_7, eanHand);
        }
        return hasFood;
    }

    private void startEatBreatheItem(EntityMaid maid, ItemStack stack, InteractionHand hand) {
        maid.getSwimManager().setEatBreatheItem(true);
        FoodProperties foodProperties = stack.getFoodProperties((LivingEntity)maid);
        float total = 0.0f;
        if (foodProperties != null) {
            int nutrition = foodProperties.getNutrition();
            float saturationModifier = foodProperties.getSaturationModifier();
            total = (float)nutrition + (float)nutrition * saturationModifier * 2.0f;
        }
        maid.startUsingItem(hand);
        if ((float)maid.getRandom().nextInt(5) < total) {
            float healCount = Math.max(total / 5.0f, 1.0f);
            maid.heal(healCount);
            NetworkHandler.sendToNearby((Entity)maid, new SpawnParticleMessage(maid.getId(), SpawnParticleMessage.Type.HEAL, stack.getUseDuration()));
        }
    }

    private boolean isBreatheFood(EntityMaid maid, ItemStack stack) {
        if (stack.getItem() instanceof PotionItem) {
            List mobEffects = PotionUtils.getMobEffects((ItemStack)stack);
            if (mobEffects.isEmpty()) {
                return false;
            }
            for (MobEffectInstance effect : mobEffects) {
                if (effect.getEffect() != MobEffects.WATER_BREATHING) continue;
                return true;
            }
            return false;
        }
        FoodProperties foodProperties = stack.getFoodProperties((LivingEntity)maid);
        if (foodProperties == null) {
            return false;
        }
        List effects = foodProperties.getEffects();
        if (effects.isEmpty()) {
            return false;
        }
        for (Pair effect : effects) {
            if (((MobEffectInstance)effect.getFirst()).getEffect() != MobEffects.WATER_BREATHING) continue;
            return true;
        }
        return false;
    }

    private void findAirPosition(ServerLevel level, EntityMaid maid) {
        if (!maid.canBrainMoving()) {
            return;
        }
        NodeEvaluator nodeEvaluator = maid.getNavigation().getNodeEvaluator();
        MaidPathFindingBFS pathFinding = new MaidPathFindingBFS(nodeEvaluator, level, maid, 16.0f, 16);
        Optional<BlockPos> match = pathFinding.find(blockPos -> this.givesAir(maid, (BlockPos)blockPos));
        pathFinding.finish();
        if (match.isPresent() && maid.canPathReach(match.get())) {
            maid.getSwimManager().setGoingToBreath(true);
            BehaviorUtils.setWalkAndLookTargetMemories((LivingEntity)maid, (BlockPos)match.get(), (float)0.5f, (int)1);
            return;
        }
        BlockPos.MutableBlockPos seaLevelPos = maid.blockPosition().mutable().setY(level.getSeaLevel() + 1);
        if (this.givesAir(maid, (BlockPos)seaLevelPos) && maid.canPathReach((BlockPos)seaLevelPos)) {
            maid.getSwimManager().setGoingToBreath(true);
            BehaviorUtils.setWalkAndLookTargetMemories((LivingEntity)maid, (BlockPos)seaLevelPos, (float)0.5f, (int)1);
            return;
        }
        int seaLevelOffset = 2;
        Iterable canBreathPos = BlockPos.betweenClosed((int)(seaLevelPos.getX() - 2), (int)seaLevelPos.getY(), (int)(seaLevelPos.getZ() - 2), (int)(seaLevelPos.getX() + 2), (int)seaLevelPos.getY(), (int)(seaLevelPos.getZ() + 2));
        for (BlockPos canBreathPo : canBreathPos) {
            if (!this.givesAir(maid, canBreathPo) || !maid.canPathReach(canBreathPo)) continue;
            maid.getSwimManager().setGoingToBreath(true);
            BehaviorUtils.setWalkAndLookTargetMemories((LivingEntity)maid, (BlockPos)canBreathPo, (float)0.5f, (int)1);
            return;
        }
    }

    private boolean givesAir(EntityMaid maid, BlockPos pos) {
        Level level = maid.level;
        BlockState blockState = level.getBlockState(pos);
        boolean noFluid = level.getFluidState(pos).isEmpty() || blockState.is(Blocks.BUBBLE_COLUMN);
        return noFluid && blockState.getCollisionShape((BlockGetter)level, pos).isEmpty();
    }
}

