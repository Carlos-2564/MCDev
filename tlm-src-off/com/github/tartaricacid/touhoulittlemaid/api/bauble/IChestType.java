/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.entity.BlockEntity
 */
package com.github.tartaricacid.touhoulittlemaid.api.bauble;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.entity.BlockEntity;

public interface IChestType {
    public static final int ALLOW_COUNT = 0;
    public static final int DENY_COUNT = Integer.MAX_VALUE;

    public boolean isChest(BlockEntity var1);

    public boolean canOpenByPlayer(BlockEntity var1, Player var2);

    public int getOpenCount(BlockGetter var1, BlockPos var2, BlockEntity var3);
}

