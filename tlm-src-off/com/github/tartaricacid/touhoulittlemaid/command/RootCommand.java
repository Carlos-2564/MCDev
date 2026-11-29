/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.commands.Commands
 */
package com.github.tartaricacid.touhoulittlemaid.command;

import com.github.tartaricacid.touhoulittlemaid.command.subcommand.AIChatCommand;
import com.github.tartaricacid.touhoulittlemaid.command.subcommand.BackupCommand;
import com.github.tartaricacid.touhoulittlemaid.command.subcommand.MaidCommand;
import com.github.tartaricacid.touhoulittlemaid.command.subcommand.MaidNumCommand;
import com.github.tartaricacid.touhoulittlemaid.command.subcommand.PackCommand;
import com.github.tartaricacid.touhoulittlemaid.command.subcommand.PowerCommand;
import com.github.tartaricacid.touhoulittlemaid.debug.command.MaidDebugCommand;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public final class RootCommand {
    private static final String ROOT_NAME = "tlm";

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        LiteralArgumentBuilder root = (LiteralArgumentBuilder)Commands.literal((String)ROOT_NAME).requires(source -> source.hasPermission(2));
        root.then(PackCommand.get());
        root.then(PowerCommand.get());
        root.then(MaidNumCommand.get());
        root.then(MaidDebugCommand.get());
        root.then(AIChatCommand.get());
        root.then(MaidCommand.get());
        root.then(BackupCommand.get());
        dispatcher.register(root);
    }
}

