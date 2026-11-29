/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.HolderLookup$Provider
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.data.PackOutput
 *  net.minecraft.data.tags.ItemTagsProvider
 *  net.minecraft.data.tags.TagsProvider$TagLookup
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.block.Block
 *  net.minecraftforge.common.data.ExistingFileHelper
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.datagen.tag;

import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

public class TagItem
extends ItemTagsProvider {
    public static final TagKey<Item> MAID_TAMED_ITEM = TagItem.createTagKey("maid_tamed_item");
    public static final TagKey<Item> MAID_MENDING_BLOCKLIST_ITEM = TagItem.createTagKey("maid_mending_blocklist_item");
    public static final TagKey<Item> MAID_VANISHING_BLOCKLIST_ITEM = TagItem.createTagKey("maid_vanishing_blocklist_item");
    public static final TagKey<Item> MAID_EAT_BLOCKLIST_ITEM = TagItem.createTagKey("maid_eat_blocklist_item");

    public TagItem(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagsProvider.TagLookup<Block>> pBlockTags, String modId, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, modId, existingFileHelper);
    }

    public static TagKey<Item> createTagKey(String name) {
        return TagKey.create((ResourceKey)Registries.ITEM, (ResourceLocation)new ResourceLocation("touhou_little_maid", name));
    }

    public static TagKey<Item> createTagKey(ResourceLocation resourceLocation) {
        return TagKey.create((ResourceKey)Registries.ITEM, (ResourceLocation)resourceLocation);
    }

    protected void addTags(HolderLookup.Provider provider) {
        this.tag(MAID_TAMED_ITEM).add((Object)Items.CAKE).addOptionalTag(new ResourceLocation("forge:cakes")).addOptionalTag(new ResourceLocation("c:cakes")).addOptionalTag(new ResourceLocation("jmc:cakes")).addOptional(new ResourceLocation("kawaiidishes:cheese_cake")).addOptional(new ResourceLocation("kawaiidishes:honey_cheese_cake")).addOptional(new ResourceLocation("kawaiidishes:chocolate_cheese_cake")).addOptional(new ResourceLocation("kawaiidishes:piece_of_cake")).addOptional(new ResourceLocation("kawaiidishes:piece_of_cheesecake")).addOptional(new ResourceLocation("kawaiidishes:piece_of_chocolate_cheesecake")).addOptional(new ResourceLocation("kawaiidishes:piece_of_honey_cheesecake"));
        this.tag(MAID_MENDING_BLOCKLIST_ITEM).add((Object)((Item)InitItems.ULTRAMARINE_ORB_ELIXIR.get()));
        this.tag(MAID_VANISHING_BLOCKLIST_ITEM).add((Object)((Item)InitItems.ULTRAMARINE_ORB_ELIXIR.get()));
        this.tag(MAID_EAT_BLOCKLIST_ITEM).addOptional(new ResourceLocation("kaleidoscope_cookery:red_chili")).addOptional(new ResourceLocation("kaleidoscope_cookery:green_chili"));
    }
}

