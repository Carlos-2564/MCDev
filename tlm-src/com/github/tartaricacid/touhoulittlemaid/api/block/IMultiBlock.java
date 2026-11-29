/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate
 */
package com.github.tartaricacid.touhoulittlemaid.api.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;

public interface IMultiBlock {
    public boolean isCoreBlock(BlockState var1);

    public boolean directionIsSuitable(Direction var1);

    public BlockPos getCenterPos(Direction var1);

    public StructureTemplate getTemplate(ServerLevel var1, Direction var2);

    public boolean isMatch(Level var1, BlockPos var2, Direction var3, StructureTemplate var4);

    public void build(Level var1, BlockPos var2, Direction var3, StructureTemplate var4);
}

