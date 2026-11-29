package com.maidsurvivalai.ai;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.AbstractMaidContext;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.GameContextRegister;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.maidsurvivalai.survival.SurvivalState;
import com.maidsurvivalai.task.MaidSurvivalTask;

/**
 * Extra game context entries so the language model can reason about the
 * survival goals without calling a tool first.
 */
public final class SurvivalContexts {

    public static final String STATUS_CATEGORY = "survival_status";
    public static final String THREAT_CATEGORY = "survival_threat";

    public static void register(GameContextRegister register) {
        register.registerCategory(STATUS_CATEGORY,
                "Autonomous survival goal and state of the maid.", true);
        register.registerContext(STATUS_CATEGORY, new GoalContext());
        register.registerContext(STATUS_CATEGORY, new SummaryContext());
        register.registerContext(STATUS_CATEGORY, new ToolPlanContext());
        register.registerContext(STATUS_CATEGORY, new TaskRoutingContext());

        register.registerCategory(THREAT_CATEGORY,
                "Nearby danger estimation used by the survival brain.", false);
        register.registerContext(THREAT_CATEGORY, new ThreatContext());
        register.registerContext(THREAT_CATEGORY, new ToolContext());
    }

    private static final class GoalContext extends AbstractMaidContext {
        private GoalContext() {
            super("survival_goal", "survival goal");
        }

        @Override
        public String getValue(EntityMaid maid) {
            return SurvivalLogic.describeGoal(maid);
        }
    }

    private static final class SummaryContext extends AbstractMaidContext {
        private SummaryContext() {
            super("survival_summary", "survival summary");
        }

        @Override
        public String getValue(EntityMaid maid) {
            SurvivalState state = SurvivalLogic.state(maid);
            return "goal %s, forced %s, health %d%%".formatted(state.getGoal().getSerializedName(),
                    state.isForced(), SurvivalLogic.healthPercent(maid));
        }
    }

    private static final class ToolPlanContext extends AbstractMaidContext {
        private ToolPlanContext() {
            super("survival_tool_plan", "tool plan");
        }

        @Override
        public String getValue(EntityMaid maid) {
            return SurvivalLogic.toolPlan(maid);
        }
    }

    /**
     * Steers the language model away from the built in switch_work_task tool. Ask for
     * "go mining" and a model may call switch_work_task with task_id=idle, which
     * replaces the survival work task and silently disables every survival behaviour.
     */
    private static final class TaskRoutingContext extends AbstractMaidContext {
        private TaskRoutingContext() {
            super("survival_task_routing", "work task routing");
        }

        @Override
        public String getValue(EntityMaid maid) {
            String task = SurvivalLogic.currentTaskId(maid);
            if (MaidSurvivalTask.UID.toString().equals(task)) {
                String lock = SurvivalLogic.isTaskLocked(maid)
                        ? " Task switching is LOCKED for her: switch_work_task is refused by the mod, so "
                                + "changing her work task through that tool cannot work. Use set_survival_goal."
                        : " Task switching is unlocked: switch_work_task still replaces the survival task, "
                                + "so prefer set_survival_goal for orders.";
                return "work task is maidsurvivalai:survival. For orders like mining, chopping, "
                        + "farming, exploring or stopping work, call set_survival_goal and keep this work task; "
                        + "do NOT call switch_work_task, it would replace the survival task (often with idle) "
                        + "and turn the survival AI off." + lock;
            }
            return "work task is %s. She is not on the autonomous survival task right now, so survival "
                    + "behaviour is inactive; switching her to task maidsurvivalai:survival turns it on."
                    .formatted(task);
        }
    }
    private static final class ThreatContext extends AbstractMaidContext {
        private ThreatContext() {
            super("nearby_monster", "nearby monster");
        }

        @Override
        public String getValue(EntityMaid maid) {
            return SurvivalLogic.nearestMonster(maid, SurvivalLogic.THREAT_RADIUS)
                    .map(monster -> "%s at %s blocks".formatted(monster.getName().getString(),
                            (int) Math.sqrt(maid.distanceToSqr(monster))))
                    .orElse("none within %d blocks".formatted((int) SurvivalLogic.THREAT_RADIUS));
        }
    }

    private static final class ToolContext extends AbstractMaidContext {
        private ToolContext() {
            super("combat_readiness", "combat readiness");
        }

        @Override
        public String getValue(EntityMaid maid) {
            return "weapon %s, retreating %s, health %d%%".formatted(
                    SurvivalLogic.hasWeapon(maid.getMainHandItem()),
                    SurvivalLogic.shouldRetreat(maid), SurvivalLogic.healthPercent(maid));
        }
    }

    private SurvivalContexts() {
    }
}