/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.github.tartaricacid.touhoulittlemaid.event.maid;

import com.github.tartaricacid.touhoulittlemaid.api.event.MaidFavorabilityLevelChangeEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.inventory.handler.BaubleItemHandler;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class MaidDropBaubleEvent {
    @SubscribeEvent
    public static void onFavorabilityLevelChange(MaidFavorabilityLevelChangeEvent event) {
        int newLevel = event.getNewLevel();
        EntityMaid maid = event.getMaid();
        if (newLevel >= 3) {
            return;
        }
        int startIndex = newLevel <= 1 ? 10 : 20;
        BaubleItemHandler maidBauble = maid.getMaidBauble();
        for (int i = startIndex; i < maidBauble.getSlots(); ++i) {
            ItemStack drop = maidBauble.extractItem(i, 1, false);
            maid.spawnAtLocation(drop);
        }
    }
}

