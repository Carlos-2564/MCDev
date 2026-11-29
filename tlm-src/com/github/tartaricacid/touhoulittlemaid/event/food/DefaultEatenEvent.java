/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.ItemHandlerHelper
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 *  net.minecraftforge.registries.ForgeRegistries
 */
package com.github.tartaricacid.touhoulittlemaid.event.food;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidAfterEatEvent;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.MaidConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.util.ItemsUtil;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber
public class DefaultEatenEvent {
    @SubscribeEvent
    public static void onAfterMaidEat(MaidAfterEatEvent event) {
        ItemStack foodAfterEat = event.getFoodAfterEat();
        if (!foodAfterEat.m_41619_()) {
            EntityMaid maid;
            CombinedInvWrapper availableInv;
            ItemStack result;
            ItemStack craftingRemainingItem = foodAfterEat.getCraftingRemainingItem();
            if (craftingRemainingItem.m_41619_()) {
                String itemId = ItemsUtil.getItemId(foodAfterEat.m_41720_());
                for (List strings : (List)MaidConfig.MAID_EATEN_RETURN_CONTAINER_LIST.get()) {
                    if (!((String)strings.get(0)).equals(itemId)) continue;
                    craftingRemainingItem = DefaultEatenEvent.getItemStack((String)strings.get(1));
                    break;
                }
            }
            if (!craftingRemainingItem.m_41619_() && !(result = ItemHandlerHelper.insertItemStacked((IItemHandler)(availableInv = (maid = event.getMaid()).getAvailableInv(false)), (ItemStack)craftingRemainingItem, (boolean)false)).m_41619_()) {
                ItemEntity itemEntity = new ItemEntity(maid.f_19853_, maid.m_20185_(), maid.m_20186_(), maid.m_20189_(), craftingRemainingItem);
                maid.f_19853_.m_7967_((Entity)itemEntity);
            }
        }
    }

    private static ItemStack getItemStack(String itemId) {
        ResourceLocation resourceLocation = new ResourceLocation(itemId);
        Item value = (Item)ForgeRegistries.ITEMS.getValue(resourceLocation);
        if (value != null) {
            return new ItemStack((ItemLike)value);
        }
        TouhouLittleMaid.LOGGER.warn("Can't find item: " + itemId + ", please check your MaidEatenReturnContainerList config entry.");
        return ItemStack.f_41583_;
    }
}

