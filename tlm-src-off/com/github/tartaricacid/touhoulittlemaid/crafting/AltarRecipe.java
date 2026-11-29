/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Preconditions
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.NonNullList
 *  net.minecraft.core.RegistryAccess
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraft.world.item.crafting.Recipe
 *  net.minecraft.world.item.crafting.RecipeSerializer
 *  net.minecraft.world.item.crafting.RecipeType
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.ServerLevelAccessor
 *  net.minecraftforge.common.util.RecipeMatcher
 *  net.minecraftforge.registries.ForgeRegistries
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.crafting;

import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.init.InitRecipes;
import com.github.tartaricacid.touhoulittlemaid.inventory.AltarRecipeInventory;
import com.google.common.base.Preconditions;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraftforge.common.util.RecipeMatcher;
import net.minecraftforge.registries.ForgeRegistries;
import org.apache.commons.lang3.StringUtils;

public class AltarRecipe
implements Recipe<AltarRecipeInventory> {
    private final ResourceLocation id;
    private final EntityType<?> entityType;
    @Nullable
    private final CompoundTag extraData;
    private final float powerCost;
    private final NonNullList<Ingredient> inputs;
    private final boolean isItemCraft;
    private final ItemStack resultItem;
    private final Ingredient copyInput;
    @Nullable
    private final String copyTag;

    public AltarRecipe(ResourceLocation id, EntityType<?> entityType, @Nullable CompoundTag extraData, float powerCost, Ingredient copyInput, @Nullable String copyTag, Ingredient ... inputs) {
        Preconditions.checkArgument((0 < inputs.length && inputs.length <= 6 ? 1 : 0) != 0, (Object)"Ingredients count is illegal!");
        this.id = id;
        this.entityType = entityType;
        this.isItemCraft = entityType == EntityType.ITEM;
        this.resultItem = this.isItemCraft && extraData != null ? ItemStack.of((CompoundTag)extraData.getCompound("Item")) : ItemStack.EMPTY;
        this.copyInput = copyInput;
        this.copyTag = copyTag;
        this.extraData = extraData;
        this.powerCost = powerCost;
        this.inputs = NonNullList.of((Object)Ingredient.EMPTY, (Object[])this.fillInputs(inputs));
    }

    public AltarRecipe(ResourceLocation id, EntityType<?> entityType, @Nullable CompoundTag extraData, float powerCost, Ingredient ... inputs) {
        this(id, entityType, extraData, powerCost, Ingredient.EMPTY, (String)null, inputs);
    }

    public boolean matches(AltarRecipeInventory inv, Level worldIn) {
        return RecipeMatcher.findMatches(inv.getItems(), this.inputs) != null;
    }

    public ItemStack assemble(AltarRecipeInventory inv, RegistryAccess access) {
        return this.getResultItem(access).copy();
    }

    public boolean canCraftInDimensions(int width, int height) {
        return false;
    }

    public NonNullList<Ingredient> getIngredients() {
        return this.inputs;
    }

    public ItemStack getResultItem(RegistryAccess access) {
        return this.resultItem;
    }

    public ResourceLocation getId() {
        return this.id;
    }

    public RecipeSerializer<?> getSerializer() {
        return (RecipeSerializer)InitRecipes.ALTAR_RECIPE_SERIALIZER.get();
    }

    public RecipeType<?> getType() {
        return InitRecipes.ALTAR_CRAFTING;
    }

    public boolean isSpecial() {
        return true;
    }

    public ItemStack getToastSymbol() {
        return ((Item)InitItems.HAKUREI_GOHEI.get()).getDefaultInstance();
    }

    public EntityType<?> getEntityType() {
        return this.entityType;
    }

    @Nullable
    public CompoundTag getExtraData() {
        return this.extraData;
    }

    public float getPowerCost() {
        return this.powerCost;
    }

    public Ingredient getCopyInput() {
        return this.copyInput;
    }

    @Nullable
    public String getCopyTag() {
        return this.copyTag;
    }

    public void spawnOutputEntity(ServerLevel world, BlockPos pos, @Nullable AltarRecipeInventory inventory) {
        if (this.extraData != null) {
            CompoundTag nbt = this.extraData.copy();
            nbt.putString("id", Objects.requireNonNull(ForgeRegistries.ENTITY_TYPES.getKey(this.entityType)).toString());
            Entity resultEntity = EntityType.loadEntityRecursive((CompoundTag)nbt, (Level)world, e -> {
                e.moveTo((double)pos.getX(), (double)pos.getY(), (double)pos.getZ(), e.getYRot(), e.getXRot());
                this.finalizeSpawn(world, pos, (Entity)e);
                return e;
            });
            if (resultEntity != null) {
                this.finalizeSpawn(world, pos, resultEntity);
                this.copyIngredientTag(inventory, resultEntity);
                world.tryAddFreshEntityWithPassengers(resultEntity);
            }
            return;
        }
        this.entityType.spawn(world, null, (Player)null, pos, MobSpawnType.SPAWN_EGG, true, true);
    }

    private void copyIngredientTag(@Nullable AltarRecipeInventory inventory, Entity resultEntity) {
        CompoundTag data;
        ItemStack matchStack;
        if (inventory != null && this.copyInput != Ingredient.EMPTY && !(matchStack = inventory.getMatchIngredient(this.copyInput)).isEmpty() && (data = StringUtils.isEmpty((CharSequence)this.copyTag) ? matchStack.getTag() : matchStack.getTagElement(this.copyTag)) != null && !data.isEmpty()) {
            if (resultEntity instanceof LivingEntity) {
                LivingEntity livingEntity = (LivingEntity)resultEntity;
                livingEntity.readAdditionalSaveData(data);
            }
            if (resultEntity instanceof ItemEntity) {
                ItemEntity itemEntity = (ItemEntity)resultEntity;
                itemEntity.readAdditionalSaveData(data);
            }
        }
    }

    public boolean isItemCraft() {
        return this.isItemCraft;
    }

    private void finalizeSpawn(ServerLevel world, BlockPos pos, @Nullable Entity entity) {
        if (entity instanceof Mob) {
            ((Mob)entity).finalizeSpawn((ServerLevelAccessor)world, world.getCurrentDifficultyAt(pos), MobSpawnType.SPAWN_EGG, null, null);
        }
    }

    private Ingredient[] fillInputs(Ingredient[] inputs) {
        Ingredient[] newInputs = new Ingredient[6];
        for (int i = 0; i < 6; ++i) {
            newInputs[i] = i < inputs.length ? inputs[i] : Ingredient.EMPTY;
        }
        return newInputs;
    }
}

