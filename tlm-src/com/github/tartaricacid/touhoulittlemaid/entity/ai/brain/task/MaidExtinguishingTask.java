/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.TamableAnimal
 *  net.minecraft.world.entity.ai.Brain
 *  net.minecraft.world.entity.ai.behavior.BehaviorUtils
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.MemoryStatus
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidCheckRateTask;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityExtinguishingAgent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class MaidExtinguishingTask
extends MaidCheckRateTask {
    private static final int MAX_DELAY_TIME = 12;
    private final float speed;

    public MaidExtinguishingTask(float speed) {
        super((Map<MemoryModuleType<?>, MemoryStatus>)ImmutableMap.of());
        this.speed = speed;
        this.setMaxCheckRate(12);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel worldIn, EntityMaid owner) {
        return super.checkExtraStartConditions(worldIn, owner) && this.isExtinguisher(owner.m_21205_());
    }

    protected void start(ServerLevel worldIn, EntityMaid maid, long gameTimeIn) {
        List tameableEntities;
        Level world = maid.m_9236_();
        LivingEntity owner = maid.m_269323_();
        ItemStack mainhandItem = maid.m_21205_();
        Brain<EntityMaid> brain = maid.m_6274_();
        if (owner instanceof Player && owner.m_6084_() && owner.m_6060_() && this.isExtinguisher(mainhandItem) && maid.m_21444_(owner.m_20183_())) {
            if (maid.m_19950_((Entity)owner, 2.0)) {
                brain.m_21936_(MemoryModuleType.f_26377_);
                brain.m_21936_(MemoryModuleType.f_26370_);
                world.m_7967_((Entity)new EntityExtinguishingAgent((Level)worldIn, owner.m_20182_()));
                mainhandItem.m_41622_(1, (LivingEntity)maid, m -> m.m_21190_(InteractionHand.MAIN_HAND));
                maid.m_6674_(InteractionHand.MAIN_HAND);
            } else {
                BehaviorUtils.m_22590_((LivingEntity)maid, (Entity)owner, (float)this.speed, (int)2);
            }
        }
        if (maid.m_6060_() && this.isExtinguisher(mainhandItem)) {
            world.m_7967_((Entity)new EntityExtinguishingAgent((Level)worldIn, maid.m_20182_()));
            mainhandItem.m_41622_(1, (LivingEntity)maid, m -> m.m_21190_(InteractionHand.MAIN_HAND));
            maid.m_6674_(InteractionHand.MAIN_HAND);
        }
        if (!(tameableEntities = world.m_6443_(TamableAnimal.class, maid.m_20191_().m_82377_(2.0, 1.0, 2.0), Entity::m_6060_)).isEmpty() && this.isExtinguisher(mainhandItem)) {
            world.m_7967_((Entity)new EntityExtinguishingAgent((Level)worldIn, maid.m_20182_()));
            mainhandItem.m_41622_(1, (LivingEntity)maid, m -> m.m_21190_(InteractionHand.MAIN_HAND));
            maid.m_6674_(InteractionHand.MAIN_HAND);
        }
    }

    private boolean isExtinguisher(ItemStack stack) {
        return stack.m_41720_() == InitItems.EXTINGUISHER.get();
    }
}

