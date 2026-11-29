/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.behavior.BehaviorUtils
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.eventbus.api.EventPriority
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.github.tartaricacid.touhoulittlemaid.event.maid;

import com.github.tartaricacid.touhoulittlemaid.api.event.InteractMaidEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public final class SwitchSittingEvent {
    @SubscribeEvent(priority=EventPriority.LOWEST)
    public static void onInteractMaid(InteractMaidEvent event) {
        Player player = event.getPlayer();
        EntityMaid maid = event.getMaid();
        Level world = event.getWorld();
        if (player.m_6144_() && !player.m_21205_().m_150930_((Item)InitItems.KAPPA_COMPASS.get())) {
            maid.m_21837_(!maid.isMaidInSittingPose());
            if (maid.isMaidInSittingPose()) {
                maid.m_21573_().m_26573_();
                maid.m_6274_().m_21936_(MemoryModuleType.f_26372_);
                maid.m_6710_(null);
            }
            if (maid.m_21536_() && maid.canBrainMoving()) {
                maid.getSchedulePos().restrictTo(maid);
                BehaviorUtils.m_22617_((LivingEntity)maid, (BlockPos)maid.m_21534_(), (float)0.7f, (int)3);
            }
            maid.m_5496_(SoundEvents.f_12019_, 0.2f, ((world.f_46441_.m_188501_() - world.f_46441_.m_188501_()) * 0.7f + 1.0f) * 2.0f);
            event.setCanceled(true);
        }
    }
}

