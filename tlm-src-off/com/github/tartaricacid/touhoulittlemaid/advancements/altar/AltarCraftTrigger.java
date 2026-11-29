/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  net.minecraft.advancements.critereon.AbstractCriterionTriggerInstance
 *  net.minecraft.advancements.critereon.ContextAwarePredicate
 *  net.minecraft.advancements.critereon.DeserializationContext
 *  net.minecraft.advancements.critereon.SerializationContext
 *  net.minecraft.advancements.critereon.SimpleCriterionTrigger
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.util.GsonHelper
 */
package com.github.tartaricacid.touhoulittlemaid.advancements.altar;

import com.google.gson.JsonObject;
import net.minecraft.advancements.critereon.AbstractCriterionTriggerInstance;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.DeserializationContext;
import net.minecraft.advancements.critereon.SerializationContext;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.GsonHelper;

public class AltarCraftTrigger
extends SimpleCriterionTrigger<Instance> {
    public static final ResourceLocation ID = new ResourceLocation("touhou_little_maid", "altar/altar_craft");

    protected Instance createInstance(JsonObject json, ContextAwarePredicate entityPredicate, DeserializationContext conditionsParser) {
        ResourceLocation recipeId = new ResourceLocation(GsonHelper.getAsString((JsonObject)json, (String)"recipe_id"));
        return new Instance(entityPredicate, recipeId);
    }

    public ResourceLocation getId() {
        return ID;
    }

    public void trigger(ServerPlayer serverPlayer, ResourceLocation recipeId) {
        super.trigger(serverPlayer, instance -> instance.matches(recipeId));
    }

    public static class Instance
    extends AbstractCriterionTriggerInstance {
        private final ResourceLocation recipeId;

        public Instance(ContextAwarePredicate player, ResourceLocation recipeId) {
            super(ID, player);
            this.recipeId = recipeId;
        }

        public static Instance recipe(ResourceLocation recipeId) {
            return new Instance(ContextAwarePredicate.ANY, recipeId);
        }

        public boolean matches(ResourceLocation recipeIdIn) {
            return this.recipeId.equals((Object)recipeIdIn);
        }

        public JsonObject serializeToJson(SerializationContext context) {
            JsonObject jsonObject = super.serializeToJson(context);
            jsonObject.addProperty("recipe_id", this.recipeId.toString());
            return jsonObject;
        }
    }
}

