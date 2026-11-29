package com.maidsurvivalai.ai;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ITool;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.LLMCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.IntegerParameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.ObjectParameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.Parameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.StringParameter;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.maidsurvivalai.survival.SurvivalData;
import com.maidsurvivalai.survival.SurvivalGoal;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.maidsurvivalai.survival.SurvivalState;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;

import java.util.Arrays;
import java.util.List;

/**
 * Lets the language model force a survival goal, or hand control back to the
 * automatic rotation with {@code goal = auto}.
 */
public class SurvivalGoalTool implements ITool<SurvivalGoalTool.Args> {

    public static final String TOOL_ID = "set_survival_goal";
    private static final String GOAL_PARAMETER = "goal";
    private static final String ENTITY_PARAMETER = "entity_id";
    private static final String AUTO = "auto";

    private static final Codec<Args> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf(GOAL_PARAMETER).forGetter(Args::goal),
            Codec.INT.optionalFieldOf(ENTITY_PARAMETER, -1).forGetter(Args::entityId)
    ).apply(instance, Args::new));

    @Override
    public String id() {
        return TOOL_ID;
    }

    @Override
    public String summary(EntityMaid maid) {
        return "Change what this maid is currently FOCUSING ON, without changing her work task. "
                + "Use wood to mine trees, ore to mine ores, farm to open ground and sow crops, sow to only plant on "
                + "farmland that already exists, harvest to only collect ripe crops (nothing is sown), explore to roam, "
                + "idle to stop gathering, or auto to let her rotate goals by herself. "
                + "IMPORTANT: when the maid's work task is already the autonomous survival task, ALWAYS use this tool "
                + "for orders like 'go mining', 'chop trees', 'farm', 'harvest', 'explore' or 'stop working'. "
                + "Do NOT call switch_work_task for those orders: it replaces her work task (for example with idle) "
                + "and silently disables the whole survival AI. "
                + "When you force ore, she may dig a staircase shaft down to look for ores if no ore is reachable near the surface.";
    }

    @Override
    public Parameter parameters(ObjectParameter root, EntityMaid maid) {
        StringParameter goal = StringParameter.create()
                .setDescription("The focus to force: idle, wood, ore, farm, sow, harvest, explore or build. Use 'auto' to resume the automatic rotation. "
                        + "This is the correct parameter for orders such as mining, chopping, farming, exploring or building a hut.");
        goal.addEnumValues(goalValues().toArray(new String[0]));
        root.addProperties(GOAL_PARAMETER, goal);
        IntegerParameter entityId = IntegerParameter.create()
                .setDescription("Optional maid entity id, only needed when several maids are around.");
        root.addProperties(ENTITY_PARAMETER, entityId, false);
        return root;
    }

    private static List<String> goalValues() {
        List<String> values = Arrays.stream(SurvivalGoal.values())
                // GATHER is an internal provisioning detour, never a player facing goal.
                .filter(goal -> goal != SurvivalGoal.GATHER)
                .map(SurvivalGoal::getSerializedName)
                .collect(java.util.stream.Collectors.toCollection(java.util.ArrayList::new));
        values.add(AUTO);
        return values;
    }

    @Override
    public Codec<Args> codec() {
        return CODEC;
    }

    @Override
    public LLMCallback onCall(String toolId, Args args, LLMCallback callback) {
        EntityMaid maid = callback.getMaid();
        String requested = args.goal() == null ? "" : args.goal().trim().toLowerCase(java.util.Locale.ROOT);
        SurvivalState state = SurvivalData.get(maid);

        // A language model may have switched her work task away from survival before
        // calling this tool; attach it again so the goal actually has an effect.
        SurvivalLogic.ensureSurvivalTask(maid);

        if (AUTO.equals(requested)) {
            SurvivalLogic.resetBuildSite(maid);
            state.setForced(false);
            state.setGoal(SurvivalGoal.IDLE);
            state.setPendingGoal(SurvivalGoal.IDLE);
            state.setPendingTool("");
            state.setStartedAt(0L);
            SurvivalData.sync(maid, state);
            maid.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
            maid.getBrain().eraseMemory(InitEntities.TARGET_POS.get());
            callback.addToolResult("Survival goal of %s is back to automatic rotation.".formatted(maid.getName().getString()), toolId);
            return callback;
        }

        SurvivalGoal goal = SurvivalGoal.byName(requested);
        if (!goal.getSerializedName().equals(requested)) {
            String message = ITool.invalidParam(GOAL_PARAMETER, goalValues(),
                    "Unknown survival goal '%s'".formatted(requested));
            callback.addToolResult(message, toolId);
            return callback;
        }

        if (goal != SurvivalGoal.BUILD) {
            // Only the build order keeps a site; every other order drops the old one so a
            // later build does not try to continue a hut somebody already finished by hand.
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
        callback.addToolResult("Survival goal of %s is now %s (work task %s).".formatted(maid.getName().getString(),
                goal.getSerializedName(), SurvivalLogic.currentTaskId(maid)), toolId);
        return callback;
    }

    public record Args(String goal, int entityId) {
    }
}