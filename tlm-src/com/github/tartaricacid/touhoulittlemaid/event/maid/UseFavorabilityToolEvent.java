/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.github.tartaricacid.touhoulittlemaid.event.maid;

import com.github.tartaricacid.touhoulittlemaid.api.event.InteractMaidEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.favorability.FavorabilityManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class UseFavorabilityToolEvent {
    @SubscribeEvent
    public static void onInteract(InteractMaidEvent event) {
        EntityMaid maid = event.getMaid();
        FavorabilityManager manager = maid.getFavorabilityManager();
        ItemStack stack = event.getStack();
        Player player = event.getPlayer();
        int point = player.m_6144_() ? 1 : 64;
        boolean success = false;
        if (stack.m_41720_() == InitItems.FAVORABILITY_TOOL_ADD.get()) {
            manager.add(point);
            success = true;
        }
        if (stack.m_41720_() == InitItems.FAVORABILITY_TOOL_REDUCE.get()) {
            manager.reduceWithoutLevel(point);
            success = true;
        }
        if (stack.m_41720_() == InitItems.FAVORABILITY_TOOL_FULL.get()) {
            manager.max();
            success = true;
        }
        if (success) {
            maid.m_5496_(SoundEvents.f_12275_, 0.5f, maid.m_217043_().m_188501_() * 0.1f + 0.9f);
            event.setCanceled(true);
        }
    }
}

