/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.MemoryStatus
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.ItemHandlerHelper
 *  net.minecraftforge.items.ItemStackHandler
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.api.task.meal.IMaidMeal;
import com.github.tartaricacid.touhoulittlemaid.api.task.meal.MaidMealType;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidCheckRateTask;
import com.github.tartaricacid.touhoulittlemaid.entity.favorability.Type;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntitySit;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.task.meal.MaidMealManager;
import com.github.tartaricacid.touhoulittlemaid.init.InitTrigger;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityPicnicMat;
import com.github.tartaricacid.touhoulittlemaid.util.HandUtils;
import com.google.common.collect.ImmutableMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;

public class MaidHomeMealTask
extends MaidCheckRateTask {
    private static final int MAX_DELAY_TIME = 50;
    @Nullable
    private TileEntityPicnicMat tmpPicnicMat = null;
    private long handFullBubbleKey = -1L;
    private long mealEmptyBubbleKey = -1L;

    public MaidHomeMealTask() {
        super((Map<MemoryModuleType<?>, MemoryStatus>)ImmutableMap.of());
        this.setMaxCheckRate(50);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel serverLevel, EntityMaid maid) {
        BlockPos blockPos;
        BlockEntity blockEntity;
        EntitySit sit;
        if (!super.checkExtraStartConditions(serverLevel, maid)) {
            return false;
        }
        if (!maid.getFavorabilityManager().canAdd(Type.HOME_MEAL.getTypeName())) {
            return false;
        }
        Entity entity = maid.getVehicle();
        if (entity instanceof EntitySit && (sit = (EntitySit)entity).getJoyType().equals(Type.ON_HOME_MEAL.getTypeName()) && (blockEntity = serverLevel.getBlockEntity(blockPos = sit.getAssociatedBlockPos())) instanceof TileEntityPicnicMat) {
            TileEntityPicnicMat picnicMat;
            this.tmpPicnicMat = picnicMat = (TileEntityPicnicMat)blockEntity;
            return true;
        }
        return false;
    }

    protected void start(ServerLevel serverLevel, EntityMaid maid, long gameTime) {
        ItemStack handItemCopy;
        if (this.tmpPicnicMat == null) {
            return;
        }
        List<IMaidMeal> maidMeals = MaidMealManager.getMaidMeals(MaidMealType.HOME_MEAL);
        InteractionHand eanHand = InteractionHand.OFF_HAND;
        for (InteractionHand hand : HandUtils.NATIVE_HANDS) {
            if (!maid.getItemInHand(hand).isEmpty()) continue;
            eanHand = hand;
            break;
        }
        ItemStack itemInHand = maid.getItemInHand(eanHand);
        CombinedInvWrapper availableInv = maid.getAvailableBackpackInv();
        ItemStack leftoverStack = ItemHandlerHelper.insertItemStacked((IItemHandler)availableInv, (ItemStack)(handItemCopy = itemInHand.copy()), (boolean)true);
        if (!leftoverStack.isEmpty()) {
            this.handFullBubbleKey = maid.getChatBubbleManager().addTextChatBubbleIfTimeout("chat_bubble.touhou_little_maid.inner.home_meal.two_hand_is_full", this.handFullBubbleKey);
            return;
        }
        ItemStackHandler handler = this.tmpPicnicMat.getHandler();
        IntArrayList candidateFood = new IntArrayList();
        for (int i = 0; i < handler.getSlots(); ++i) {
            ItemStack stack = handler.getStackInSlot(i);
            if (stack.isEmpty()) continue;
            for (IMaidMeal maidMeal : maidMeals) {
                if (!maidMeal.canMaidEat(maid, stack, eanHand)) continue;
                candidateFood.add(i);
            }
        }
        int size = candidateFood.size();
        if (size == 0) {
            this.mealEmptyBubbleKey = maid.getChatBubbleManager().addTextChatBubbleIfTimeout("chat_bubble.touhou_little_maid.inner.home_meal.meal_is_empty", this.mealEmptyBubbleKey);
            return;
        }
        int skipCount = maid.getRandom().nextInt(size);
        InteractionHand hand = eanHand;
        candidateFood.intStream().skip(skipCount).findFirst().ifPresent(slotIndex -> {
            ItemStack outputStack = handler.extractItem(slotIndex, 1, false);
            this.tmpPicnicMat.refresh();
            maid.setItemInHand(hand, outputStack);
            ItemStack refreshItemInHand = maid.getItemInHand(hand);
            for (IMaidMeal maidMeal : maidMeals) {
                if (!maidMeal.canMaidEat(maid, refreshItemInHand, hand)) continue;
                maid.memoryHandItemStack(handItemCopy);
                maidMeal.onMaidEat(maid, refreshItemInHand, hand);
                LivingEntity patt5231$temp = maid.getOwner();
                if (patt5231$temp instanceof ServerPlayer) {
                    ServerPlayer serverPlayer = (ServerPlayer)patt5231$temp;
                    InitTrigger.MAID_EVENT.trigger(serverPlayer, "maid_picnic_eat");
                }
                return;
            }
        });
    }

    protected void stop(ServerLevel pLevel, EntityMaid pEntity, long pGameTime) {
        this.tmpPicnicMat = null;
    }
}

