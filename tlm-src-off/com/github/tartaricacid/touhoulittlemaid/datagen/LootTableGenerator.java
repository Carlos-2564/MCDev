/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  net.minecraft.data.loot.EntityLootSubProvider
 *  net.minecraft.data.loot.LootTableSubProvider
 *  net.minecraft.data.loot.packs.VanillaChestLoot
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.Tag
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.flag.FeatureFlags
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.material.Fluid
 *  net.minecraft.world.level.material.Fluids
 *  net.minecraft.world.level.storage.loot.LootPool
 *  net.minecraft.world.level.storage.loot.LootTable
 *  net.minecraft.world.level.storage.loot.LootTable$Builder
 *  net.minecraft.world.level.storage.loot.entries.EmptyLootItem
 *  net.minecraft.world.level.storage.loot.entries.LootItem
 *  net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer$Builder
 *  net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer$Builder
 *  net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction
 *  net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction$Builder
 *  net.minecraft.world.level.storage.loot.functions.LootItemFunction$Builder
 *  net.minecraft.world.level.storage.loot.functions.SetItemCountFunction
 *  net.minecraft.world.level.storage.loot.functions.SetItemDamageFunction
 *  net.minecraft.world.level.storage.loot.functions.SetNbtFunction
 *  net.minecraft.world.level.storage.loot.providers.number.ConstantValue
 *  net.minecraft.world.level.storage.loot.providers.number.NumberProvider
 *  net.minecraft.world.level.storage.loot.providers.number.UniformGenerator
 *  net.minecraftforge.fluids.FluidStack
 *  org.jetbrains.annotations.NotNull
 */
package com.github.tartaricacid.touhoulittlemaid.datagen;

import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.loot.RandomBoardStateFunction;
import com.google.common.collect.Sets;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.stream.Stream;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.data.loot.packs.VanillaChestLoot;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.EnchantRandomlyFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemDamageFunction;
import net.minecraft.world.level.storage.loot.functions.SetNbtFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.NotNull;

public class LootTableGenerator {
    public static final ResourceLocation ADVANCEMENT_POWER_POINT = new ResourceLocation("touhou_little_maid", "advancement/power_point");
    public static final ResourceLocation CAKE = new ResourceLocation("touhou_little_maid", "advancement/cake");
    public static final ResourceLocation CHEST_POWER_POINT = new ResourceLocation("touhou_little_maid", "chest/power_point");
    public static final ResourceLocation FISHING_POWER_POINT = new ResourceLocation("touhou_little_maid", "fishing/power_point");
    public static final ResourceLocation SHRINE_LESS = new ResourceLocation("touhou_little_maid", "chest/shrine_less");
    public static final ResourceLocation SHRINE_MORE = new ResourceLocation("touhou_little_maid", "chest/shrine_more");
    public static final ResourceLocation SPAWN_BONUS = new ResourceLocation("touhou_little_maid", "chest/spawn_bonus");
    public static final ResourceLocation NORMAL_BACKPACK = new ResourceLocation("touhou_little_maid", "chest/normal_backpack");
    public static final ResourceLocation FURNACE_OR_CRAFTING_TABLE_BACKPACK = new ResourceLocation("touhou_little_maid", "chest/furnace_or_crafting_table_backpack");
    public static final ResourceLocation TANK_BACKPACK = new ResourceLocation("touhou_little_maid", "chest/tank_backpack");
    public static final ResourceLocation ENDER_CHEST_BACKPACK = new ResourceLocation("touhou_little_maid", "chest/ender_chest_backpack");
    public static final ResourceLocation NORMAL_BAUBLE = new ResourceLocation("touhou_little_maid", "chest/normal_bauble");
    public static final ResourceLocation RARE_BAUBLE = new ResourceLocation("touhou_little_maid", "chest/rare_bauble");
    public static final ResourceLocation VERY_RARE_BAUBLE = new ResourceLocation("touhou_little_maid", "chest/very_rare_bauble");
    public static final ResourceLocation STRUCTURE_SPAWN_MAID_GIFT = new ResourceLocation("touhou_little_maid", "chest/structure_spawn_maid_gift");
    public static final ResourceLocation MAID_BURIED_TREASURE = new ResourceLocation("touhou_little_maid", "chest/maid_buried_treasure");
    public static final ResourceLocation RANDOM_BOARD_STATE = new ResourceLocation("touhou_little_maid", "chest/random_board_state");

