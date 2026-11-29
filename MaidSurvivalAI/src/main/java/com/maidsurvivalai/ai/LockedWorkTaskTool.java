package com.maidsurvivalai.ai;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ITool;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.implement.SwitchWorkTaskTool;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.LLMCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.ObjectParameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.Parameter;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.maidsurvivalai.task.MaidSurvivalTask;
import com.mojang.serialization.Codec;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

/**
 * Replacement of the built in {@code switch_work_task} AI tool.
 *
 * <p>Touhou Little Maid registers its own tools before the {@code ILittleMaid} extensions are
 * visited, and {@code ToolRegister#register} does a plain map put, so registering this class
 * under the same tool id replaces the vanilla implementation for the whole game.</p>
 *
 * <p>Behaviour is identical to the vanilla tool, except that it refuses to move a maid away
 * from the autonomous survival task while the player locked her there. The refusal is a normal
 * tool result, so the language model can correct itself in the same turn by calling
 * {@code set_survival_goal}.</p>
 */
public final class LockedWorkTaskTool implements ITool<SwitchWorkTaskTool.Result> {

    private static final SwitchWorkTaskTool DELEGATE = new SwitchWorkTaskTool();

    private static final String BLOCKED = "Blocked: this maid is locked to the autonomous survival "
            + "work task (maidsurvivalai:survival), so her work task must not be changed. "
            + "Do not try another task id. If the player gave an order such as mining, chopping, "
            + "farming, exploring, waiting or taking back control, call set_survival_goal with "
            + "goal=ore, wood, farm, explore, idle or auto instead and keep this work task. "
            + "Tell the player she stays on autonomous survival.";

    private static final String LOCKED_NOTE = "\n\nThis maid is locked to the autonomous survival "
            + "work task. Using this tool to switch her to another task is refused; call "
            + "set_survival_goal to change what she focuses on instead.";

    @Override
    public String id() {
        return SwitchWorkTaskTool.TOOL_ID;
    }

    @Override
    public String summary(EntityMaid maid) {
        String base = DELEGATE.summary(maid);
        return isProtected(maid) ? base + LOCKED_NOTE : base;
    }

    @Override
    public Parameter parameters(ObjectParameter root, EntityMaid maid) {
        return DELEGATE.parameters(root, maid);
    }

    @Override
    public Codec<SwitchWorkTaskTool.Result> codec() {
        return DELEGATE.codec();
    }

    @Override
    public LLMCallback onCall(String toolId, SwitchWorkTaskTool.Result result, LLMCallback callback) {
        EntityMaid maid = callback.getMaid();
        if (maid != null && result != null && blocksSwitch(maid, result.id())) {
            SurvivalLogic.log(maid, "refused AI task switch to " + result.id() + ": task is locked");
            return callback.addToolResult(BLOCKED, toolId);
        }
        return DELEGATE.onCall(toolId, result, callback);
    }

    @Override
    public Component invocationSummaryComponent(SwitchWorkTaskTool.Result result) {
        return DELEGATE.invocationSummaryComponent(result);
    }

    /**
     * True when the maid is on the autonomous survival task and the player did not unlock her.
     * Manual switching through the maid GUI is not affected, only the language model is.
     */
    public static boolean isProtected(EntityMaid maid) {
        return maid != null && maid.getTask() instanceof MaidSurvivalTask && SurvivalLogic.isTaskLocked(maid);
    }

    private static boolean blocksSwitch(EntityMaid maid, ResourceLocation target) {
        if (target == null || MaidSurvivalTask.UID.equals(target)) {
            return false;
        }
        return isProtected(maid);
    }
}