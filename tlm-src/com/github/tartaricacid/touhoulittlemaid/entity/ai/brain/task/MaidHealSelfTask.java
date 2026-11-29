/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.MemoryStatus
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.api.task.meal.IMaidMeal;
import com.github.tartaricacid.touhoulittlemaid.api.task.meal.MaidMealType;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidCheckRateTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.task.meal.DefaultMaidHealSelfMeal;
import com.github.tartaricacid.touhoulittlemaid.entity.task.meal.MaidMealManager;
import com.github.tartaricacid.touhoulittlemaid.util.HandUtils;
import com.github.tartaricacid.touhoulittlemaid.util.ItemsUtil;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;

public class MaidHealSelfTask
extends MaidCheckRateTask {
    private static final int MAX_DELAY_TIME = 50;
    private static final int MAX_CHECK_MISSING_HEATH = 2;

    public MaidHealSelfTask() {
        super((Map<MemoryModuleType<?>, MemoryStatus>)ImmutableMap.of());
        this.setMaxCheckRate(50);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel serverLevel, EntityMaid maid) {
        if (super.checkExtraStartConditions(serverLevel, maid)) {
            float missingHealth = maid.m_21233_() - maid.m_21223_();
            return !maid.m_5803_() && maid.getTask().enableEating(maid) && missingHealth >= 2.0f;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    protected void start(ServerLevel serverLevel, EntityMaid maid, long gameTime) {
        List<IMaidMeal> maidMeals = MaidMealManager.getMaidMeals(MaidMealType.HEAL_MEAL);
        for (InteractionHand interactionHand : HandUtils.NATIVE_HANDS) {
            ItemStack itemInHand = maid.m_21120_(interactionHand);
            if (itemInHand.m_41619_()) continue;
            for (IMaidMeal maidMeal : maidMeals) {
                if (!maidMeal.canMaidEat(maid, itemInHand, interactionHand)) continue;
                maidMeal.onMaidEat(maid, itemInHand, interactionHand);
                return;
            }
        }
        InteractionHand eanHand = InteractionHand.OFF_HAND;
        for (InteractionHand hand : HandUtils.NATIVE_HANDS) {
            if (!maid.m_21120_(hand).m_41619_()) continue;
            eanHand = hand;
            break;
        }
        ItemStack itemStack = maid.m_21120_(eanHand);
        boolean hasFood = false;
        CombinedInvWrapper backpackInv = maid.getAvailableBackpackInv();
        ItemsUtil.findStackSlot((IItemHandler)backpackInv, DefaultMaidHealSelfMeal::isHealMeal);
        block3: for (int i = 0; i < backpackInv.getSlots(); ++i) {
            ItemStack stack = backpackInv.getStackInSlot(i);
            if (stack.m_41619_()) continue;
            for (IMaidMeal maidMeal : maidMeals) {
                if (!maidMeal.canMaidEat(maid, stack, eanHand)) continue;
                ItemStack foodStack = backpackInv.extractItem(i, backpackInv.getStackInSlot(i).m_41613_(), false);
                ItemStack handStack = itemStack.m_41777_();
                maid.m_21008_(eanHand, foodStack);
                ItemStack itemStack2 = maid.m_21120_(eanHand);
                maid.memoryHandItemStack(handStack);
                hasFood = true;
                break block3;
            }
        }
        if (hasFood) {
            for (IMaidMeal maidMeal : maidMeals) {
                void var7_10;
                if (!maidMeal.canMaidEat(maid, (ItemStack)var7_10, eanHand)) continue;
                maidMeal.onMaidEat(maid, (ItemStack)var7_10, eanHand);
                return;
            }
        }
    }
}

