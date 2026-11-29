/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.entity.BlockEntityType$Builder
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.github.tartaricacid.touhoulittlemaid.tileentity;

import com.github.tartaricacid.touhoulittlemaid.init.InitBlocks;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityJoy;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class TileEntityBookshelf
extends TileEntityJoy {
    public static final BlockEntityType<TileEntityBookshelf> TYPE = BlockEntityType.Builder.m_155273_(TileEntityBookshelf::new, (Block[])new Block[]{(Block)InitBlocks.BOOKSHELF.get()}).m_58966_(null);

    public TileEntityBookshelf(BlockPos pos, BlockState blockState) {
        super(TYPE, pos, blockState);
    }
}

