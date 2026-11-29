/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableSet
 *  net.minecraft.world.entity.ai.village.poi.PoiType
 *  net.minecraft.world.level.block.BedBlock
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.BedPart
 *  net.minecraft.world.level.block.state.properties.DoubleBlockHalf
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.github.tartaricacid.touhoulittlemaid.entity.poi;

import com.github.tartaricacid.touhoulittlemaid.block.BlockPicnicMat;
import com.github.tartaricacid.touhoulittlemaid.block.BlockScarecrow;
import com.github.tartaricacid.touhoulittlemaid.block.properties.PicnicMatPart;
import com.github.tartaricacid.touhoulittlemaid.init.InitBlocks;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.Property;

public final class MaidPoiManager {
    private static final Set<BlockState> JOYS = (Set)ImmutableList.of((Object)((Block)InitBlocks.COMPUTER.get()), (Object)((Block)InitBlocks.BOOKSHELF.get()), (Object)((Block)InitBlocks.KEYBOARD.get()), (Object)((Block)InitBlocks.GOMOKU.get()), (Object)((Block)InitBlocks.CCHESS.get()), (Object)((Block)InitBlocks.WCHESS.get())).stream().flatMap(block -> block.getStateDefinition().getPossibleStates().stream()).collect(ImmutableSet.toImmutableSet());
    private static final Set<BlockState> BEDS = (Set)ImmutableList.of((Object)((Block)InitBlocks.MAID_BED.get())).stream().flatMap(block -> block.getStateDefinition().getPossibleStates().stream()).filter(blockState -> blockState.getValue((Property)BedBlock.PART) == BedPart.HEAD).filter(blockState -> (Boolean)blockState.getValue((Property)BedBlock.OCCUPIED) == false).collect(ImmutableSet.toImmutableSet());
    private static final Set<BlockState> HOME_MEAL = (Set)ImmutableList.of((Object)((Block)InitBlocks.PICNIC_MAT.get())).stream().flatMap(block -> block.getStateDefinition().getPossibleStates().stream()).filter(blockState -> ((PicnicMatPart)((Object)((Object)blockState.getValue(BlockPicnicMat.PART)))).isCenter()).collect(ImmutableSet.toImmutableSet());
    private static final Set<BlockState> SCARECROW = (Set)ImmutableList.of((Object)((Block)InitBlocks.SCARECROW.get())).stream().flatMap(block -> block.getStateDefinition().getPossibleStates().stream()).filter(blockState -> blockState.getValue(BlockScarecrow.HALF) == DoubleBlockHalf.LOWER).collect(ImmutableSet.toImmutableSet());

    public static PoiType getMaidBed() {
        return new PoiType(BEDS, 0, 1);
    }

    public static PoiType getJoyBlock() {
        return new PoiType(JOYS, 0, 1);
    }

    public static PoiType getHomeMeal() {
        return new PoiType(HOME_MEAL, 0, 1);
    }

    public static PoiType getScarecrow() {
        return new PoiType(SCARECROW, 0, 1);
    }
}

