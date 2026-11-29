/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.emi.emi.api.EmiRegistry
 *  dev.emi.emi.api.recipe.EmiRecipe
 *  dev.emi.emi.api.stack.EmiIngredient
 *  dev.emi.emi.api.stack.EmiStack
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.compat.emi.altar;

import com.github.tartaricacid.touhoulittlemaid.compat.emi.altar.EmiAltarRecipe;
import com.github.tartaricacid.touhoulittlemaid.init.InitRecipes;
import com.github.tartaricacid.touhoulittlemaid.util.JERIUtil;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import java.util.List;
import net.minecraft.world.item.ItemStack;

public final class EmiAltarRecipeMaker {
    public static void registerAltarRecipes(EmiRegistry registry) {
        List allRecipesFor = registry.getRecipeManager().getAllRecipesFor(InitRecipes.ALTAR_CRAFTING);
        JERIUtil.recipeWarp(allRecipesFor, (recipeId, inputs, output, powerCost, langKey) -> {
            List<EmiIngredient> inputs1 = inputs.stream().filter(it -> !it.isEmpty()).map(EmiIngredient::of).toList();
            List<EmiStack> outputs = List.of(EmiStack.of((ItemStack)output));
            registry.addRecipe((EmiRecipe)new EmiAltarRecipe(recipeId, inputs1, outputs, powerCost, langKey));
        });
    }
}

