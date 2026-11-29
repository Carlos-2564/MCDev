package com.maidsurvivalai.ai;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ITool;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.LLMCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.ObjectParameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.Parameter;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.mojang.serialization.Codec;

/**
 * Lets the language model ask how the maiden is currently doing.
 */
public class SurvivalStatusTool implements ITool<String> {

    public static final String TOOL_ID = "query_survival_status";

    @Override
    public String id() {
        return TOOL_ID;
    }

    @Override
    public String summary(EntityMaid maid) {
        return "Report the autonomous survival status of this maid: current goal, health, hunger, tools, seeds and nearby threats.";
    }

    @Override
    public Parameter parameters(ObjectParameter root, EntityMaid maid) {
        root.setDescription("Returns a human readable survival report of the maid. It takes no arguments.");
        return root;
    }

    @Override
    public Codec<String> codec() {
        return Codec.unit("");
    }

    @Override
    public LLMCallback onCall(String toolId, String args, LLMCallback callback) {
        EntityMaid maid = callback.getMaid();
        String report = "Survival report of %s: %s".formatted(maid.getName().getString(), SurvivalLogic.describeStatus(maid));
        callback.addToolResult(report, toolId);
        return callback;
    }
}