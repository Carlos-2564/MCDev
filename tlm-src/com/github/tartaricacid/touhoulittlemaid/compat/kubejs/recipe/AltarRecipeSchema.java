/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.recipe.RecipeKey
 *  dev.latvian.mods.kubejs.recipe.component.ItemComponents
 *  dev.latvian.mods.kubejs.recipe.component.NumberComponent
 *  dev.latvian.mods.kubejs.recipe.schema.RecipeSchema
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.recipe;

import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.recipe.AltarComponent;
import dev.latvian.mods.kubejs.recipe.RecipeKey;
import dev.latvian.mods.kubejs.recipe.component.ItemComponents;
import dev.latvian.mods.kubejs.recipe.component.NumberComponent;
import dev.latvian.mods.kubejs.recipe.schema.RecipeSchema;

public interface AltarRecipeSchema {
    public static final RecipeKey<?> OUTPUT = AltarComponent.INSTANCE.key("output");
    public static final RecipeKey<?> INGREDIENTS = ItemComponents.INPUT_ARRAY.key("ingredients");
    public static final RecipeKey<Float> POWER = NumberComponent.FLOAT.key("power").optional((Object)Float.valueOf(0.2f));
    public static final RecipeSchema SCHEMA = new RecipeSchema(new RecipeKey[]{OUTPUT, INGREDIENTS, POWER});
}

