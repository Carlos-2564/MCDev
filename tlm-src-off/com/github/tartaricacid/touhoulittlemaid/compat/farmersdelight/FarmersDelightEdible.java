/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.IntegerProperty
 *  net.minecraft.world.level.block.state.properties.Property
 *  vectorwing.farmersdelight.common.block.FeastBlock
 *  vectorwing.farmersdelight.common.block.PieBlock
 */
package com.github.tartaricacid.touhoulittlemaid.compat.farmersdelight;

import com.github.tartaricacid.touhoulittlemaid.api.block.IMaidEdibleBlock;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import vectorwing.farmersdelight.common.block.FeastBlock;
import vectorwing.farmersdelight.common.block.PieBlock;

public class FarmersDelightEdible
implements IMaidEdibleBlock {
    @Override
    public boolean shouldMoveTo(EntityMaid maid, BlockPos pos, BlockState state) {
        Block block = state.getBlock();
        if (block instanceof PieBlock || block instanceof FeastBlock) {
            return IMaidEdibleBlock.belowIsSnackStand(maid, pos);
        }
        return false;
    }

    @Override
    public int getFavorabilityPoints(EntityMaid maid, BlockPos pos, BlockState state) {
        return 1;
    }

    @Override
    public boolean consume(EntityMaid maid, BlockPos pos, BlockState state) {
        Block block = state.getBlock();
        Level level = maid.level;
        ItemStack stack = block.getCloneItemStack((BlockGetter)level, pos, state);
        if (block instanceof PieBlock) {
            int maxBites;
            PieBlock pieBlock = (PieBlock)block;
            int bites = (Integer)state.getValue((Property)PieBlock.BITES);
            if (bites < (maxBites = pieBlock.getMaxBites() - 1)) {
                int currentBites = Math.min(bites + 1, maxBites);
                level.setBlock(pos, (BlockState)state.setValue((Property)PieBlock.BITES, (Comparable)Integer.valueOf(currentBites)), 3);
            } else {
                maid.destroyBlock(pos);
            }
        } else if (block instanceof FeastBlock) {
            FeastBlock feastBlock = (FeastBlock)block;
            IntegerProperty property = feastBlock.getServingsProperty();
            int servings = (Integer)state.getValue((Property)property);
            if (0 < servings) {
                level.setBlock(pos, (BlockState)state.setValue((Property)property, (Comparable)Integer.valueOf(servings - 1)), 3);
            } else {
                maid.destroyBlock(pos);
            }
        }
        maid.spawnItemParticles(stack, 8);
        maid.playSound(SoundEvents.GENERIC_EAT);
        return true;
    }

    @Override
    public boolean canPlaceAsFood(EntityMaid maid, ItemStack stack, int slotIndex) {
        Item item = stack.getItem();
        if (item instanceof BlockItem) {
            BlockItem blockItem = (BlockItem)item;
            Block block = blockItem.getBlock();
            return block instanceof PieBlock || block instanceof FeastBlock;
        }
        return false;
    }
}

