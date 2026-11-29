/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.BoolArgumentType
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.util.VisibleForDebug
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.ServerLevelAccessor
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.CropBlock
 *  net.minecraft.world.level.block.FarmBlock
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.debug.command;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidStealEdibleMoveBlockTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.VisibleForDebug;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.apache.commons.lang3.StringUtils;

@VisibleForDebug
public final class MaidDebugCommand {
    private static final String MAID_DEBUG_NAME = "debug";
    private static final String ENABLE = "enable";
    private static final String VALUE = "value";
    private static final String SPAWN_MAID = "spawn_maid";
    private static final String COUNT_NAME = "count";
    private static final String MODEL_ID = "model_id";
    private static final String SET_FARM = "set_farm";
    private static final String SIZE = "size";
    private static final String STEAL_EDIBLE = "steal_edible";

    public static LiteralArgumentBuilder<CommandSourceStack> get() {
        LiteralArgumentBuilder debug = Commands.literal((String)MAID_DEBUG_NAME);
        LiteralArgumentBuilder enable = Commands.literal((String)ENABLE);
        RequiredArgumentBuilder value = Commands.argument((String)VALUE, (ArgumentType)BoolArgumentType.bool());
        debug.then(enable.then(value.executes(MaidDebugCommand::enableDebug)));
        LiteralArgumentBuilder spawnMaid = Commands.literal((String)SPAWN_MAID);
        RequiredArgumentBuilder modelId = Commands.argument((String)MODEL_ID, (ArgumentType)StringArgumentType.string());
        RequiredArgumentBuilder count = Commands.argument((String)COUNT_NAME, (ArgumentType)IntegerArgumentType.integer((int)0));
        debug.then(spawnMaid.then(modelId.then(count.executes(MaidDebugCommand::spawnMaid))));
        LiteralArgumentBuilder setFarm = Commands.literal((String)SET_FARM);
        RequiredArgumentBuilder size = Commands.argument((String)SIZE, (ArgumentType)IntegerArgumentType.integer());
        debug.then(setFarm.then(size.executes(MaidDebugCommand::setFarm)));
        LiteralArgumentBuilder stealEdible = Commands.literal((String)STEAL_EDIBLE);
        RequiredArgumentBuilder stealValue = Commands.argument((String)VALUE, (ArgumentType)BoolArgumentType.bool());
        debug.then(stealEdible.then(stealValue.executes(MaidDebugCommand::stealEdible)));
        return debug;
    }

    private static int enableDebug(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        boolean value = BoolArgumentType.getBool(context, (String)VALUE);
        ServerPlayer serverPlayer = ((CommandSourceStack)context.getSource()).getPlayerOrException();
        if (value) {
            TouhouLittleMaid.DEBUG = true;
            serverPlayer.sendSystemMessage((Component)Component.translatable((String)"debug.touhou_little_maid.enable.true"));
        } else {
            TouhouLittleMaid.DEBUG = false;
            serverPlayer.sendSystemMessage((Component)Component.translatable((String)"debug.touhou_little_maid.enable.false"));
        }
        return 1;
    }

    private static int spawnMaid(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if (!TouhouLittleMaid.DEBUG) {
            return 1;
        }
        String modelId = StringArgumentType.getString(context, (String)MODEL_ID);
        int count = IntegerArgumentType.getInteger(context, (String)COUNT_NAME);
        ServerPlayer serverPlayer = ((CommandSourceStack)context.getSource()).getPlayerOrException();
        if (count > 0) {
            for (int i = 0; i < count; ++i) {
                BlockPos blockPos = serverPlayer.blockPosition();
                int x = blockPos.getX() + i % 10 + 1;
                int z = blockPos.getZ() + i / 10 + 1;
                ServerLevel level = serverPlayer.serverLevel();
                EntityMaid entityMaid = new EntityMaid((Level)level);
                entityMaid.setPos(x, blockPos.getY(), z);
                entityMaid.tame((Player)serverPlayer);
                if (StringUtils.isNotBlank((CharSequence)modelId)) {
                    entityMaid.setModelId(modelId);
                } else {
                    entityMaid.finalizeSpawn((ServerLevelAccessor)level, level.getCurrentDifficultyAt(serverPlayer.blockPosition()), MobSpawnType.SPAWN_EGG, null, null);
                }
                entityMaid.setInSittingPose(true);
                level.addFreshEntity((Entity)entityMaid);
            }
        }
        return 1;
    }

    private static int setFarm(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        if (!TouhouLittleMaid.DEBUG) {
            return 1;
        }
        int size = IntegerArgumentType.getInteger(context, (String)SIZE);
        ServerPlayer serverPlayer = ((CommandSourceStack)context.getSource()).getPlayerOrException();
        if (size > 0) {
            BlockPos blockPos = serverPlayer.blockPosition();
            Level level = serverPlayer.level;
            BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
            for (int x = -size; x < size; ++x) {
                for (int z = -size; z < size; ++z) {
                    BlockPos.MutableBlockPos pos = mutableBlockPos.setWithOffset((Vec3i)blockPos, x, -1, z);
                    if (x % 5 == 0 && z % 5 == 0) {
                        level.setBlockAndUpdate((BlockPos)pos, Blocks.WATER.defaultBlockState());
                        level.setBlockAndUpdate((BlockPos)pos.move(Direction.UP), Blocks.LILY_PAD.defaultBlockState());
                        continue;
                    }
                    level.setBlockAndUpdate((BlockPos)pos, (BlockState)Blocks.FARMLAND.defaultBlockState().setValue((Property)FarmBlock.MOISTURE, (Comparable)Integer.valueOf(7)));
                    level.setBlockAndUpdate((BlockPos)pos.move(Direction.UP), (BlockState)Blocks.WHEAT.defaultBlockState().setValue((Property)CropBlock.AGE, (Comparable)Integer.valueOf(7)));
                }
            }
        }
        return 1;
    }

    private static int stealEdible(CommandContext<CommandSourceStack> context) {
        MaidStealEdibleMoveBlockTask.DEBUG = BoolArgumentType.getBool(context, (String)VALUE);
        return 1;
    }
}

