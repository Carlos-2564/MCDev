/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.world.level.levelgen.structure.BoundingBox
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task;

import com.github.tartaricacid.touhoulittlemaid.api.task.IFarmTask;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidFarmMoveTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.MaidPathFindingBFS;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.levelgen.structure.BoundingBox;

public class MaidFarmSurroundingMoveTask
extends MaidFarmMoveTask {
    private final BoundingBox checkRange;

    public MaidFarmSurroundingMoveTask(IFarmTask task, BoundingBox checkRange, float movementSpeed) {
        super(task, movementSpeed);
        this.checkRange = checkRange;
    }

    public MaidFarmSurroundingMoveTask(IFarmTask task, float movementSpeed) {
        this(task, new BoundingBox(-1, 0, -1, 1, 1, 1), movementSpeed);
    }

    @Override
    protected boolean checkPathReach(EntityMaid maid, MaidPathFindingBFS pathFinding, BlockPos pos) {
        for (int x = this.checkRange.minX(); x <= this.checkRange.maxX(); ++x) {
            for (int y = this.checkRange.minY(); y <= this.checkRange.maxY(); ++y) {
                for (int z = this.checkRange.minZ(); z <= this.checkRange.maxZ(); ++z) {
                    if (!pathFinding.canPathReach(pos.offset(x, y, z))) continue;
                    return true;
                }
            }
        }
        return false;
    }
}

