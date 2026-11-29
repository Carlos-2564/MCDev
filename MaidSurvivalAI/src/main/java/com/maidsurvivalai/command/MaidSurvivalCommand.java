package com.maidsurvivalai.command;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.maidsurvivalai.MaidSurvivalAI;
import com.maidsurvivalai.survival.SurvivalData;
import com.maidsurvivalai.survival.SurvivalGoal;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.maidsurvivalai.survival.SurvivalState;
import com.maidsurvivalai.task.MaidSurvivalTask;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.ChatFormatting;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.Arrays;
import java.util.List;

/**
 * Deterministic escape hatch for the survival mode: no language model involved.
 * <p>
 * The AI chat route can switch a maid away from the survival task by calling Touhou Little
 * Maid's own {@code switch_work_task} tool, which stops every survival behaviour. These
 * commands let the player put her back without opening any GUI.
 */
@Mod.EventBusSubscriber(modid = MaidSurvivalAI.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class MaidSurvivalCommand {

    private static final double SEARCH_RADIUS = 16.0D;

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("msai")
                .then(Commands.literal("auto").executes(ctx -> auto(ctx.getSource())))
                .then(Commands.literal("status").executes(ctx -> status(ctx.getSource())))
                .then(Commands.literal("task").executes(ctx -> status(ctx.getSource())))
                .then(Commands.literal("lock").executes(ctx -> setLock(ctx.getSource(), true)))
                .then(Commands.literal("unlock").executes(ctx -> setLock(ctx.getSource(), false)))
                .then(Commands.literal("goal")
                        .then(Commands.argument("goal", StringArgumentType.word())
                                .executes(ctx -> goal(ctx.getSource(),
                                        StringArgumentType.getString(ctx, "goal"))))));
    }

    private static int auto(net.minecraft.commands.CommandSourceStack source) {
        EntityMaid maid = findMaid(source);
        if (maid == null) {
            return noMaid(source);
        }
        SurvivalLogic.ensureSurvivalTask(maid);
        SurvivalLogic.forceRestoreHomeMode(maid);
        SurvivalLogic.resetBuildSite(maid);
        SurvivalState state = SurvivalData.get(maid);
        state.setForced(false);
        state.setGoal(SurvivalGoal.IDLE);
        state.setPendingGoal(SurvivalGoal.IDLE);
        state.setPendingTool("");
        state.setStartedAt(0L);
        SurvivalData.sync(maid, state);
        maid.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
        maid.getBrain().eraseMemory(InitEntities.TARGET_POS.get());
        source.sendSuccess(() -> Component.translatable("command.maidsurvivalai.auto", maid.getName())
                .withStyle(ChatFormatting.GREEN), false);
        SurvivalLogic.log(maid, "automatic survival restored by command");
        return 1;
    }

    private static int status(net.minecraft.commands.CommandSourceStack source) {
        EntityMaid maid = findMaid(source);
        if (maid == null) {
            return noMaid(source);
        }
        String task = SurvivalLogic.currentTaskId(maid);
        source.sendSuccess(() -> Component.translatable("command.maidsurvivalai.status",
                maid.getName(), SurvivalLogic.describeStatus(maid)).withStyle(ChatFormatting.GRAY), false);
        source.sendSuccess(() -> Component.translatable("command.maidsurvivalai.task",
                maid.getName(), task).withStyle(ChatFormatting.GRAY), false);
        source.sendSuccess(() -> Component.translatable("command.maidsurvivalai.lock_status",
                maid.getName(), SurvivalLogic.isTaskLocked(maid)).withStyle(ChatFormatting.GRAY), false);
        return 1;
    }

    private static int setLock(net.minecraft.commands.CommandSourceStack source, boolean locked) {
        EntityMaid maid = findMaid(source);
        if (maid == null) {
            return noMaid(source);
        }
        SurvivalLogic.ensureSurvivalTask(maid);
        SurvivalLogic.setTaskLocked(maid, locked);
        source.sendSuccess(() -> Component.translatable(
                locked ? "command.maidsurvivalai.lock" : "command.maidsurvivalai.unlock",
                maid.getName()).withStyle(ChatFormatting.GREEN), false);
        return 1;
    }

    private static int goal(net.minecraft.commands.CommandSourceStack source, String raw) {
        EntityMaid maid = findMaid(source);
        if (maid == null) {
            return noMaid(source);
        }
        String requested = raw == null ? "" : raw.trim().toLowerCase(java.util.Locale.ROOT);
        SurvivalLogic.ensureSurvivalTask(maid);
        SurvivalState state = SurvivalData.get(maid);
        if ("auto".equals(requested)) {
            SurvivalLogic.forceRestoreHomeMode(maid);
            SurvivalLogic.resetBuildSite(maid);
            state.setForced(false);
            state.setGoal(SurvivalGoal.IDLE);
            state.setPendingGoal(SurvivalGoal.IDLE);
            state.setPendingTool("");
            state.setStartedAt(0L);
            SurvivalData.sync(maid, state);
            source.sendSuccess(() -> Component.translatable("command.maidsurvivalai.auto", maid.getName())
                    .withStyle(ChatFormatting.GREEN), false);
            return 1;
        }
        SurvivalGoal goal = SurvivalGoal.byName(requested);
        if (!goal.getSerializedName().equals(requested) || goal == SurvivalGoal.GATHER) {
            source.sendFailure(Component.translatable("command.maidsurvivalai.bad_goal", raw,
                    String.join(", ", goalNames())));
            return 0;
        }
        if (goal != SurvivalGoal.BUILD) {
            SurvivalLogic.resetBuildSite(maid);
        }
        state.setGoal(goal);
        state.setForced(true);
        state.setPendingGoal(SurvivalGoal.IDLE);
        state.setPendingTool("");
        state.setStartedAt(maid.level().getGameTime());
        SurvivalData.sync(maid, state);
        maid.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
        maid.getBrain().eraseMemory(InitEntities.TARGET_POS.get());
        source.sendSuccess(() -> Component.translatable("command.maidsurvivalai.goal", maid.getName(),
                goal.getSerializedName()).withStyle(ChatFormatting.GREEN), false);
        return 1;
    }

    private static List<String> goalNames() {
        return Arrays.stream(SurvivalGoal.values())
                .filter(goal -> goal != SurvivalGoal.GATHER)
                .map(SurvivalGoal::getSerializedName)
                .collect(java.util.stream.Collectors.toCollection(java.util.ArrayList::new));
    }

    private static EntityMaid findMaid(net.minecraft.commands.CommandSourceStack source) {
        ServerPlayer player = source.getPlayer();
        if (player == null) {
            return null;
        }
        List<EntityMaid> maids = player.level().getEntitiesOfClass(EntityMaid.class,
                player.getBoundingBox().inflate(SEARCH_RADIUS),
                maid -> maid.isAlive() && maid.isOwnedBy(player));
        return maids.stream()
                .min(java.util.Comparator.comparingDouble(player::distanceToSqr))
                .orElse(null);
    }

    private static int noMaid(net.minecraft.commands.CommandSourceStack source) {
        source.sendFailure(Component.translatable("command.maidsurvivalai.no_maid",
                (int) SEARCH_RADIUS));
        return 0;
    }

    private MaidSurvivalCommand() {
    }
}