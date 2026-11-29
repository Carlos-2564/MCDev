/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.ysbbbbbb.kaleidoscopecookery.block.food.FoodBiteBlock
 *  com.github.ysbbbbbb.kaleidoscopecookery.item.BowlFoodBlockItem
 *  net.minecraft.core.BlockPos
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kaleidoscope.edible;

import com.github.tartaricacid.touhoulittlemaid.api.block.IMaidEdibleBlock;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.ysbbbbbb.kaleidoscopecookery.block.food.FoodBiteBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.item.BowlFoodBlockItem;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;

public class BlockFoodEdible
implements IMaidEdibleBlock {
    @Override
    public boolean shouldMoveTo(EntityMaid maid, BlockPos pos, BlockState state) {
        if (state.getBlock() instanceof FoodBiteBlock) {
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
        if (!(block instanceof FoodBiteBlock)) {
            return false;
        }
        FoodBiteBlock biteBlock = (FoodBiteBlock)block;
        int bites = (Integer)state.getValue((Property)biteBlock.getBites());
        Level level = maid.level;
        if (bites < biteBlock.getMaxBites()) {
            int currentBites = Math.min(bites + 1, biteBlock.getMaxBites());
            level.setBlock(pos, (BlockState)state.setValue((Property)biteBlock.getBites(), (Comparable)Integer.valueOf(currentBites)), 3);
        } else {
            maid.destroyBlock(pos);
        }
        maid.playSound(SoundEvents.GENERIC_EAT);
        return true;
    }

    @Override
    public boolean canPlaceAsFood(EntityMaid maid, ItemStack stack, int slotIndex) {
        return stack.getItem() instanceof BowlFoodBlockItem;
    }
}

