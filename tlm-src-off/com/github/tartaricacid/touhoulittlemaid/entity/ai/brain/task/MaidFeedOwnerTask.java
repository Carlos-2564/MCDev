/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.behavior.BehaviorUtils
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.memory.MemoryStatus
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.api.task.IFeedTask;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidCheckRateTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitTrigger;
import com.github.tartaricacid.touhoulittlemaid.util.ItemsUtil;
import com.google.common.collect.ImmutableMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.Map;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.MemoryStatus;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;

public class MaidFeedOwnerTask
extends MaidCheckRateTask {
    private static final int MAX_DELAY_TIME = 20;
    private final IFeedTask task;
    private final float walkSpeed;
    private final int closeEnoughDist;

    public MaidFeedOwnerTask(IFeedTask task, int closeEnoughDist, float walkSpeed) {
        super((Map<MemoryModuleType<?>, MemoryStatus>)ImmutableMap.of((Object)MemoryModuleType.WALK_TARGET, (Object)MemoryStatus.VALUE_ABSENT));
        this.task = task;
        this.walkSpeed = walkSpeed;
        this.closeEnoughDist = closeEnoughDist;
        this.setMaxCheckRate(20);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel worldIn, EntityMaid maid) {
        if (super.checkExtraStartConditions(worldIn, maid)) {
            LivingEntity owner = maid.getOwner();
            if (owner instanceof Player && owner.isAlive() && maid.isWithinRestriction(owner.blockPosition())) {
                if (owner.closerThan((Entity)maid, (double)this.closeEnoughDist)) {
                    return true;
                }
                BehaviorUtils.setWalkAndLookTargetMemories((LivingEntity)maid, (Entity)owner, (float)this.walkSpeed, (int)1);
            }
            return false;
        }
        return false;
    }

    protected void start(ServerLevel worldIn, EntityMaid maid, long gameTimeIn) {
        LivingEntity owner = maid.getOwner();
        if (owner instanceof Player) {
            Player player = (Player)owner;
            if (owner.isAlive()) {
                boolean dying = player.getHealth() / player.getMaxHealth() < 0.5f;
                IntArrayList lowestFoods = new IntArrayList();
                IntArrayList lowFoods = new IntArrayList();
                IntArrayList highFoods = new IntArrayList();
                CombinedInvWrapper inv = maid.getAvailableInv(true);
                ItemsUtil.findStackSlot((IItemHandler)inv, stack -> this.task.isFood((ItemStack)stack, player));
                for (int i = 0; i < inv.getSlots(); ++i) {
                    ItemStack stack2 = inv.getStackInSlot(i);
                    if (!this.task.isFood(stack2, player)) continue;
                    IFeedTask.Priority priority = this.task.getPriority(stack2, player);
                    if (priority == IFeedTask.Priority.HIGH) {
                        highFoods.add(i);
                        break;
                    }
                    if (priority == IFeedTask.Priority.LOW) {
                        lowFoods.add(i);
                        break;
                    }
                    if (!dying || priority != IFeedTask.Priority.LOWEST) continue;
                    lowestFoods.add(i);
                    break;
                }
                if (highFoods.isEmpty() && lowFoods.isEmpty() && lowestFoods.isEmpty()) {
                    return;
                }
                IntArrayList map = !highFoods.isEmpty() ? highFoods : (!lowFoods.isEmpty() ? lowFoods : lowestFoods);
                map.stream().skip(maid.getRandom().nextInt(map.size())).findFirst().ifPresent(slot -> {
                    inv.setStackInSlot(slot.intValue(), this.task.feed(inv.getStackInSlot(slot.intValue()), player));
                    maid.swing(InteractionHand.MAIN_HAND);
                    this.setNextCheckTickCount(5);
                    LivingEntity patt4305$temp = maid.getOwner();
                    if (patt4305$temp instanceof ServerPlayer) {
                        ServerPlayer serverPlayer = (ServerPlayer)patt4305$temp;
                        InitTrigger.MAID_EVENT.trigger(serverPlayer, "maid_feed_player");
                    }
                });
            }
        }
    }
}

