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
        super((Block)InitBlocks.MAID_BED.get(), new Item.Properties().stacksTo(1));
    }

    public static void setColor(DyeColor color, ItemStack bed) {
        bed.getOrCreateTag().putInt(COLOR_TAG, color.getId());
    }

    public static DyeColor getColor(ItemStack bed) {
        if (bed.hasTag() && bed.getTag().contains(COLOR_TAG)) {
            return DyeColor.byId((int)bed.getTag().getInt(COLOR_TAG));
        }
        return DyeColor.PINK;
    }

    protected boolean placeBlock(BlockPlaceContext context, BlockState state) {
        return context.getLevel().setBlock(context.getClickedPos(), state, 26);
    }

    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltip, TooltipFlag pFlag) {
        DyeColor color = ItemMaidBed.getColor(pStack);
        MutableComponent colorText = Component.translatable((String)("color.minecraft." + color.getName()));
        MutableComponent all = Component.translatable((String)"item.color", (Object[])new Object[]{colorText}).withStyle(ChatFormatting.GRAY);
        pTooltip.add((Component)all);
    }
}

