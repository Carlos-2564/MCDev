package com.maidsurvivalai.survival.task;

import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidCheckRateTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.maidsurvivalai.SurvivalConfig;
import com.maidsurvivalai.survival.SurvivalData;
import com.maidsurvivalai.survival.SurvivalGoal;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.maidsurvivalai.survival.SurvivalState;
import com.maidsurvivalai.survival.SurvivalTool;
import com.maidsurvivalai.survival.ToolCrafting;
import com.google.common.collect.ImmutableMap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;

/**
 * Self provisioning layer.
 *
 * <p>When the current goal needs a tool the maiden does not own, this behaviour
 * first tries to equip a tool that already sits in her backpack, then tries to
 * craft one from the materials she carries, and finally, when the materials are
 * missing, switches her into {@link SurvivalGoal#GATHER} so the chopping and
 * cobblestone behaviours collect what is needed. Once the tool exists the
 * interrupted goal is restored.</p>
 */
public class MaidSurvivalCraftTask extends MaidCheckRateTask {

    private SurvivalTool target;

    public MaidSurvivalCraftTask() {
        super(ImmutableMap.of());
        this.setMaxCheckRate(20);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, EntityMaid maid) {
        if (!super.checkExtraStartConditions(level, maid)) {
            return false;
        }
        if (!SurvivalConfig.ENABLED.get()) {
            this.target = null;
            return false;
        }
        SurvivalTool tool = ToolCrafting.provisionTarget(maid);
        this.target = tool;
        if (tool == null) {
            return false;
        }
        ToolCrafting.Status status = ToolCrafting.evaluate(maid, tool);
        if (status == ToolCrafting.Status.READY) {
            // The tool is around already: put the best tier of it into her hands.
            ToolCrafting.equipBest(maid, tool);
            return false;
        }
        return true;
    }

    @Override
    protected void start(ServerLevel level, EntityMaid maid, long gameTime) {
        SurvivalTool tool = this.target;
        if (tool == null) {
            return;
        }
        SurvivalState state = SurvivalData.get(maid);
        ToolCrafting.Status status = ToolCrafting.evaluate(maid, tool);

        if (status == ToolCrafting.Status.CRAFTABLE && ToolCrafting.tryCraft(maid, tool)) {
            this.restoreGoal(maid, gameTime);
            return;
        }

        if (state.getGoal() == SurvivalGoal.GATHER) {
            long limit = 2L * SurvivalConfig.GOAL_DURATION_TICKS.get();
            boolean stuck = status == ToolCrafting.Status.BLOCKED
                    || gameTime - state.getStartedAt() > limit;
            if (stuck || ToolCrafting.hasTool(maid, tool)) {
                this.restoreGoal(maid, gameTime);
            }
            return;
        }

        if (status != ToolCrafting.Status.NEED_WOOD && status != ToolCrafting.Status.NEED_STONE) {
            return;
        }

        state.setPendingGoal(state.getGoal());
        state.setPendingTool(tool.getId());
        state.setGoal(SurvivalGoal.GATHER);
        state.setStartedAt(gameTime);
        SurvivalData.set(maid, state);
        this.clearTargets(maid);
        SurvivalLogic.log(maid, "missing tool " + tool.getId() + " (" + status.name().toLowerCase(java.util.Locale.ROOT)
                + "), gathering materials for goal " + state.getPendingGoal().getSerializedName());
    }

    @Override
    protected boolean canStillUse(ServerLevel level, EntityMaid maid, long gameTime) {
        return false;
    }

    /**
     * Returns to the goal that was interrupted by the provisioning detour.
     */
    private void restoreGoal(EntityMaid maid, long gameTime) {
        SurvivalState state = SurvivalData.get(maid);
        SurvivalGoal back = state.getPendingGoal();
        if (back == SurvivalGoal.GATHER || !SurvivalLogic.isGoalAllowed(maid, back)) {
            back = SurvivalLogic.pickNextGoal(maid, back);
        }
        state.setGoal(back);
        state.setPendingGoal(SurvivalGoal.IDLE);
        state.setPendingTool("");
        state.setStartedAt(gameTime);
        SurvivalData.set(maid, state);
        this.clearTargets(maid);
        SurvivalLogic.log(maid, "provisioning finished, back to goal " + back.getSerializedName());
    }

    private void clearTargets(EntityMaid maid) {
        maid.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
        maid.getBrain().eraseMemory(InitEntities.TARGET_POS.get());
    }
}