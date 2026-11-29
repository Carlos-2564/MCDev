/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelReader
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.DoorBlock
 *  net.minecraft.world.level.block.FenceGateBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.pathfinder.BlockPathTypes
 *  net.minecraft.world.level.pathfinder.Node
 *  net.minecraft.world.level.pathfinder.WalkNodeEvaluator
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.navigation;

import com.github.tartaricacid.touhoulittlemaid.datagen.tag.TagBlock;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MaidNodeEvaluator
extends WalkNodeEvaluator {
    public BlockPathTypes getBlockPathType(BlockGetter level, int pX, int pY, int pZ) {
        return this.getMaidBlockPathTypeStatic(level, new BlockPos.MutableBlockPos(pX, pY, pZ));
    }

    public int getNeighbors(Node[] outputArray, Node node) {
        int nodeId = super.getNeighbors(outputArray, node);
        return this.createClimbNode(nodeId, outputArray, node);
    }

    protected int createClimbNode(int nodeId, Node[] nodes, Node origin) {
        EntityMaid maid;
        Mob mob = this.mob;
        if (mob instanceof EntityMaid && (maid = (EntityMaid)mob).getConfigManager().isActiveClimbing()) {
            BlockPos.MutableBlockPos downPos;
            BlockPos.MutableBlockPos upPos = new BlockPos.MutableBlockPos(origin.x, origin.y + 1, origin.z);
            if (MaidNodeEvaluator.isMaidCanClimbBlock((BlockPos)upPos, maid)) {
                Node node = this.getNode((BlockPos)upPos);
                if (!node.closed) {
                    node.costMalus = 0.0f;
                    node.type = BlockPathTypes.WALKABLE;
                    if (nodeId + 1 < nodes.length) {
                        nodes[nodeId++] = node;
                    }
                }
            }
            if (MaidNodeEvaluator.isMaidCanClimbBlock((BlockPos)(downPos = new BlockPos.MutableBlockPos(origin.x, origin.y - 1, origin.z)), maid)) {
                Node node = this.getNode((BlockPos)downPos);
                if (!node.closed) {
                    node.costMalus = 0.0f;
                    node.type = BlockPathTypes.WALKABLE;
                    if (nodeId + 1 < nodes.length) {
                        nodes[nodeId++] = node;
                    }
                }
            }
        }
        return nodeId;
    }

    private BlockPathTypes getMaidBlockPathTypeStatic(BlockGetter level, BlockPos.MutableBlockPos pos) {
        int x = pos.getX();
        int y = pos.getY();
        int z = pos.getZ();
        BlockPathTypes type = this.getMaidBlockPathTypeRaw(level, (BlockPos)pos);
        if (type == BlockPathTypes.OPEN && y >= level.getMinBuildHeight() + 1) {
            BlockPathTypes typeBelow = this.getMaidBlockPathTypeRaw(level, (BlockPos)pos.set(x, y - 1, z));
            BlockPathTypes blockPathTypes = type = typeBelow != BlockPathTypes.WALKABLE && typeBelow != BlockPathTypes.OPEN && typeBelow != BlockPathTypes.WATER && typeBelow != BlockPathTypes.LAVA ? BlockPathTypes.WALKABLE : BlockPathTypes.OPEN;
            if (typeBelow == BlockPathTypes.DAMAGE_FIRE) {
                type = BlockPathTypes.DAMAGE_FIRE;
            }
            if (typeBelow == BlockPathTypes.DAMAGE_OTHER) {
                type = BlockPathTypes.DAMAGE_OTHER;
            }
            if (typeBelow == BlockPathTypes.STICKY_HONEY) {
                type = BlockPathTypes.STICKY_HONEY;
            }
            if (typeBelow == BlockPathTypes.POWDER_SNOW) {
                type = BlockPathTypes.DANGER_POWDER_SNOW;
            }
            if (typeBelow == BlockPathTypes.DAMAGE_CAUTIOUS) {
                type = BlockPathTypes.DAMAGE_CAUTIOUS;
            }
        }
        if (type == BlockPathTypes.WALKABLE) {
            type = MaidNodeEvaluator.checkNeighbourBlocks((BlockGetter)level, (BlockPos.MutableBlockPos)pos.set(x, y, z), (BlockPathTypes)type);
        }
        return type;
    }

    private BlockPathTypes getMaidBlockPathTypeRaw(BlockGetter level, BlockPos pos) {
        EntityMaid maid;
        Mob mob;
        EntityMaid maid2;
        Mob mob2 = this.mob;
        if (mob2 instanceof EntityMaid && (maid2 = (EntityMaid)mob2).isWithinRestriction() && !maid2.isWithinRestriction(pos)) {
            return BlockPathTypes.BLOCKED;
        }
        BlockState blockState = level.getBlockState(pos);
        if (blockState.is(TagBlock.MAID_AVOID_BLOCK)) {
            return BlockPathTypes.DAMAGE_OTHER;
        }
        BlockPathTypes pathType = blockState.getBlockPathType(level, pos, null);
        if (pathType != null) {
            return pathType;
        }
        if (blockState.isAir()) {
            return BlockPathTypes.OPEN;
        }
        if (blockState.getBlock() instanceof FenceGateBlock) {
            pathType = (Boolean)blockState.getValue((Property)FenceGateBlock.OPEN) != false ? BlockPathTypes.DOOR_OPEN : BlockPathTypes.DOOR_WOOD_CLOSED;
        } else {
            mob = this.mob;
            if (mob instanceof EntityMaid && this.canClimb(blockState, pos, maid = (EntityMaid)mob)) {
                pathType = BlockPathTypes.WALKABLE;
            } else {
                pathType = WalkNodeEvaluator.getBlockPathTypeRaw((BlockGetter)level, (BlockPos)pos);
                if (!this.heightCheckExclusions(pathType)) {
                    VoxelShape shape = blockState.getCollisionShape(level, pos);
                    double maxY = shape.max(Direction.Axis.Y);
                    if (pathType != BlockPathTypes.BLOCKED && maxY > 0.5) {
                        pathType = BlockPathTypes.BLOCKED;
                    }
                }
            }
        }
        if (pathType == BlockPathTypes.DOOR_WOOD_CLOSED && (mob = this.mob) instanceof EntityMaid) {
            maid = (EntityMaid)mob;
            if (!this.canOpenDoor(blockState.getBlock(), maid)) {
                pathType = BlockPathTypes.DOOR_IRON_CLOSED;
            }
        }
        return pathType;
    }

    private boolean heightCheckExclusions(BlockPathTypes pathType) {
        return pathType == BlockPathTypes.DOOR_OPEN || pathType == BlockPathTypes.DOOR_WOOD_CLOSED;
    }

    private boolean canOpenDoor(Block block, EntityMaid maid) {
        if (block instanceof DoorBlock) {
            return maid.getConfigManager().isOpenDoor();
        }
        if (block instanceof FenceGateBlock) {
            return maid.getConfigManager().isOpenFenceGate();
        }
        return true;
    }

    private boolean canClimb(BlockState blockState, BlockPos blockPos, EntityMaid maid) {
        if (MaidNodeEvaluator.isMaidCanClimbBlock(blockState, blockPos, maid)) {
            return maid.getConfigManager().isActiveClimbing();
        }
        return false;
    }

    public static boolean isMaidCanClimbBlock(BlockPos blockPos, EntityMaid maid) {
        Level level = maid.level;
        BlockState blockState = level.getBlockState(blockPos);
        return MaidNodeEvaluator.isMaidCanClimbBlock(blockState, blockPos, maid);
    }

    public static boolean isMaidCanClimbBlock(BlockState blockState, BlockPos blockPos, EntityMaid maid) {
        return blockState.isLadder((LevelReader)maid.level, blockPos, (LivingEntity)maid);
    }
}

