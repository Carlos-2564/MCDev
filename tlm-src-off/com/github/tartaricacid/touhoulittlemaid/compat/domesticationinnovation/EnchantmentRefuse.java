/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.Enchantment
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$EntityInteract
 *  net.minecraftforge.eventbus.api.EventPriority
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.ModList
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.registries.ForgeRegistries
 */
package com.github.tartaricacid.touhoulittlemaid.compat.domesticationinnovation;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.Map;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber
public class EnchantmentRefuse {
    private static final String DOMESTICATION_INNOVATION = "domesticationinnovation";
    private static final ResourceLocation COLLAR_TAG_ID = new ResourceLocation("domesticationinnovation", "collar_tag");
    private static final ResourceLocation UNDEAD_CURSE_ENCHANTMENT_ID = new ResourceLocation("domesticationinnovation", "undead_curse");

    @SubscribeEvent(priority=EventPriority.HIGHEST)
    public static void onInteractMaid(PlayerInteractEvent.EntityInteract event) {
        if (!ModList.get().isLoaded(DOMESTICATION_INNOVATION)) {
            return;
        }
        Entity entity = event.getTarget();
        if (!(entity instanceof EntityMaid)) {
            return;
        }
        EntityMaid maid = (EntityMaid)entity;
        if (maid.level.isClientSide) {
            return;
        }
        Player player = event.getEntity();
        if (!maid.isOwnedBy((LivingEntity)player)) {
            return;
        }
        ItemStack stack = event.getItemStack();
        ResourceLocation itemsKey = ForgeRegistries.ITEMS.getKey((Object)stack.getItem());
        if (!COLLAR_TAG_ID.equals((Object)itemsKey)) {
            return;
        }
        Map enchantments = EnchantmentHelper.getEnchantments((ItemStack)stack);
        for (Enchantment enchantment : enchantments.keySet()) {
            ResourceLocation enchantmentsKey = ForgeRegistries.ENCHANTMENTS.getKey((Object)enchantment);
            if (!UNDEAD_CURSE_ENCHANTMENT_ID.equals((Object)enchantmentsKey)) continue;
            event.setCanceled(true);
            player.sendSystemMessage((Component)Component.translatable((String)"domesticationinnovation.touhou_little_maid.enchantment.undead_curse"));
            return;
        }
    }
}

