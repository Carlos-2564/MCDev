/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.item;

import com.github.tartaricacid.touhoulittlemaid.init.InitBlocks;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class ItemMaidBed
extends BlockItem {
    private static final String COLOR_TAG = "BedColor";

    public ItemMaidBed() {
        super((Block)InitBlocks.MAID_BED.get(), new Item.Properties().m_41487_(1));
    }

    public static void setColor(DyeColor color, ItemStack bed) {
        bed.m_41784_().m_128405_(COLOR_TAG, color.m_41060_());
    }

    public static DyeColor getColor(ItemStack bed) {
        if (bed.m_41782_() && bed.m_41783_().m_128441_(COLOR_TAG)) {
            return DyeColor.m_41053_((int)bed.m_41783_().m_128451_(COLOR_TAG));
        }
        return DyeColor.PINK;
    }

    protected boolean m_7429_(BlockPlaceContext context, BlockState state) {
        return context.m_43725_().m_7731_(context.m_8083_(), state, 26);
    }

    public void m_7373_(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltip, TooltipFlag pFlag) {
        DyeColor color = ItemMaidBed.getColor(pStack);
        MutableComponent colorText = Component.m_237115_((String)("color.minecraft." + color.m_41065_()));
        MutableComponent all = Component.m_237110_((String)"item.color", (Object[])new Object[]{colorText}).m_130940_(ChatFormatting.GRAY);
        pTooltip.add((Component)all);
    }
}