    public static class EntityLootTables
    extends EntityLootSubProvider {
        public final Set<EntityType<?>> knownEntities = Sets.newHashSet();

        protected EntityLootTables() {
            super(FeatureFlags.REGISTRY.allFlags());
        }

        public void generate() {
            this.add((EntityType)InitEntities.BOX.get(), LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)Items.PAPER))));
        }

        protected boolean canHaveLootTable(EntityType<?> type) {
            return true;
        }

        protected Stream<EntityType<?>> getKnownEntityTypes() {
            return this.knownEntities.stream();
        }

        protected void add(EntityType<?> type, LootTable.Builder builder) {
            this.add(type, type.getDefaultLootTable(), builder);
        }

        protected void add(EntityType<?> type, ResourceLocation lootTable, LootTable.Builder builder) {
            super.add(type, lootTable, builder);
            this.knownEntities.add(type);
        }
    }

    public static class ChestLootTables
    extends VanillaChestLoot {
        public void generate(BiConsumer<ResourceLocation, LootTable.Builder> consumer) {
            consumer.accept(CHEST_POWER_POINT, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.POWER_POINT.get())).apply((LootItemFunction.Builder)SetItemCountFunction.setCount((NumberProvider)UniformGenerator.between((float)1.0f, (float)2.0f)))).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem().setWeight(2))));
            consumer.accept(FISHING_POWER_POINT, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.POWER_POINT.get()))).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem().setWeight(9))));
            consumer.accept(SHRINE_LESS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.SHRINE.get()))).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem().setWeight(9))));
            consumer.accept(SHRINE_MORE, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.SHRINE.get()))).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem().setWeight(2))));
            consumer.accept(SPAWN_BONUS, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.MAID_BACKPACK_SMALL.get())).setWeight(3)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.MAID_BACKPACK_MIDDLE.get())).setWeight(9)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.MAID_BACKPACK_BIG.get())).setWeight(4))).withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.POWER_POINT.get())).apply((LootItemFunction.Builder)SetItemCountFunction.setCount((NumberProvider)UniformGenerator.between((float)3.0f, (float)9.0f))))));
            consumer.accept(NORMAL_BACKPACK, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.MAID_BACKPACK_SMALL.get())).setWeight(3)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.MAID_BACKPACK_MIDDLE.get())).setWeight(9)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.MAID_BACKPACK_BIG.get())).setWeight(4)).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem().setWeight(50))));
            consumer.accept(FURNACE_OR_CRAFTING_TABLE_BACKPACK, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.FURNACE_BACKPACK.get()))).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.CRAFTING_TABLE_BACKPACK.get()))).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem().setWeight(8))));
            LootPoolSingletonContainer.Builder tank1 = LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.TANK_BACKPACK.get())).apply((LootItemFunction.Builder)SetNbtFunction.setTag((CompoundTag)this.getLavaFluidStackTag(9)));
            LootPoolSingletonContainer.Builder tank2 = LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.TANK_BACKPACK.get())).apply((LootItemFunction.Builder)SetNbtFunction.setTag((CompoundTag)this.getLavaFluidStackTag(4)));
            LootPoolSingletonContainer.Builder tank3 = LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.TANK_BACKPACK.get())).apply((LootItemFunction.Builder)SetNbtFunction.setTag((CompoundTag)this.getLavaFluidStackTag(3)));
            consumer.accept(TANK_BACKPACK, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)tank1).add((LootPoolEntryContainer.Builder)tank2).add((LootPoolEntryContainer.Builder)tank3).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem().setWeight(12))));
            consumer.accept(ENDER_CHEST_BACKPACK, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.ENDER_CHEST_BACKPACK.get())).setWeight(1)).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem().setWeight(4))));
            consumer.accept(NORMAL_BAUBLE, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)UniformGenerator.between((float)1.0f, (float)3.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.EXPLOSION_PROTECT_BAUBLE.get())).apply((LootItemFunction.Builder)EnchantRandomlyFunction.randomApplicableEnchantment())).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.FIRE_PROTECT_BAUBLE.get())).apply((LootItemFunction.Builder)EnchantRandomlyFunction.randomApplicableEnchantment())).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.PROJECTILE_PROTECT_BAUBLE.get())).apply((LootItemFunction.Builder)EnchantRandomlyFunction.randomApplicableEnchantment())).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.MAGIC_PROTECT_BAUBLE.get())).apply((LootItemFunction.Builder)EnchantRandomlyFunction.randomApplicableEnchantment())).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.FALL_PROTECT_BAUBLE.get())).apply((LootItemFunction.Builder)EnchantRandomlyFunction.randomApplicableEnchantment())).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.DROWN_PROTECT_BAUBLE.get())).apply((LootItemFunction.Builder)EnchantRandomlyFunction.randomApplicableEnchantment())).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.EXPLOSION_PROTECT_BAUBLE.get())).setWeight(4)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.FIRE_PROTECT_BAUBLE.get())).setWeight(4)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.PROJECTILE_PROTECT_BAUBLE.get())).setWeight(4)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.MAGIC_PROTECT_BAUBLE.get())).setWeight(4)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.FALL_PROTECT_BAUBLE.get())).setWeight(4)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.DROWN_PROTECT_BAUBLE.get())).setWeight(4)).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem().setWeight(90))));
            consumer.accept(RARE_BAUBLE, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)UniformGenerator.between((float)1.0f, (float)2.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.NIMBLE_FABRIC.get())).apply((LootItemFunction.Builder)EnchantRandomlyFunction.randomApplicableEnchantment())).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.NIMBLE_FABRIC.get()))).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.ITEM_MAGNET_BAUBLE.get()))).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem().setWeight(6))));
            consumer.accept(VERY_RARE_BAUBLE, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.ULTRAMARINE_ORB_ELIXIR.get())).apply((LootItemFunction.Builder)EnchantRandomlyFunction.randomApplicableEnchantment())).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.ULTRAMARINE_ORB_ELIXIR.get())).setWeight(2)).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem().setWeight(4))));
            LootItemConditionalFunction.Builder setDamage = SetItemDamageFunction.setDamage((NumberProvider)UniformGenerator.between((float)0.06f, (float)0.1f));
            consumer.accept(STRUCTURE_SPAWN_MAID_GIFT, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)UniformGenerator.between((float)1.0f, (float)2.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)Items.CAKE))).withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.CAMERA.get())).apply((LootItemFunction.Builder)setDamage))));
            consumer.accept(MAID_BURIED_TREASURE, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.SMART_SLAB_EMPTY.get()))).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem().setWeight(4))).withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.SHRINE.get()))).add((LootPoolEntryContainer.Builder)EmptyLootItem.emptyItem())));
            RandomBoardStateFunction.Builder library = RandomBoardStateFunction.create().addTag("library");
            consumer.accept(RANDOM_BOARD_STATE, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.GOMOKU_BOARD_STATE.get())).apply((LootItemFunction.Builder)library)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.CCHESS_BOARD_STATE.get())).apply((LootItemFunction.Builder)library)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.WCHESS_BOARD_STATE.get())).apply((LootItemFunction.Builder)library))));
        }

        @NotNull
        private CompoundTag getLavaFluidStackTag(int count) {
            CompoundTag tankTag = new CompoundTag();
            FluidStack fluidStack = new FluidStack((Fluid)Fluids.LAVA, count * 1000);
            tankTag.put("Tanks", (Tag)fluidStack.writeToNBT(new CompoundTag()));
            return tankTag;
        }
    }

    public static class AdvancementLootTables
    implements LootTableSubProvider {
        public void generate(BiConsumer<ResourceLocation, LootTable.Builder> consumer) {
            consumer.accept(ADVANCEMENT_POWER_POINT, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)5.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)((ItemLike)InitItems.POWER_POINT.get())))));
            consumer.accept(CAKE, LootTable.lootTable().withPool(LootPool.lootPool().setRolls((NumberProvider)ConstantValue.exactly((float)1.0f)).add((LootPoolEntryContainer.Builder)LootItem.lootTableItem((ItemLike)Items.CAKE))));
        }
    }
}

