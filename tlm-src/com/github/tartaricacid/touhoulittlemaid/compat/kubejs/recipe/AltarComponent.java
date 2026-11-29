/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  dev.latvian.mods.kubejs.item.ItemStackJS
 *  dev.latvian.mods.kubejs.recipe.RecipeJS
 *  dev.latvian.mods.kubejs.recipe.component.RecipeComponent
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.recipe;

import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.recipe.AltarOutputJS;
import com.github.tartaricacid.touhoulittlemaid.util.EntityCraftingHelper;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.latvian.mods.kubejs.item.ItemStackJS;
import dev.latvian.mods.kubejs.recipe.RecipeJS;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponent;
import net.minecraft.world.item.ItemStack;

public class AltarComponent
implements RecipeComponent<EntityCraftingHelper.Output> {
    public static final AltarComponent INSTANCE = new AltarComponent();

    public Class<?> componentClass() {
        return EntityCraftingHelper.Output.class;
    }

    public JsonElement write(RecipeJS recipe, EntityCraftingHelper.Output value) {
        return EntityCraftingHelper.writeEntityData(value);
    }

    public EntityCraftingHelper.Output read(RecipeJS recipe, Object from) {
        if (from instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject)from;
            return EntityCraftingHelper.getEntityData(jsonObject);
        }
        if (from instanceof EntityCraftingHelper.Output) {
            EntityCraftingHelper.Output output = (EntityCraftingHelper.Output)from;
            return output;
        }
        ItemStack itemStack = ItemStackJS.of((Object)from);
        if (!itemStack.m_41619_()) {
            return AltarOutputJS.item(itemStack);
        }
        throw new IllegalArgumentException("Expected JSON Output object!");
    }
}

