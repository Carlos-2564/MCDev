/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.ysbbbbbb.kaleidoscopecookery.block.crop.RiceCropBlock
 *  com.github.ysbbbbbb.kaleidoscopecookery.init.ModBlocks
 *  com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.gameevent.GameEvent
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kaleidoscope.crop;

import com.github.tartaricacid.touhoulittlemaid.api.task.ISpecialCropHandler;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.task.crop.SpecialCropManager;
import com.github.ysbbbbbb.kaleidoscopecookery.block.crop.RiceCropBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModBlocks;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.gameevent.GameEvent;

public class RiceCropHandler
implements ISpecialCropHandler {
    public static void addCropHandlers(SpecialCropManager manager) {
        RiceCropHandler handler = new RiceCropHandler();
        manager.addSeed((Item)ModItems.RICE_SEED.get(), handler);
        manager.addSeed((Item)ModItems.WILD_RICE_SEED.get(), handler);
        manager.addCrop((Block)ModBlocks.RICE_CROP.get(), handler);
    }

    @Override
    public boolean isSeed(ItemStack stack) {
        return false;
    }

    @Override
    public boolean canHarvest(EntityMaid maid, BlockPos cropPos, BlockState cropState) {
        int location = (Integer)cropState.m_61143_((Property)RiceCropBlock.LOCATION);
        return location == 0 && (Integer)cropState.m_61143_((Property)RiceCropBlock.f_52244_) >= 7;
    }

    @Override
    public void harvest(EntityMaid maid, BlockPos cropPos, BlockState cropState, boolean isDestroyMode) {
        maid.dropResourcesToMaidInv(cropState, maid.f_19853_, cropPos, null, maid, maid.m_21205_());
        maid.f_19853_.m_46796_(2001, cropPos, Block.m_49956_((BlockState)cropState));
        cropState = (BlockState)cropState.m_61124_((Property)RiceCropBlock.f_52244_, (Comparable)Integer.valueOf(0));
        maid.f_19853_.m_7731_(cropPos, cropState, 3);
        maid.f_19853_.m_142346_((Entity)maid, GameEvent.f_157792_, cropPos);
    }

    @Override
    public boolean canPlant(EntityMaid maid, BlockPos basePos, BlockState baseState, ItemStack seed) {
        return false;
    }
}

