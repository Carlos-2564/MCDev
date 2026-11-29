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
        return TagKey.create((ResourceKey)Registries.BLOCK, (ResourceLocation)new ResourceLocation("touhou_little_maid", name));
    }

    public static TagKey<Block> createTagKey(ResourceLocation resourceLocation) {
        return TagKey.create((ResourceKey)Registries.BLOCK, (ResourceLocation)resourceLocation);
    }

    protected void addTags(HolderLookup.Provider provider) {
        this.tag(MAID_JUMP_FORBIDDEN_BLOCK).addTag(BlockTags.DOORS).addTag(BlockTags.FENCES).addTag(BlockTags.CLIMBABLE);
        this.tag(ALTAR_TORII).add((Object[])new Block[]{Blocks.RED_WOOL, Blocks.RED_CONCRETE}).addOptional(new ResourceLocation("biomesoplenty:redwood_planks"));
        this.tag(ALTAR_PILLAR).addTag(BlockTags.LOGS);
        this.tag(MAID_SNACK_STAND_BLOCK).add((Object)((Block)InitBlocks.SNACK_CABINET.get())).addOptionalTag(new ResourceLocation("kaleidoscope_cookery:table"));
        this.tag(SNACK_CABINET_FULL).add((Object)Blocks.CAKE).addOptionalTag(new ResourceLocation("forge:cakes")).addOptionalTag(new ResourceLocation("c:cakes")).addOptionalTag(new ResourceLocation("jmc:cakes")).addOptional(new ResourceLocation("farmersdelight:roast_chicken_block")).addOptional(new ResourceLocation("farmersdelight:stuffed_pumpkin_block")).addOptional(new ResourceLocation("farmersdelight:honey_glazed_ham_block")).addOptional(new ResourceLocation("farmersdelight:shepherds_pie_block")).addOptional(new ResourceLocation("farmersdelight:rice_roll_medley_block"));
        this.tag(SNACK_CABINET_HALF).addOptional(new ResourceLocation("farmersdelight:apple_pie")).addOptional(new ResourceLocation("farmersdelight:sweet_berry_cheesecake")).addOptional(new ResourceLocation("farmersdelight:chocolate_pie")).addOptional(new ResourceLocation("kaleidoscope_cookery:dark_cuisine")).addOptional(new ResourceLocation("kaleidoscope_cookery:suspicious_stir_fry")).addOptional(new ResourceLocation("kaleidoscope_cookery:slime_ball_meal")).addOptional(new ResourceLocation("kaleidoscope_cookery:fondant_pie")).addOptional(new ResourceLocation("kaleidoscope_cookery:dongpo_pork")).addOptional(new ResourceLocation("kaleidoscope_cookery:fondant_spider_eye")).addOptional(new ResourceLocation("kaleidoscope_cookery:chorus_fried_egg")).addOptional(new ResourceLocation("kaleidoscope_cookery:braised_fish")).addOptional(new ResourceLocation("kaleidoscope_cookery:golden_salad")).addOptional(new ResourceLocation("kaleidoscope_cookery:spicy_chicken")).addOptional(new ResourceLocation("kaleidoscope_cookery:yakitori")).addOptional(new ResourceLocation("kaleidoscope_cookery:pan_seared_knight_steak")).addOptional(new ResourceLocation("kaleidoscope_cookery:stargazy_pie")).addOptional(new ResourceLocation("kaleidoscope_cookery:sweet_and_sour_ender_pearls")).addOptional(new ResourceLocation("kaleidoscope_cookery:crystal_lamb_chop")).addOptional(new ResourceLocation("kaleidoscope_cookery:blaze_lamb_chop")).addOptional(new ResourceLocation("kaleidoscope_cookery:frost_lamb_chop")).addOptional(new ResourceLocation("kaleidoscope_cookery:nether_style_sashimi")).addOptional(new ResourceLocation("kaleidoscope_cookery:end_style_sashimi")).addOptional(new ResourceLocation("kaleidoscope_cookery:desert_style_sashimi")).addOptional(new ResourceLocation("kaleidoscope_cookery:tundra_style_sashimi")).addOptional(new ResourceLocation("kaleidoscope_cookery:cold_style_sashimi")).addOptional(new ResourceLocation("kaleidoscope_cookery:shengjian_mantou")).addOptional(new ResourceLocation("kaleidoscope_cookery:candied_potato")).addOptional(new ResourceLocation("kaleidoscope_cookery:dough_drop_soup")).addOptional(new ResourceLocation("kaleidoscope_cookery:stuffed_tiger_skin_pepper")).addOptional(new ResourceLocation("kaleidoscope_cookery:spicy_rabbit_head")).addOptional(new ResourceLocation("kaleidoscope_cookery:four_joy_meatball_soup")).addOptional(new ResourceLocation("kaleidoscope_cookery:numbing_spicy_chicken")).addOptional(new ResourceLocation("kaleidoscope_cookery:fried_caterpillar")).addOptional(new ResourceLocation("kaleidoscope_cookery:fried_spring_roll")).addOptional(new ResourceLocation("kaleidoscope_cookery:spicy_blood_stew")).addOptional(new ResourceLocation("kaleidoscope_cookery:fruit_platter")).addOptional(new ResourceLocation("kaleidoscope_cookery:braised_pork_ribs")).addOptional(new ResourceLocation("kaleidoscope_cookery:cold_roasted_meat")).addOptional(new ResourceLocation("kaleidoscope_cookery:oil_splashed_fish")).addOptional(new ResourceLocation("kaleidoscope_cookery:brown_mushroom_pot_soup")).addOptional(new ResourceLocation("kaleidoscope_cookery:red_mushroom_pot_soup")).addOptional(new ResourceLocation("kaleidoscope_cookery:warped_fungus_pot_soup")).addOptional(new ResourceLocation("kaleidoscope_cookery:crimson_fungus_pot_soup")).addOptional(new ResourceLocation("kaleidoscope_cookery:buddha_jumps_over_the_wall"));
        this.tag(MAID_AVOID_BLOCK).addTag(MAID_SNACK_STAND_BLOCK).addOptional(new ResourceLocation("create:mechanical_saw")).addOptional(new ResourceLocation("create:crushing_wheel")).addOptional(new ResourceLocation("create:crushing_wheel_controller")).addOptional(new ResourceLocation("the_bumblezone:heavy_air")).addOptional(new ResourceLocation("the_bumblezone:windy_air")).addOptional(new ResourceLocation("farmersdelight:stove")).addOptional(new ResourceLocation("twilightforest:hedge")).addOptional(new ResourceLocation("twilightforest:fiery_block")).addOptional(new ResourceLocation("twilightforest:knightmetal_block")).addOptional(new ResourceLocation("alexscaves:primal_magma")).addOptional(new ResourceLocation("alexscaves:primal_magma")).addOptional(new ResourceLocation("mekanismgenerators:fusion_reactor_frame")).addOptional(new ResourceLocation("mekanism:sps_casing")).addOptional(new ResourceLocation("createaddition:barbed_wire")).addOptional(new ResourceLocation("immersiveengineering:razor_wire")).addOptional(new ResourceLocation("irons_spellbooks:brazier")).addOptional(new ResourceLocation("irons_spellbooks:brazier_soul")).addOptional(new ResourceLocation("mob_grinding_utils:spikes")).addOptional(new ResourceLocation("mob_grinding_utils:saw"));
    }
}

