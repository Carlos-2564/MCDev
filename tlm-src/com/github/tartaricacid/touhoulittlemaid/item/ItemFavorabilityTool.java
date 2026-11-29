/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Rarity
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.level.Level
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.item;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class ItemFavorabilityTool
extends Item {
    private final String type;

    public ItemFavorabilityTool(String type) {
        super(new Item.Properties().m_41487_(1).m_41497_(Rarity.EPIC));
        this.type = type;
    }

    public boolean m_5812_(ItemStack pStack) {
        return true;
    }

    public void m_7373_(ItemStack pStack, @Nullable Level pLevel, List<Component> components, TooltipFlag pIsAdvanced) {
        components.add((Component)Component.m_237115_((String)("tooltips.touhou_little_maid.favorability_tool." + this.type)).m_130940_(ChatFormatting.GRAY));
    }
}

