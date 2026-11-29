/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.block.model.BlockModel$GuiLight
 *  net.minecraft.data.PackOutput
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemDisplayContext
 *  net.minecraftforge.client.model.generators.ItemModelBuilder
 *  net.minecraftforge.client.model.generators.ItemModelProvider
 *  net.minecraftforge.client.model.generators.ModelBuilder
 *  net.minecraftforge.client.model.generators.ModelFile
 *  net.minecraftforge.client.model.generators.ModelFile$UncheckedModelFile
 *  net.minecraftforge.client.model.generators.loaders.SeparateTransformsModelBuilder
 *  net.minecraftforge.common.data.ExistingFileHelper
 *  net.minecraftforge.registries.ForgeRegistries
 */
package com.github.tartaricacid.touhoulittlemaid.datagen;

import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import java.util.Objects;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelBuilder;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.loaders.SeparateTransformsModelBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;

public class ItemModelGenerator
extends ItemModelProvider {
    public ItemModelGenerator(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, "touhou_little_maid", existingFileHelper);
    }

    protected void registerModels() {
        this.addInHandModel((Item)InitItems.HAKUREI_GOHEI.get());
        this.addInHandModel((Item)InitItems.SANAE_GOHEI.get());
        this.addInHandModel((Item)InitItems.EXTINGUISHER.get());
        this.addInHandModel((Item)InitItems.CAMERA.get());
        this.addInHandModel((Item)InitItems.MAID_BEACON.get());
        this.addInHandModel((Item)InitItems.SNACK_CABINET.get());
        this.basicItem((Item)InitItems.OWNER_CONVERSION_TOOL.get());
        this.basicItem((Item)InitItems.GOMOKU_BOARD_STATE.get());
        this.basicItem((Item)InitItems.CCHESS_BOARD_STATE.get());
        this.basicItem((Item)InitItems.WCHESS_BOARD_STATE.get());
    }

    private void addInHandModel(Item item) {
        String name = Objects.requireNonNull(ForgeRegistries.ITEMS.getKey((Object)item)).m_135815_();
        String inHandName = name + "_in_hand";
        ItemModelBuilder inventory = (ItemModelBuilder)((ItemModelBuilder)new ItemModelBuilder(this.modLoc(name), this.existingFileHelper).parent((ModelFile)new ModelFile.UncheckedModelFile("item/generated"))).texture("layer0", this.modLoc("item/" + name));
        ItemModelBuilder inHand = (ItemModelBuilder)new ItemModelBuilder(this.modLoc(name), this.existingFileHelper).parent((ModelFile)new ModelFile.UncheckedModelFile(this.modLoc("item/" + inHandName)));
        ((SeparateTransformsModelBuilder)((ItemModelBuilder)((ItemModelBuilder)this.getBuilder(name)).guiLight(BlockModel.GuiLight.FRONT)).customLoader(SeparateTransformsModelBuilder::begin)).base((ModelBuilder)inHand).perspective(ItemDisplayContext.GUI, (ModelBuilder)inventory).perspective(ItemDisplayContext.FIXED, (ModelBuilder)inventory);
    }
}

