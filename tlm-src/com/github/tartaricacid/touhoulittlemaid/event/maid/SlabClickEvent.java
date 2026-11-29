/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.github.tartaricacid.touhoulittlemaid.event.maid;

import com.github.tartaricacid.touhoulittlemaid.api.event.InteractMaidEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.item.ItemSmartSlab;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public final class SlabClickEvent {
    @SubscribeEvent
    public static void onInteract(InteractMaidEvent event) {
        Player player = event.getPlayer();
        EntityMaid maid = event.getMaid();
        ItemStack stack = event.getStack();
        Item emptySmartSlab = (Item)InitItems.SMART_SLAB_EMPTY.get();
        Item maidSmartSlab = (Item)InitItems.SMART_SLAB_HAS_MAID.get();
        if (stack.m_41720_() == emptySmartSlab) {
            if (!player.m_36335_().m_41519_(emptySmartSlab)) {
                ItemStack output = maidSmartSlab.m_7968_();
                maid.setHomeModeEnable(false);
                ItemSmartSlab.storeMaidData(output, maid);
                maid.spawnExplosionParticle();
                maid.m_146870_();
                maid.m_5496_(SoundEvents.f_12277_, 1.0f, maid.f_19853_.f_46441_.m_188501_() * 0.1f + 0.9f);
                player.m_21008_(InteractionHand.MAIN_HAND, output);
                player.m_36335_().m_41524_(maidSmartSlab, 20);
            }
            event.setCanceled(true);
        }
    }
}

