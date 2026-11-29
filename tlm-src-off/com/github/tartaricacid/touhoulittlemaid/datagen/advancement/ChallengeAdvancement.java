/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.Advancement
 *  net.minecraft.advancements.Advancement$Builder
 *  net.minecraft.advancements.AdvancementRewards$Builder
 *  net.minecraft.advancements.CriterionTriggerInstance
 *  net.minecraft.advancements.FrameType
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.level.ItemLike
 *  net.minecraftforge.common.data.ExistingFileHelper
 */
package com.github.tartaricacid.touhoulittlemaid.datagen.advancement;

import com.github.tartaricacid.touhoulittlemaid.advancements.maid.MaidEventTrigger;
import com.github.tartaricacid.touhoulittlemaid.datagen.LanguageGenerator;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.item.ItemEntityPlaceholder;
import java.util.function.Consumer;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.CriterionTriggerInstance;
import net.minecraft.advancements.FrameType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ChallengeAdvancement {
    public static void generate(Consumer<Advancement> saver, ExistingFileHelper existingFileHelper) {
        Advancement root = ChallengeAdvancement.make((ItemLike)Items.IRON_HELMET, "any_equipment").addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("any_equipment")).save(saver, ChallengeAdvancement.id("challenge/any_equipment"), existingFileHelper);
        ChallengeAdvancement.generateProtect(root, saver, existingFileHelper);
        ChallengeAdvancement.generateKill(root, saver, existingFileHelper);
    }

    private static void generateProtect(Advancement root, Consumer<Advancement> saver, ExistingFileHelper existingFileHelper) {
        Advancement protect = ChallengeAdvancement.make((ItemLike)Items.ENCHANTED_GOLDEN_APPLE, "eat_enchanted_golden_apple").parent(root).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("eat_enchanted_golden_apple")).save(saver, ChallengeAdvancement.id("challenge/eat_enchanted_golden_apple"), existingFileHelper);
        ChallengeAdvancement.makeChallenge((ItemLike)InitItems.ALL_NETHERITE_EQUIPMENT.get(), "all_netherite_equipment").parent(protect).rewards(AdvancementRewards.Builder.experience((int)50)).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("all_netherite_equipment")).save(saver, ChallengeAdvancement.id("challenge/all_netherite_equipment"), existingFileHelper);
        ItemStack stack = ItemEntityPlaceholder.setRecipeId(new ItemStack((ItemLike)InitItems.ENTITY_PLACEHOLDER.get()), ChallengeAdvancement.id("altar/spawn_lightning_bolt"));
        Advancement lightningBolt = ChallengeAdvancement.make(stack, "lightning_bolt").parent(protect).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("lightning_bolt")).save(saver, ChallengeAdvancement.id("challenge/lightning_bolt"), existingFileHelper);
        ChallengeAdvancement.makeGoal((ItemLike)InitItems.MAID_100_HEALTHY.get(), "maid_100_healthy").parent(lightningBolt).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("maid_100_healthy")).save(saver, ChallengeAdvancement.id("challenge/maid_100_healthy"), existingFileHelper);
    }

    private static void generateKill(Advancement root, Consumer<Advancement> saver, ExistingFileHelper existingFileHelper) {
        Advancement kill = ChallengeAdvancement.makeGoal((ItemLike)InitItems.KILL_100.get(), "kill_100").parent(root).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("kill_100")).rewards(AdvancementRewards.Builder.experience((int)50)).save(saver, ChallengeAdvancement.id("challenge/kill_100"), existingFileHelper);
        ChallengeAdvancement.makeChallenge((ItemLike)InitItems.KILL_SLIME_300.get(), "kill_slime_300").parent(kill).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("kill_slime_300")).rewards(AdvancementRewards.Builder.experience((int)50)).save(saver, ChallengeAdvancement.id("challenge/kill_slime_300"), existingFileHelper);
        Advancement wither = ChallengeAdvancement.makeChallenge((ItemLike)InitItems.KILL_WITHER.get(), "kill_wither").parent(kill).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("kill_wither")).save(saver, ChallengeAdvancement.id("challenge/kill_wither"), existingFileHelper);
        ChallengeAdvancement.makeChallenge((ItemLike)InitItems.KILL_DRAGON.get(), "kill_dragon").parent(wither).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("kill_dragon")).save(saver, ChallengeAdvancement.id("challenge/kill_dragon"), existingFileHelper);
    }

    private static void generateOther(Advancement root, Consumer<Advancement> saver, ExistingFileHelper existingFileHelper) {
        ChallengeAdvancement.makeGoal((ItemLike)Items.ENCHANTED_BOOK, "maid_fishing_enchanted_book").parent(root).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("maid_fishing_enchanted_book")).save(saver, ChallengeAdvancement.id("challenge/maid_fishing_enchanted_book"), existingFileHelper);
        ChallengeAdvancement.makeGoal((ItemLike)Items.CAKE, "tamed_maid_in_pillager_outpost").parent(root).addCriterion("maid_event", (CriterionTriggerInstance)MaidEventTrigger.create("tamed_maid_from_structure")).save(saver, ChallengeAdvancement.id("challenge/tamed_maid_in_pillager_outpost"), existingFileHelper);
    }

    private static Advancement.Builder make(ItemLike item, String key) {
        MutableComponent title = Component.translatable((String)String.format("advancements.touhou_little_maid.challenge.%s.title", key));
        MutableComponent desc = Component.translatable((String)String.format("advancements.touhou_little_maid.challenge.%s.description", key));
        LanguageGenerator.addLanguage(title);
        LanguageGenerator.addLanguage(desc);
        return Advancement.Builder.advancement().display(item, (Component)title, (Component)desc, new ResourceLocation("touhou_little_maid", "textures/advancements/backgrounds/stone.png"), FrameType.TASK, true, true, false);
    }

    private static Advancement.Builder make(ItemStack item, String key) {
        MutableComponent title = Component.translatable((String)String.format("advancements.touhou_little_maid.challenge.%s.title", key));
        MutableComponent desc = Component.translatable((String)String.format("advancements.touhou_little_maid.challenge.%s.description", key));
        LanguageGenerator.addLanguage(title);
        LanguageGenerator.addLanguage(desc);
        return Advancement.Builder.advancement().display(item, (Component)title, (Component)desc, new ResourceLocation("touhou_little_maid", "textures/advancements/backgrounds/stone.png"), FrameType.TASK, true, true, false);
    }

    private static Advancement.Builder makeGoal(ItemLike item, String key) {
        MutableComponent title = Component.translatable((String)String.format("advancements.touhou_little_maid.challenge.%s.title", key));
        MutableComponent desc = Component.translatable((String)String.format("advancements.touhou_little_maid.challenge.%s.description", key));
        LanguageGenerator.addLanguage(title);
        LanguageGenerator.addLanguage(desc);
        return Advancement.Builder.advancement().display(item, (Component)title, (Component)desc, new ResourceLocation("touhou_little_maid", "textures/advancements/backgrounds/stone.png"), FrameType.GOAL, true, true, false);
    }

    private static Advancement.Builder makeChallenge(ItemLike item, String key) {
        MutableComponent title = Component.translatable((String)String.format("advancements.touhou_little_maid.challenge.%s.title", key));
        MutableComponent desc = Component.translatable((String)String.format("advancements.touhou_little_maid.challenge.%s.description", key));
        LanguageGenerator.addLanguage(title);
        LanguageGenerator.addLanguage(desc);
        return Advancement.Builder.advancement().display(item, (Component)title, (Component)desc, new ResourceLocation("touhou_little_maid", "textures/advancements/backgrounds/stone.png"), FrameType.CHALLENGE, true, true, false);
    }

    private static ResourceLocation id(String id) {
        return new ResourceLocation("touhou_little_maid", id);
    }
}

