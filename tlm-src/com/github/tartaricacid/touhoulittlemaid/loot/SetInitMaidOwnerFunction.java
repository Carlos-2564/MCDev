/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonObject
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.storage.loot.LootContext
 *  net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction
 *  net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction$Serializer
 *  net.minecraft.world.level.storage.loot.functions.LootItemFunctionType
 *  net.minecraft.world.level.storage.loot.parameters.LootContextParams
 *  net.minecraft.world.level.storage.loot.predicates.LootItemCondition
 */
package com.github.tartaricacid.touhoulittlemaid.loot;

import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.init.InitLootModifier;
import com.github.tartaricacid.touhoulittlemaid.item.ItemSmartSlab;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import java.util.UUID;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

public class SetInitMaidOwnerFunction
extends LootItemConditionalFunction {
    protected SetInitMaidOwnerFunction(LootItemCondition[] predicates) {
        super(predicates);
    }

    protected ItemStack m_7372_(ItemStack stack, LootContext context) {
        Entity entity;
        if (stack.m_150930_((Item)InitItems.SMART_SLAB_INIT.get()) && (entity = (Entity)context.m_78953_(LootContextParams.f_81455_)) instanceof Player) {
            Player player = (Player)entity;
            UUID uuid = player.m_20148_();
            ItemSmartSlab.setInitMaidOwner(stack, uuid);
        }
        return stack;
    }

    public LootItemFunctionType m_7162_() {
        return InitLootModifier.SET_INIT_MAID_OWNER;
    }

    public static class Serializer
    extends LootItemConditionalFunction.Serializer<SetInitMaidOwnerFunction> {
        public SetInitMaidOwnerFunction deserialize(JsonObject json, JsonDeserializationContext context, LootItemCondition[] predicates) {
            return new SetInitMaidOwnerFunction(predicates);
        }
    }
}

