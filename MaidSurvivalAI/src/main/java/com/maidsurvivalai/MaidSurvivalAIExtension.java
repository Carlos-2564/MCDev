package com.maidsurvivalai;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.GameContextRegister;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ToolRegister;
import com.github.tartaricacid.touhoulittlemaid.api.ILittleMaid;
import com.github.tartaricacid.touhoulittlemaid.api.LittleMaidExtension;
import com.github.tartaricacid.touhoulittlemaid.entity.data.TaskDataRegister;
import com.github.tartaricacid.touhoulittlemaid.entity.task.TaskManager;
import com.maidsurvivalai.ai.LockedWorkTaskTool;
import com.maidsurvivalai.ai.SurvivalContexts;
import com.maidsurvivalai.ai.SurvivalGoalTool;
import com.maidsurvivalai.ai.SurvivalStatusTool;
import com.maidsurvivalai.survival.SurvivalData;
import com.maidsurvivalai.task.MaidSurvivalTask;
import net.minecraft.resources.ResourceLocation;

@LittleMaidExtension
public class MaidSurvivalAIExtension implements ILittleMaid {

    public MaidSurvivalAIExtension() {
        MaidSurvivalAI.LOGGER.info(
                "Maid Survival AI: Touhou Little Maid extension discovered."
        );
    }

    @Override
    public void addMaidTask(TaskManager manager) {
        MaidSurvivalTask task = new MaidSurvivalTask();
        manager.add(task);

        ResourceLocation uid = task.getUid();

        MaidSurvivalAI.LOGGER.info(
                "Maid Survival AI diagnostic: task in map = {}",
                TaskManager.getTaskMap().containsKey(uid)
        );

        MaidSurvivalAI.LOGGER.info(
                "Maid Survival AI diagnostic: task index size = {}",
                TaskManager.getTaskIndex().size()
        );
    }

    @Override
    public void registerTaskData(TaskDataRegister register) {
        SurvivalData.register(register);
        MaidSurvivalAI.LOGGER.info("Maid Survival AI: registered survival task data key.");
    }

    @Override
    public void registerAITool(ToolRegister register) {
        register.register(new SurvivalStatusTool());
        register.register(new SurvivalGoalTool());
        // Same id as the vanilla switch_work_task tool: this replaces it, so the language model
        // cannot quietly move a locked maid off the autonomous survival task.
        register.register(new LockedWorkTaskTool());
        MaidSurvivalAI.LOGGER.info("Maid Survival AI: registered AI tools.");
    }

    @Override
    public void registerAIMaidContext(GameContextRegister register) {
        SurvivalContexts.register(register);
        MaidSurvivalAI.LOGGER.info("Maid Survival AI: registered AI game contexts.");
    }
}