/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.shedaniel.rei.api.client.registry.display.DisplayRegistry
 *  me.shedaniel.rei.api.common.display.Display
 *  me.shedaniel.rei.api.common.entry.EntryIngredient
 *  me.shedaniel.rei.api.common.entry.EntryStack
 *  me.shedaniel.rei.api.common.util.EntryStacks
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.compat.rei.altar;

import com.github.tartaricacid.touhoulittlemaid.compat.rei.altar.ReiAltarRecipeDisplay;
import com.github.tartaricacid.touhoulittlemaid.init.InitRecipes;
import com.github.tartaricacid.touhoulittlemaid.util.JERIUtil;
import java.util.Arrays;
import java.util.List;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.entry.EntryStack;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.minecraft.world.item.ItemStack;

public final class ReiAltarRecipeMaker {
    public static void registerAltarRecipes(DisplayRegistry registry) {
        List allRecipesFor = registry.getRecipeManager().getAllRecipesFor(InitRecipes.ALTAR_CRAFTING);
        JERIUtil.recipeWarp(allRecipesFor, (recipeId, inputs, output, powerCost, langKey) -> {
            List<EntryIngredient> inputs1 = inputs.stream().filter(it -> !it.isEmpty()).map(ingredient -> EntryIngredient.of(Arrays.stream(ingredient.getItems()).map(EntryStacks::of).toList())).toList();
            List<EntryIngredient> outputs = List.of(EntryIngredient.of((EntryStack)EntryStacks.of((ItemStack)output)));
            registry.add((Display)new ReiAltarRecipeDisplay(recipeId, inputs1, outputs, powerCost, langKey));
        });
    }
}

