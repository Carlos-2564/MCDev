/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.Containers
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.github.tartaricacid.touhoulittlemaid.event.maid;

import com.github.tartaricacid.touhoulittlemaid.api.event.InteractMaidEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitTrigger;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public final class GetExpBottleEvent {
    private static final int PER_BOTTLE_XP = 12;

    @SubscribeEvent
    public static void onInteract(InteractMaidEvent event) {
        ItemStack itemstack = event.getStack();
        Player player = event.getPlayer();
        EntityMaid maid = event.getMaid();
        Level world = event.getWorld();
        if (itemstack.m_41720_() == Items.f_42590_) {
            int count = maid.getExperience() / 12;
            if (count <= 0) {
                return;
            }
            count = player.m_20163_() ? Math.min(count, itemstack.m_41613_()) : 1;
            int costNum = 12 * count;
            maid.setExperience(maid.getExperience() - costNum);
            itemstack.m_41774_(count);
            if (!world.f_46443_) {
                ItemStack xpBottles = new ItemStack((ItemLike)Items.f_42612_, count);
                Containers.m_18992_((Level)world, (double)player.m_20185_(), (double)player.m_20186_(), (double)player.m_20189_(), (ItemStack)xpBottles);
            }
            maid.m_5496_(SoundEvents.f_12019_, 0.2f, ((world.f_46441_.m_188501_() - world.f_46441_.m_188501_()) * 0.7f + 1.0f) * 2.0f);
            if (player instanceof ServerPlayer) {
                ServerPlayer serverPlayer = (ServerPlayer)player;
                InitTrigger.MAID_EVENT.trigger(serverPlayer, "take_maid_xp");
            }
            event.setCanceled(true);
        }
    }
}

