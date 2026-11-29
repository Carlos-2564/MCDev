/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 */
package com.github.tartaricacid.touhoulittlemaid.util;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class EquipmentUtil {
    public static ItemStack getEquippedItem(LivingEntity entity, EquipmentSlot slot) {
        return entity.m_6844_(slot);
    }

    public static ItemStack getEquippedElytraItem(LivingEntity entity) {
        ItemStack stack = entity.m_6844_(EquipmentSlot.CHEST);
        if (stack.m_41720_() == Items.f_42741_) {
            return stack;
        }
        return ItemStack.f_41583_;
    }
}

