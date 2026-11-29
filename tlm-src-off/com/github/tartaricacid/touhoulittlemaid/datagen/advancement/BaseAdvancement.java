/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.Advancement
 *  net.minecraft.advancements.Advancement$Builder
 *  net.minecraft.advancements.AdvancementRewards$Builder
 *  net.minecraft.advancements.CriterionTriggerInstance
 *  net.minecraft.advancements.FrameType
 *  net.minecraft.advancements.RequirementsStrategy
 *  net.minecraft.advancements.critereon.EntityPredicate$Builder
 *  net.minecraft.advancements.critereon.KilledTrigger$TriggerInstance
 *  net.minecraft.advancements.critereon.RecipeCraftedTrigger$TriggerInstance
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 *  net.minecraftforge.common.data.ExistingFileHelper
 */
package com.github.tartaricacid.touhoulittlemaid.datagen.advancement;

import com.github.tartaricacid.touhoulittlemaid.advancements.altar.AltarCraftTrigger;
import com.github.tartaricacid.touhoulittlemaid.advancements.maid.MaidEventTrigger;
import com.github.tartaricacid.touhoulittlemaid.datagen.LanguageGenerator;
import com.github.tartaricacid.touhoulittlemaid.datagen.LootTableGenerator;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.item.ItemEntityPlaceholder;
import java.util.function.Consumer;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.FrameType;
import net.minecraft.advancements.RequirementsStrategy;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.KilledTrigger;
import net.minecraft.advancements.critereon.RecipeCraftedTrigger;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.data.ExistingFileHelper;

public class BaseAdvancement {
    public static void generate(Consumer<Advancement> saver, ExistingFileHelper existingFileHelper) {
        Advancement root = BaseAdvancement.make((ItemLike)InitItems.HAKUREI_GOHEI.get(), "craft_gohei").requirements(RequirementsStrategy.OR).addCriterion("craft_hakurei_gohei", (CriterionTriggerInstance)RecipeCraftedTrigger.TriggerInstance.craftedItem((ResourceLocation)BaseAdvancement.id("hakurei_gohei"))).addCriterion("craft_sanae_gohei", (CriterionTriggerInstance)RecipeCraftedTrigger.TriggerInstance.craftedItem((ResourceLocation)BaseAdvancement.id("sanae_gohei"))).rewards(AdvancementRewards.Builder.experience((int)50)).save(saver, BaseAdvancement.id("base/craft_gohei"), existingFileHelper);
        BaseAdvancement.generateAltar(saver, existingFileHelper, root);
        BaseAdvancement.generateMaid(saver, existingFileHelper, root);
        BaseAdvancement.generateChair(saver, existingFileHelper, root);
    }

