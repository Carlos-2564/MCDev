/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.shedaniel.math.Rectangle
 *  me.shedaniel.rei.api.client.plugins.REIClientPlugin
 *  me.shedaniel.rei.api.client.registry.category.CategoryRegistry
 *  me.shedaniel.rei.api.client.registry.display.DisplayCategory
 *  me.shedaniel.rei.api.client.registry.display.DisplayRegistry
 *  me.shedaniel.rei.api.client.registry.entry.CollapsibleEntryRegistry
 *  me.shedaniel.rei.api.client.registry.screen.ExclusionZones
 *  me.shedaniel.rei.api.client.registry.screen.ScreenRegistry
 *  me.shedaniel.rei.api.client.registry.transfer.TransferHandler
 *  me.shedaniel.rei.api.client.registry.transfer.TransferHandlerRegistry
 *  me.shedaniel.rei.api.common.category.CategoryIdentifier
 *  me.shedaniel.rei.api.common.display.Display
 *  me.shedaniel.rei.api.common.entry.EntryStack
 *  me.shedaniel.rei.api.common.entry.type.VanillaEntryTypes
 *  me.shedaniel.rei.api.common.util.EntryStacks
 *  me.shedaniel.rei.forge.REIPluginClient
 *  me.shedaniel.rei.plugin.common.BuiltinPlugin
 *  me.shedaniel.rei.plugin.common.displays.DefaultInformationDisplay
 *  net.minecraft.client.renderer.Rect2i
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 *  net.minecraftforge.registries.ForgeRegistries
 */
package com.github.tartaricacid.touhoulittlemaid.compat.rei;

import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.AbstractMaidContainerGui;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.backpack.CraftingTableBackpackContainerScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.backpack.FurnaceBackpackContainerScreen;
import com.github.tartaricacid.touhoulittlemaid.compat.rei.altar.ReiAltarRecipeCategory;
import com.github.tartaricacid.touhoulittlemaid.compat.rei.altar.ReiAltarRecipeDisplay;
import com.github.tartaricacid.touhoulittlemaid.compat.rei.altar.ReiAltarRecipeMaker;
import com.github.tartaricacid.touhoulittlemaid.compat.rei.transfer.BackpackTransferHandler;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.inventory.container.backpack.CraftingTableBackpackContainer;
import com.github.tartaricacid.touhoulittlemaid.inventory.container.backpack.FurnaceBackpackContainer;
import java.util.ArrayList;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.category.CategoryRegistry;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.client.registry.entry.CollapsibleEntryRegistry;
import me.shedaniel.rei.api.client.registry.screen.ExclusionZones;
import me.shedaniel.rei.api.client.registry.screen.ScreenRegistry;
import me.shedaniel.rei.api.client.registry.transfer.TransferHandler;
import me.shedaniel.rei.api.client.registry.transfer.TransferHandlerRegistry;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.entry.EntryStack;
import me.shedaniel.rei.api.common.entry.type.VanillaEntryTypes;
import me.shedaniel.rei.api.common.util.EntryStacks;
import me.shedaniel.rei.forge.REIPluginClient;
import me.shedaniel.rei.plugin.common.BuiltinPlugin;
import me.shedaniel.rei.plugin.common.displays.DefaultInformationDisplay;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.ForgeRegistries;

@REIPluginClient
public class MaidREIClientPlugin
implements REIClientPlugin {
    public static final CategoryIdentifier<ReiAltarRecipeDisplay> ALTAR = CategoryIdentifier.of((String)"touhou_little_maid", (String)"plugin/altar");

    public void registerCollapsibleEntries(CollapsibleEntryRegistry registry) {
        ArrayList<Item> groupItems = new ArrayList<Item>();
        groupItems.add((Item)InitItems.GARAGE_KIT.get());
        groupItems.add((Item)InitItems.CHAIR.get());
        for (Item item : groupItems) {
            ResourceLocation groupId = ForgeRegistries.ITEMS.getKey((Object)item);
            registry.group(groupId, item.m_41466_(), VanillaEntryTypes.ITEM, entryStack -> ((ItemStack)entryStack.getValue()).m_150930_(item));
        }
    }

    public void registerCategories(CategoryRegistry registry) {
        registry.add((DisplayCategory)new ReiAltarRecipeCategory());
        registry.addWorkstations(ALTAR, new EntryStack[]{EntryStacks.of((ItemLike)((ItemLike)InitItems.SANAE_GOHEI.get())), EntryStacks.of((ItemLike)((ItemLike)InitItems.HAKUREI_GOHEI.get()))});
    }

    public void registerDisplays(DisplayRegistry registry) {
        ReiAltarRecipeMaker.registerAltarRecipes(registry);
        this.registerInfoDisplay(registry);
    }

    public void registerScreens(ScreenRegistry registry) {
        registry.registerContainerClickArea(new Rectangle(213, 121, 13, 12), CraftingTableBackpackContainerScreen.class, new CategoryIdentifier[]{BuiltinPlugin.CRAFTING});
        registry.registerContainerClickArea(new Rectangle(183, 118, 28, 24), FurnaceBackpackContainerScreen.class, new CategoryIdentifier[]{BuiltinPlugin.SMELTING, BuiltinPlugin.FUEL});
    }

    public void registerTransferHandlers(TransferHandlerRegistry registry) {
        registry.register((TransferHandler)new BackpackTransferHandler(CraftingTableBackpackContainer.class, BuiltinPlugin.CRAFTING, 62, 9, 0, 61));
        registry.register((TransferHandler)new BackpackTransferHandler(FurnaceBackpackContainer.class, BuiltinPlugin.SMELTING, 61, 1, 0, 61));
        registry.register((TransferHandler)new BackpackTransferHandler(FurnaceBackpackContainer.class, BuiltinPlugin.FUEL, 62, 1, 0, 61));
    }

    public void registerExclusionZones(ExclusionZones zones) {
        zones.register(AbstractMaidContainerGui.class, screen -> {
            ArrayList<Rectangle> rectangles = new ArrayList<Rectangle>();
            for (Rect2i rect2i : screen.getExclusionArea()) {
                rectangles.add(new Rectangle(rect2i.m_110085_(), rect2i.m_110086_(), rect2i.m_110090_(), rect2i.m_110091_()));
            }
            return rectangles;
        });
    }

    private void registerInfoDisplay(DisplayRegistry registry) {
        registry.add((Display)this.getInfoDisplay((Item)InitItems.GARAGE_KIT.get(), (Component)Component.m_237115_((String)"jei.touhou_little_maid.garage_kit.info")));
    }

    private DefaultInformationDisplay getInfoDisplay(Item item, Component component) {
        return DefaultInformationDisplay.createFromEntry((EntryStack)EntryStacks.of((ItemLike)item), (Component)item.m_41466_()).line(component);
    }
}

