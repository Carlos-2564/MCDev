/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.PotionItem
 *  net.minecraft.world.level.ItemLike
 *  net.minecraftforge.event.entity.living.LivingEntityUseItemEvent$Finish
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.ItemHandlerHelper
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 */
package com.github.tartaricacid.touhoulittlemaid.event.maid;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;

@Mod.EventBusSubscriber
public class PotionItemUse {
    @SubscribeEvent
    public static void onMaidPotionItemUse(LivingEntityUseItemEvent.Finish event) {
        LivingEntity livingEntity = event.getEntity();
        if (livingEntity instanceof EntityMaid) {
            EntityMaid maid = (EntityMaid)livingEntity;
            if (event.getItem().getItem() instanceof PotionItem) {
                ItemStack potionStack = event.getItem();
                potionStack.shrink(1);
                if (!potionStack.isEmpty()) {
                    CombinedInvWrapper inv = maid.getAvailableInv(false);
                    ItemStack leftStack = ItemHandlerHelper.insertItemStacked((IItemHandler)inv, (ItemStack)new ItemStack((ItemLike)Items.GLASS_BOTTLE), (boolean)false);
                    if (!leftStack.isEmpty()) {
                        maid.spawnAtLocation(leftStack);
                    }
                    event.setResultStack(potionStack);
                } else {
                    event.setResultStack(new ItemStack((ItemLike)Items.GLASS_BOTTLE));
                }
            }
        }
    }
}

