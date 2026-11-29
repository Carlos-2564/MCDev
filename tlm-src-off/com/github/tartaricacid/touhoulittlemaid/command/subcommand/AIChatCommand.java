/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  net.minecraft.ChatFormatting
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 */
package com.github.tartaricacid.touhoulittlemaid.command.subcommand;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.ContextCategory;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.GameContextRegister;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.skill.SkillInstance;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.skill.SkillLoader;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ITool;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ToolRegister;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.site.AvailableSites;
import com.github.tartaricacid.touhoulittlemaid.command.subcommand.ChatTokensCommand;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class AIChatCommand {
    private static final String ROOT_NAME = "ai_chat";
    private static final String RELOAD_NAME = "reload";
    private static final String SKILL_NAME = "skill";
    private static final String TOOL_NAME = "tool";
    private static final String CONTEXT_NAME = "context";

    public static LiteralArgumentBuilder<CommandSourceStack> get() {
        LiteralArgumentBuilder root = LiteralArgumentBuilder.literal((String)ROOT_NAME);
        LiteralArgumentBuilder reload = LiteralArgumentBuilder.literal((String)RELOAD_NAME);
        LiteralArgumentBuilder skill = LiteralArgumentBuilder.literal((String)SKILL_NAME);
        LiteralArgumentBuilder tool = LiteralArgumentBuilder.literal((String)TOOL_NAME);
        LiteralArgumentBuilder context = LiteralArgumentBuilder.literal((String)CONTEXT_NAME);
        LiteralArgumentBuilder<CommandSourceStack> tokens = ChatTokensCommand.get();
        root.then(reload.executes(AIChatCommand::reload));
        root.then(skill.executes(AIChatCommand::showSkills));
        root.then(tool.executes(AIChatCommand::showTools));
        root.then(context.executes(AIChatCommand::showContexts));
        root.then(tokens);
        return root;
    }

    private static int reload(CommandContext<CommandSourceStack> context) {
        AvailableSites.init();
        SkillLoader.init();
        ((CommandSourceStack)context.getSource()).sendSuccess(() -> Component.translatable((String)"message.touhou_little_maid.ai_chat.reload_success"), true);
        return 1;
    }

    private static int showSkills(CommandContext<CommandSourceStack> context) {
        Map<String, SkillInstance> skills = SkillLoader.getAllSkills();
        if (skills.isEmpty()) {
            AIChatCommand.sendSuccess(context, "skill.empty");
            return 1;
        }
        AIChatCommand.sendSuccess(context, "skill.header");
        skills.forEach((name, skill) -> ((CommandSourceStack)context.getSource()).sendSuccess(() -> {
            MutableComponent nameComp = Component.literal((String)name).withStyle(ChatFormatting.YELLOW);
            MutableComponent descComp = Component.literal((String)skill.description()).withStyle(new ChatFormatting[]{ChatFormatting.GRAY, ChatFormatting.ITALIC});
            if (skill.isKnowledgeType()) {
                return AIChatCommand.component("skill.entry.knowledge", nameComp, descComp);
            }
            return AIChatCommand.component("skill.entry", nameComp, descComp);
        }, false));
        return 1;
    }

    private static int showTools(CommandContext<CommandSourceStack> context) {
        Map<String, ITool<?>> tools = ToolRegister.getAllTools();
        if (tools.isEmpty()) {
            AIChatCommand.sendSuccess(context, "tool.empty");
            return 1;
        }
        AIChatCommand.sendSuccess(context, "tool.header");
        tools.keySet().forEach(tool -> ((CommandSourceStack)context.getSource()).sendSuccess(() -> {
            MutableComponent nameComp = Component.literal((String)tool).withStyle(ChatFormatting.YELLOW);
            return AIChatCommand.component("tool.entry", nameComp);
        }, false));
        return 1;
    }

    private static int showContexts(CommandContext<CommandSourceStack> context) {
        List<ContextCategory> toolCategories = GameContextRegister.allToolCategories().stream().sorted(Comparator.comparing(ContextCategory::id)).toList();
        List<ContextCategory> promptCategories = GameContextRegister.allPromptCategories().stream().sorted(Comparator.comparing(ContextCategory::id)).toList();
        if (toolCategories.isEmpty() && promptCategories.isEmpty()) {
            AIChatCommand.sendSuccess(context, "context.empty");
            return 1;
        }
        AIChatCommand.sendSuccess(context, "context.tool.header");
        AIChatCommand.showContextCategoryList(context, toolCategories);
        AIChatCommand.sendSuccess(context, "context.prompt.header");
        AIChatCommand.showContextCategoryList(context, promptCategories);
        return 1;
    }

    private static void showContextCategoryList(CommandContext<CommandSourceStack> context, List<ContextCategory> categories) {
        if (categories.isEmpty()) {
            AIChatCommand.sendSuccess(context, "context.group.empty");
            return;
        }
        categories.forEach(category -> ((CommandSourceStack)context.getSource()).sendSuccess(() -> {
            String contextIds = GameContextRegister.getContextKeys(category.id()).stream().sorted().collect(Collectors.joining(", "));
            MutableComponent categoryComp = Component.literal((String)category.id()).withStyle(ChatFormatting.AQUA);
            MutableComponent idsComp = Component.literal((String)contextIds).withStyle(ChatFormatting.YELLOW);
            return AIChatCommand.component("context.entry", categoryComp, idsComp);
        }, false));
    }

    private static void sendSuccess(CommandContext<CommandSourceStack> context, String key) {
        ((CommandSourceStack)context.getSource()).sendSuccess(() -> AIChatCommand.component(key, new Object[0]), false);
    }

    private static Component component(String key, Object ... args) {
        return Component.translatable((String)("commands.touhou_little_maid.ai_chat." + key), (Object[])args);
    }
}

