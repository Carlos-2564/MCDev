/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  it.unimi.dsi.fastutil.ints.IntList
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraftforge.common.crafting.AbstractIngredient
 *  net.minecraftforge.common.crafting.CraftingHelper
 *  net.minecraftforge.common.crafting.IIngredientSerializer
 *  net.minecraftforge.fml.ModList
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.crafting;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.Objects;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.crafting.AbstractIngredient;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.IIngredientSerializer;
import net.minecraftforge.fml.ModList;
import org.jetbrains.annotations.Nullable;

public class FallbackIngredient
extends AbstractIngredient {
    public static final ResourceLocation ID = new ResourceLocation("touhou_little_maid", "fallback_ingredient");
    private final Ingredient fallbacks;

    protected FallbackIngredient(Ingredient fallbacks) {
        this.fallbacks = fallbacks;
    }

    public static FallbackIngredient of(Ingredient fallbacks) {
        return new FallbackIngredient(fallbacks);
    }

    public boolean isSimple() {
        return this.fallbacks.isSimple();
    }

    public boolean isEmpty() {
        return this.fallbacks.isEmpty();
    }

    public boolean test(@Nullable ItemStack stack) {
        return this.fallbacks.test(stack);
    }

    public ItemStack[] getItems() {
        return this.fallbacks.getItems();
    }

    public IntList getStackingIds() {
        return this.fallbacks.getStackingIds();
    }

    public IIngredientSerializer<? extends Ingredient> getSerializer() {
        return Serializer.INSTANCE;
    }

    public JsonElement toJson() {
        throw new UnsupportedOperationException("FallbackIngredient does not support datagen toJson");
    }

    public static class Serializer
    implements IIngredientSerializer<FallbackIngredient> {
        public static final Serializer INSTANCE = new Serializer();

        public FallbackIngredient parse(FriendlyByteBuf buffer) {
            ResourceLocation id = buffer.readResourceLocation();
            return new FallbackIngredient(CraftingHelper.getIngredient((ResourceLocation)id, (FriendlyByteBuf)buffer));
        }

        public void write(FriendlyByteBuf buffer, FallbackIngredient fallback) {
            Ingredient ingredient = fallback.fallbacks;
            IIngredientSerializer serializer = ingredient.getSerializer();
            ResourceLocation id = Objects.requireNonNull(CraftingHelper.getID((IIngredientSerializer)serializer));
            buffer.writeResourceLocation(id);
            serializer.write(buffer, ingredient);
        }

        public FallbackIngredient parse(JsonObject json) {
            JsonArray jsonArray = json.getAsJsonArray("fallbacks");
            for (JsonElement jsonElement : jsonArray) {
                JsonObject jsonObject = jsonElement.getAsJsonObject();
                String modId = jsonObject.get("modid").getAsString();
                if (!ModList.get().isLoaded(modId)) continue;
                Ingredient ingredient = Ingredient.fromJson((JsonElement)jsonObject.get("value"), (boolean)true);
                return new FallbackIngredient(ingredient);
            }
            return new FallbackIngredient(Ingredient.EMPTY);
        }
    }
}

