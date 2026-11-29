/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.HolderLookup$Provider
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.data.PackOutput
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraftforge.common.data.BlockTagsProvider
 *  net.minecraftforge.common.data.ExistingFileHelper
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.datagen.tag;

import com.github.tartaricacid.touhoulittlemaid.init.InitBlocks;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

public class TagBlock
extends BlockTagsProvider {
    public static final TagKey<Block> MAID_JUMP_FORBIDDEN_BLOCK = TagBlock.createTagKey("maid_jump_forbidden_block");
    public static final TagKey<Block> MAID_AVOID_BLOCK = TagBlock.createTagKey("maid_avoid_block");
    public static final TagKey<Block> ALTAR_TORII = TagBlock.createTagKey("altar_torii");
    public static final TagKey<Block> ALTAR_PILLAR = TagBlock.createTagKey("altar_pillar");
    public static final TagKey<Block> MAID_SNACK_STAND_BLOCK = TagBlock.createTagKey("maid_snack_stand_block");
    public static final TagKey<Block> SNACK_CABINET_FULL = TagBlock.createTagKey("snack_cabinet_full");
    public static final TagKey<Block> SNACK_CABINET_HALF = TagBlock.createTagKey("snack_cabinet_half");

    public TagBlock(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, modId, existingFileHelper);
    }

    public static TagKey<Block> createTagKey(String name) {
        return TagKey.m_203882_((ResourceKey)Registries.f_256747_, (ResourceLocation)new ResourceLocation("touhou_little_maid", name));
    }

    public static TagKey<Block> createTagKey(ResourceLocation resourceLocation) {
        return TagKey.m_203882_((ResourceKey)Registries.f_256747_, (ResourceLocation)resourceLocation);
    }

    protected void m_6577_(HolderLookup.Provider provider) {
        this.m_206424_(MAID_JUMP_FORBIDDEN_BLOCK).m_206428_(BlockTags.f_13103_).m_206428_(BlockTags.f_13039_).m_206428_(BlockTags.f_13082_);
        this.m_206424_(ALTAR_TORII).m_255179_((Object[])new Block[]{Blocks.f_50108_, Blocks.f_50504_}).m_176839_(new ResourceLocation("biomesoplenty:redwood_planks"));
        this.m_206424_(ALTAR_PILLAR).m_206428_(BlockTags.f_13106_);
        this.m_206424_(MAID_SNACK_STAND_BLOCK).m_255245_((Object)((Block)InitBlocks.SNACK_CABINET.get())).m_176841_(new ResourceLocation("kaleidoscope_cookery:table"));
        this.m_206424_(SNACK_CABINET_FULL).m_255245_((Object)Blocks.f_50145_).m_176841_(new ResourceLocation("forge:cakes")).m_176841_(new ResourceLocation("c:cakes")).m_176841_(new ResourceLocation("jmc:cakes")).m_176839_(new ResourceLocation("farmersdelight:roast_chicken_block")).m_176839_(new ResourceLocation("farmersdelight:stuffed_pumpkin_block")).m_176839_(new ResourceLocation("farmersdelight:honey_glazed_ham_block")).m_176839_(new ResourceLocation("farmersdelight:shepherds_pie_block")).m_176839_(new ResourceLocation("farmersdelight:rice_roll_medley_block"));
        this.m_206424_(SNACK_CABINET_HALF).m_176839_(new ResourceLocation("farmersdelight:apple_pie")).m_176839_(new ResourceLocation("farmersdelight:sweet_berry_cheesecake")).m_176839_(new ResourceLocation("farmersdelight:chocolate_pie")).m_176839_(new ResourceLocation("kaleidoscope_cookery:dark_cuisine")).m_176839_(new ResourceLocation("kaleidoscope_cookery:suspicious_stir_fry")).m_176839_(new ResourceLocation("kaleidoscope_cookery:slime_ball_meal")).m_176839_(new ResourceLocation("kaleidoscope_cookery:fondant_pie")).m_176839_(new ResourceLocation("kaleidoscope_cookery:dongpo_pork")).m_176839_(new ResourceLocation("kaleidoscope_cookery:fondant_spider_eye")).m_176839_(new ResourceLocation("kaleidoscope_cookery:chorus_fried_egg")).m_176839_(new ResourceLocation("kaleidoscope_cookery:braised_fish")).m_176839_(new ResourceLocation("kaleidoscope_cookery:golden_salad")).m_176839_(new ResourceLocation("kaleidoscope_cookery:spicy_chicken")).m_176839_(new ResourceLocation("kaleidoscope_cookery:yakitori")).m_176839_(new ResourceLocation("kaleidoscope_cookery:pan_seared_knight_steak")).m_176839_(new ResourceLocation("kaleidoscope_cookery:stargazy_pie")).m_176839_(new ResourceLocation("kaleidoscope_cookery:sweet_and_sour_ender_pearls")).m_176839_(new ResourceLocation("kaleidoscope_cookery:crystal_lamb_chop")).m_176839_(new ResourceLocation("kaleidoscope_cookery:blaze_lamb_chop")).m_176839_(new ResourceLocation("kaleidoscope_cookery:frost_lamb_chop")).m_176839_(new ResourceLocation("kaleidoscope_cookery:nether_style_sashimi")).m_176839_(new ResourceLocation("kaleidoscope_cookery:end_style_sashimi")).m_176839_(new ResourceLocation("kaleidoscope_cookery:desert_style_sashimi")).m_176839_(new ResourceLocation("kaleidoscope_cookery:tundra_style_sashimi")).m_176839_(new ResourceLocation("kaleidoscope_cookery:cold_style_sashimi")).m_176839_(new ResourceLocation("kaleidoscope_cookery:shengjian_mantou")).m_176839_(new ResourceLocation("kaleidoscope_cookery:candied_potato")).m_176839_(new ResourceLocation("kaleidoscope_cookery:dough_drop_soup")).m_176839_(new ResourceLocation("kaleidoscope_cookery:stuffed_tiger_skin_pepper")).m_176839_(new ResourceLocation("kaleidoscope_cookery:spicy_rabbit_head")).m_176839_(new ResourceLocation("kaleidoscope_cookery:four_joy_meatball_soup")).m_176839_(new ResourceLocation("kaleidoscope_cookery:numbing_spicy_chicken")).m_176839_(new ResourceLocation("kaleidoscope_cookery:fried_caterpillar")).m_176839_(new ResourceLocation("kaleidoscope_cookery:fried_spring_roll")).m_176839_(new ResourceLocation("kaleidoscope_cookery:spicy_blood_stew")).m_176839_(new ResourceLocation("kaleidoscope_cookery:fruit_platter")).m_176839_(new ResourceLocation("kaleidoscope_cookery:braised_pork_ribs")).m_176839_(new ResourceLocation("kaleidoscope_cookery:cold_roasted_meat")).m_176839_(new ResourceLocation("kaleidoscope_cookery:oil_splashed_fish")).m_176839_(new ResourceLocation("kaleidoscope_cookery:brown_mushroom_pot_soup")).m_176839_(new ResourceLocation("kaleidoscope_cookery:red_mushroom_pot_soup")).m_176839_(new ResourceLocation("kaleidoscope_cookery:warped_fungus_pot_soup")).m_176839_(new ResourceLocation("kaleidoscope_cookery:crimson_fungus_pot_soup")).m_176839_(new ResourceLocation("kaleidoscope_cookery:buddha_jumps_over_the_wall"));
        this.m_206424_(MAID_AVOID_BLOCK).m_206428_(MAID_SNACK_STAND_BLOCK).m_176839_(new ResourceLocation("create:mechanical_saw")).m_176839_(new ResourceLocation("create:crushing_wheel")).m_176839_(new ResourceLocation("create:crushing_wheel_controller")).m_176839_(new ResourceLocation("the_bumblezone:heavy_air")).m_176839_(new ResourceLocation("the_bumblezone:windy_air")).m_176839_(new ResourceLocation("farmersdelight:stove")).m_176839_(new ResourceLocation("twilightforest:hedge")).m_176839_(new ResourceLocation("twilightforest:fiery_block")).m_176839_(new ResourceLocation("twilightforest:knightmetal_block")).m_176839_(new ResourceLocation("alexscaves:primal_magma")).m_176839_(new ResourceLocation("alexscaves:primal_magma")).m_176839_(new ResourceLocation("mekanismgenerators:fusion_reactor_frame")).m_176839_(new ResourceLocation("mekanism:sps_casing")).m_176839_(new ResourceLocation("createaddition:barbed_wire")).m_176839_(new ResourceLocation("immersiveengineering:razor_wire")).m_176839_(new ResourceLocation("irons_spellbooks:brazier")).m_176839_(new ResourceLocation("irons_spellbooks:brazier_soul")).m_176839_(new ResourceLocation("mob_grinding_utils:spikes")).m_176839_(new ResourceLocation("mob_grinding_utils:saw"));
    }
}

