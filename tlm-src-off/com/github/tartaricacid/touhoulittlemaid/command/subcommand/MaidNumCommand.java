/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 *  net.minecraft.commands.arguments.EntityArgument
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Player
 */
package com.github.tartaricacid.touhoulittlemaid.command.subcommand;

import com.github.tartaricacid.touhoulittlemaid.capability.MaidNumCapabilityProvider;
import com.github.tartaricacid.touhoulittlemaid.command.arguments.HandleTypeArgument;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Collection;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;

public final class MaidNumCommand {
    private static final String MAID_NUM_NAME = "maid_num";
    private static final String GET_NAME = "get";
    private static final String HANDLE_NAME = "handle";
    private static final String TARGETS_NAME = "targets";
    private static final String COUNT_NAME = "count";

    public static LiteralArgumentBuilder<CommandSourceStack> get() {
        LiteralArgumentBuilder pack = Commands.literal((String)MAID_NUM_NAME);
        RequiredArgumentBuilder targets = Commands.argument((String)TARGETS_NAME, (ArgumentType)EntityArgument.players());
        RequiredArgumentBuilder count = Commands.argument((String)COUNT_NAME, (ArgumentType)IntegerArgumentType.integer((int)0));
        RequiredArgumentBuilder handleType = Commands.argument((String)HANDLE_NAME, (ArgumentType)HandleTypeArgument.type());
        pack.then(Commands.literal((String)GET_NAME).then(targets.executes(MaidNumCommand::getMaidNum)));
        pack.then(handleType.then(targets.then(count.executes(MaidNumCommand::handleMaidNum))));
        return pack;
    }

    private static int handleMaidNum(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        Collection players = EntityArgument.getPlayers(context, (String)TARGETS_NAME);
        int count = IntegerArgumentType.getInteger(context, (String)COUNT_NAME);
        String type = HandleTypeArgument.getType(context, HANDLE_NAME);
        for (Player player : players) {
            switch (type) {
                case "set": {
                    player.getCapability(MaidNumCapabilityProvider.MAID_NUM_CAP, null).ifPresent(power -> power.set(count));
                    break;
                }
                case "add": {
                    player.getCapability(MaidNumCapabilityProvider.MAID_NUM_CAP, null).ifPresent(power -> power.add(count));
                    break;
                }
                case "min": {
                    player.getCapability(MaidNumCapabilityProvider.MAID_NUM_CAP, null).ifPresent(power -> power.min(count));
                    break;
                }
            }
        }
        ((CommandSourceStack)context.getSource()).sendSuccess(() -> Component.translatable((String)"commands.touhou_little_maid.maid_num.handle.info", (Object[])new Object[]{players.size()}), true);
        return 1;
    }

    private static int getMaidNum(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        for (Player player : EntityArgument.getPlayers(context, (String)TARGETS_NAME)) {
            player.getCapability(MaidNumCapabilityProvider.MAID_NUM_CAP, null).ifPresent(maidNum -> ((CommandSourceStack)context.getSource()).sendSuccess(() -> Component.translatable((String)"commands.touhou_little_maid.maid_num.get.info", (Object[])new Object[]{player.getScoreboardName(), maidNum.get()}), false));
        }
        return 1;
    }
}

