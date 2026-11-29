/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.food.FoodProperties
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.entity.task.meal;

import com.github.tartaricacid.touhoulittlemaid.api.task.meal.IMaidMeal;
import com.github.tartaricacid.touhoulittlemaid.api.task.meal.MaidMealType;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.MaidConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.event.MaidMealRegConfigEvent;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.SpawnParticleMessage;
import java.util.List;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;

public class DefaultMaidHealSelfMeal
implements IMaidMeal {
    private static final int MAX_PROBABILITY = 5;

    public static boolean isHealMeal(ItemStack stack) {
        return stack.m_41614_() && !IMaidMeal.isBlockList(stack, (List)MaidConfig.MAID_HEAL_MEALS_BLOCK_LIST.get()) && !IMaidMeal.isBlockList(stack, MaidMealRegConfigEvent.HEAL_MEAL_REGEX);
    }

    @Override
    public boolean canMaidEat(EntityMaid maid, ItemStack stack, InteractionHand hand) {
        return DefaultMaidHealSelfMeal.isHealMeal(stack);
    }

    @Override
    public void onMaidEat(EntityMaid maid, ItemStack stack, InteractionHand hand) {
        FoodProperties foodProperties = stack.getFoodProperties((LivingEntity)maid);
        if (foodProperties != null) {
            maid.getMaidBauble().fireEvent((b, s) -> {
                b.onMaidEat(maid, (ItemStack)s, stack, MaidMealType.HEAL_MEAL);
                return false;
            });
            maid.m_6672_(hand);
            int nutrition = foodProperties.m_38744_();
            float saturationModifier = foodProperties.m_38745_();
            float total = (float)nutrition + (float)nutrition * saturationModifier * 2.0f;
            if ((float)maid.m_217043_().m_188503_(5) < total) {
                float healCount = Math.max(total / 5.0f, 1.0f);
                maid.m_5634_(healCount);
                NetworkHandler.sendToNearby((Entity)maid, new SpawnParticleMessage(maid.m_19879_(), SpawnParticleMessage.Type.HEAL, stack.m_41779_()));
            }
        }
    }
}