    private static void generateChair(Consumer<Advancement> saver, ExistingFileHelper existingFileHelper, Advancement root) {
        Advancement chair = BaseAdvancement.make((ItemLike)InitItems.CHAIR.get(), "craft_chair").parent(root).addCriterion("craft_chair", (CriterionTriggerInstance)RecipeCraftedTrigger.TriggerInstance.craftedItem((ResourceLocation)BaseAdvancement.id("chair"))).save(saver, BaseAdvancement.id("base/craft_chair"), existingFileHelper);
        BaseAdvancement.make((ItemLike)InitItems.CHANGE_CHAIR_MODEL.get(), "change_chair_model").parent(chair).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("change_chair_model")).save(saver, BaseAdvancement.id("base/change_chair_model"), existingFileHelper);
    }

    private static void generateMaid(Consumer<Advancement> saver, ExistingFileHelper existingFileHelper, Advancement root) {
        ItemStack stack = ItemEntityPlaceholder.setRecipeId(new ItemStack((ItemLike)InitItems.ENTITY_PLACEHOLDER.get()), BaseAdvancement.id("altar/spawn_box"));
        Advancement spawnMaid = BaseAdvancement.make(stack, "spawn_maid").parent(root).addCriterion("altar_craft", (CriterionTriggerInstance)AltarCraftTrigger.Instance.recipe(BaseAdvancement.id("altar/spawn_box"))).rewards(AdvancementRewards.Builder.loot((ResourceLocation)LootTableGenerator.CAKE)).save(saver, BaseAdvancement.id("base/spawn_maid"), existingFileHelper);
        BaseAdvancement.makeGoal((ItemLike)Items.CAKE, "tamed_maid").parent(spawnMaid).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("tamed_maid")).save(saver, BaseAdvancement.id("base/tamed_maid"), existingFileHelper);
        BaseAdvancement.make((ItemLike)InitItems.CHANGE_MAID_MODEL.get(), "change_maid_model").parent(spawnMaid).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("change_maid_model")).save(saver, BaseAdvancement.id("base/change_maid_model"), existingFileHelper);
        BaseAdvancement.make((ItemLike)Items.JUKEBOX, "change_maid_sound").parent(spawnMaid).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("change_maid_sound")).save(saver, BaseAdvancement.id("base/change_maid_sound"), existingFileHelper);
    }

    private static void generateAltar(Consumer<Advancement> saver, ExistingFileHelper existingFileHelper, Advancement root) {
        Advancement altar = BaseAdvancement.make((ItemLike)Items.RED_WOOL, "build_altar").parent(root).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("build_altar")).rewards(AdvancementRewards.Builder.loot((ResourceLocation)LootTableGenerator.ADVANCEMENT_POWER_POINT)).save(saver, BaseAdvancement.id("base/build_altar"), existingFileHelper);
        EntityPredicate.Builder predicate = EntityPredicate.Builder.entity().of((EntityType)InitEntities.FAIRY.get());
        BaseAdvancement.make((ItemLike)InitItems.FAIRY_SPAWN_EGG.get(), "kill_maid_fairy").parent(altar).addCriterion("killed_entity", (CriterionTriggerInstance)KilledTrigger.TriggerInstance.playerKilledEntity((EntityPredicate.Builder)predicate)).save(saver, BaseAdvancement.id("base/kill_maid_fairy"), existingFileHelper);
        BaseAdvancement.make((ItemLike)InitItems.POWER_POINT.get(), "pickup_power_point").parent(altar).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("pickup_power_point")).save(saver, BaseAdvancement.id("base/pickup_power_point"), existingFileHelper);
    }

    private static Advancement.Builder make(ItemLike item, String key) {
        MutableComponent title = Component.translatable((String)String.format("advancements.touhou_little_maid.base.%s.title", key));
        MutableComponent desc = Component.translatable((String)String.format("advancements.touhou_little_maid.base.%s.description", key));
        LanguageGenerator.addLanguage(title);
        LanguageGenerator.addLanguage(desc);
        return Advancement.Builder.advancement().display(item, (Component)title, (Component)desc, new ResourceLocation("touhou_little_maid", "textures/advancements/backgrounds/stone.png"), FrameType.TASK, true, true, false);
    }

    private static Advancement.Builder make(ItemStack item, String key) {
        MutableComponent title = Component.translatable((String)String.format("advancements.touhou_little_maid.base.%s.title", key));
        MutableComponent desc = Component.translatable((String)String.format("advancements.touhou_little_maid.base.%s.description", key));
        LanguageGenerator.addLanguage(title);
        LanguageGenerator.addLanguage(desc);
        return Advancement.Builder.advancement().display(item, (Component)title, (Component)desc, new ResourceLocation("touhou_little_maid", "textures/advancements/backgrounds/stone.png"), FrameType.TASK, true, true, false);
    }

    private static Advancement.Builder makeGoal(ItemLike item, String key) {
        MutableComponent title = Component.translatable((String)String.format("advancements.touhou_little_maid.base.%s.title", key));
        MutableComponent desc = Component.translatable((String)String.format("advancements.touhou_little_maid.base.%s.description", key));
        LanguageGenerator.addLanguage(title);
        LanguageGenerator.addLanguage(desc);
        return Advancement.Builder.advancement().display(item, (Component)title, (Component)desc, new ResourceLocation("touhou_little_maid", "textures/advancements/backgrounds/stone.png"), FrameType.GOAL, true, true, false);
    }

    private static ResourceLocation id(String id) {
        return new ResourceLocation("touhou_little_maid", id);
    }
}

