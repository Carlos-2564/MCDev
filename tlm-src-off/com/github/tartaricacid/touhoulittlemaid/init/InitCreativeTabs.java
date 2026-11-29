/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.EnchantedBookItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.enchantment.Enchantment
 *  net.minecraft.world.item.enchantment.EnchantmentInstance
 *  net.minecraft.world.level.ItemLike
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.fml.ModList
 *  net.minecraftforge.fml.loading.FMLEnvironment
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.RegistryObject
 *  vazkii.patchouli.common.item.ItemModBook
 */
package com.github.tartaricacid.touhoulittlemaid.init;

import com.github.tartaricacid.touhoulittlemaid.block.BlockGarageKit;
import com.github.tartaricacid.touhoulittlemaid.init.InitEnchantments;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.item.ItemChair;
import com.github.tartaricacid.touhoulittlemaid.item.ItemEntityPlaceholder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import vazkii.patchouli.common.item.ItemModBook;

public class InitCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create((ResourceKey)Registries.CREATIVE_MODE_TAB, (String)"touhou_little_maid");
    public static RegistryObject<CreativeModeTab> MAIN_TAB = TABS.register("main", () -> CreativeModeTab.builder().title((Component)Component.translatable((String)"item_group.touhou_little_maid.main")).icon(() -> ((Item)InitItems.HAKUREI_GOHEI.get()).getDefaultInstance()).displayItems((par, output) -> {
        if (ModList.get().isLoaded("patchouli")) {
            output.accept(ItemModBook.forBook((ResourceLocation)new ResourceLocation("touhou_little_maid", "memorizable_gensokyo")));
        }
        output.accept((ItemLike)InitItems.MAID_SPAWN_EGG.get());
        output.accept((ItemLike)InitItems.FAIRY_SPAWN_EGG.get());
        output.accept((ItemLike)InitItems.HAKUREI_GOHEI.get());
        output.accept((ItemLike)InitItems.SANAE_GOHEI.get());
        output.accept((ItemLike)InitItems.POWER_POINT.get());
        output.accept((ItemLike)InitItems.SMART_SLAB_EMPTY.get());
        output.accept((ItemLike)InitItems.SMART_SLAB_INIT.get());
        output.accept((ItemLike)InitItems.MAID_BACKPACK_SMALL.get());
        output.accept((ItemLike)InitItems.MAID_BACKPACK_MIDDLE.get());
        output.accept((ItemLike)InitItems.MAID_BACKPACK_BIG.get());
        output.accept((ItemLike)InitItems.CRAFTING_TABLE_BACKPACK.get());
        output.accept((ItemLike)InitItems.ENDER_CHEST_BACKPACK.get());
        output.accept((ItemLike)InitItems.FURNACE_BACKPACK.get());
        output.accept((ItemLike)InitItems.TANK_BACKPACK.get());
        output.accept((ItemLike)InitItems.SUBSTITUTE_JIZO.get());
        output.accept((ItemLike)InitItems.ULTRAMARINE_ORB_ELIXIR.get());
        output.accept((ItemLike)InitItems.EXPLOSION_PROTECT_BAUBLE.get());
        output.accept((ItemLike)InitItems.FIRE_PROTECT_BAUBLE.get());
        output.accept((ItemLike)InitItems.PROJECTILE_PROTECT_BAUBLE.get());
        output.accept((ItemLike)InitItems.MAGIC_PROTECT_BAUBLE.get());
        output.accept((ItemLike)InitItems.FALL_PROTECT_BAUBLE.get());
        output.accept((ItemLike)InitItems.DROWN_PROTECT_BAUBLE.get());
        output.accept((ItemLike)InitItems.NIMBLE_FABRIC.get());
        output.accept((ItemLike)InitItems.ITEM_MAGNET_BAUBLE.get());
        output.accept((ItemLike)InitItems.MUTE_BAUBLE.get());
        output.accept((ItemLike)InitItems.WIRELESS_IO.get());
        output.accept((ItemLike)InitItems.TRUMPET.get());
        output.accept((ItemLike)InitItems.RED_FOX_SCROLL.get());
        output.accept((ItemLike)InitItems.WHITE_FOX_SCROLL.get());
        output.accept((ItemLike)InitItems.SERVANT_BELL.get());
        output.accept((ItemLike)InitItems.KAPPA_COMPASS.get());
        output.accept((ItemLike)InitItems.EXTINGUISHER.get());
        output.accept((ItemLike)InitItems.GOMOKU.get());
        output.accept((ItemLike)InitItems.CCHESS.get());
        output.accept((ItemLike)InitItems.WCHESS.get());
        output.accept((ItemLike)InitItems.GOMOKU_BOARD_STATE.get());
        output.accept((ItemLike)InitItems.CCHESS_BOARD_STATE.get());
        output.accept((ItemLike)InitItems.WCHESS_BOARD_STATE.get());
        output.accept((ItemLike)InitItems.KEYBOARD.get());
        output.accept((ItemLike)InitItems.BOOKSHELF.get());
        output.accept((ItemLike)InitItems.COMPUTER.get());
        output.accept((ItemLike)InitItems.FAVORABILITY_TOOL_ADD.get());
        output.accept((ItemLike)InitItems.FAVORABILITY_TOOL_REDUCE.get());
        output.accept((ItemLike)InitItems.FAVORABILITY_TOOL_FULL.get());
        output.accept((ItemLike)InitItems.CAMERA.get());
        output.accept((ItemLike)InitItems.PHOTO.get());
        output.accept((ItemLike)InitItems.FILM.get());
        output.accept((ItemLike)InitItems.CHISEL.get());
        output.accept((ItemLike)InitItems.MAID_BED.get());
        output.accept((ItemLike)InitItems.PICNIC_BASKET.get());
        output.accept((ItemLike)InitItems.MAID_BEACON.get());
        output.accept((ItemLike)InitItems.SNACK_CABINET.get());
        output.accept((ItemLike)InitItems.SHRINE.get());
        output.accept((ItemLike)InitItems.MODEL_SWITCHER.get());
        output.accept((ItemLike)InitItems.CHAIR_SHOW.get());
        output.accept((ItemLike)InitItems.BROOM.get());
        output.accept((ItemLike)InitItems.SCARECROW.get());
        output.accept((ItemLike)InitItems.ENTITY_ID_COPY.get());
        output.accept((ItemLike)InitItems.OWNER_CONVERSION_TOOL.get());
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ItemEntityPlaceholder.fillItemCategory(output);
        }
        output.accept(InitCreativeTabs.getEnchantmentBook(InitEnchantments.IMPEDING));
        output.accept(InitCreativeTabs.getEnchantmentBook(InitEnchantments.SPEEDY));
        output.accept(InitCreativeTabs.getEnchantmentBook(InitEnchantments.ENDERS_ENDER));
    }).build());
    public static RegistryObject<CreativeModeTab> GARAGE_KIT_TAB = TABS.register("chair", () -> CreativeModeTab.builder().title((Component)Component.translatable((String)"item_group.touhou_little_maid.chair")).icon(() -> ((Item)InitItems.CHAIR.get()).getDefaultInstance()).displayItems((par, output) -> {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ItemChair.fillItemCategory(output);
        }
    }).build());
    public static RegistryObject<CreativeModeTab> CHAIR_TAB = TABS.register("garage_kit", () -> CreativeModeTab.builder().title((Component)Component.translatable((String)"item_group.touhou_little_maid.garage_kit")).icon(() -> ((Item)InitItems.GARAGE_KIT.get()).getDefaultInstance()).displayItems((par, output) -> {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            BlockGarageKit.fillItemCategory(output);
        }
    }).build());

    private static ItemStack getEnchantmentBook(RegistryObject<Enchantment> registryObject) {
        Enchantment enchantment = (Enchantment)registryObject.get();
        EnchantmentInstance instance = new EnchantmentInstance(enchantment, enchantment.getMaxLevel());
        return EnchantedBookItem.createForEnchantment((EnchantmentInstance)instance);
    }
}

