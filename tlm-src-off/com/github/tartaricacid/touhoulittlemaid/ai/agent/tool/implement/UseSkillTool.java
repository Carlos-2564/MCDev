/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.serialization.Codec
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.implement;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.skill.SkillInstance;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.skill.SkillLoader;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ITool;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.LLMCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.MaidAIChatManager;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.grounded.GroundedAnswerCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.ObjectParameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.Parameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.StringParameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMClient;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class UseSkillTool
implements ITool<String> {
    public static final String TOOL_ID = "use_skill";
    private static final String NAME_PARAMETER_ID = "name";
    private static final String SUMMARY = "Load a skill to get detailed instructions for a specific task.\nSkills provide specialized knowledge and guidance. Use this when a task matches an available skill.\n".trim();
    private static final String PARAMETER_DESC = "The exact skill name to load.\nChoose one of the available skill names exposed in this schema. Do not invent names.\n".trim();
    private static final Codec<String> CODEC = Codec.STRING.fieldOf("name").codec();

    @Override
    public String id() {
        return TOOL_ID;
    }

    @Override
    public String summary(EntityMaid maid) {
        return SUMMARY;
    }

    @Override
    public Parameter parameters(ObjectParameter root, EntityMaid maid) {
        Map<String, SkillInstance> skills = SkillLoader.getAllSkills();
        StringParameter skillId = StringParameter.create();
        skillId.setDescription(PARAMETER_DESC);
        if (!skills.isEmpty()) {
            skillId.addEnumValues((String[])skills.keySet().toArray(String[]::new));
        }
        root.addProperties(NAME_PARAMETER_ID, skillId);
        return root;
    }

    @Override
    public Codec<String> codec() {
        return CODEC;
    }

    @Override
    public LLMCallback onCall(String toolId, String result, LLMCallback callback) {
        return callback;
    }

    @Override
    public CompletableFuture<LLMCallback> onCallAsync(String toolCallId, String result, LLMCallback callback, LLMClient client) {
        SkillInstance selected = SkillLoader.getSkill(result);
        if (selected == null) {
            ArrayList values = Lists.newArrayList(SkillLoader.getAllSkills().keySet());
            String text = "Unknown skill name '%s'".formatted(result);
            String invalidMsg = ITool.invalidParam(NAME_PARAMETER_ID, values, text);
            LLMCallback toolResult = callback.addToolResult(invalidMsg, toolCallId);
            return CompletableFuture.completedFuture(toolResult);
        }
        if (selected.isKnowledgeType()) {
            long bubbleId = callback.getWaitingChatBubbleId();
            MaidAIChatManager chatManager = callback.getChatManager();
            String knowledge = this.getKnowledge(selected, chatManager);
            CompletableFuture<String> summaryFuture = new CompletableFuture<String>();
            GroundedAnswerCallback groundedAnswerCallback = new GroundedAnswerCallback(chatManager, knowledge, bubbleId, summaryFuture);
            client.chat(groundedAnswerCallback);
            return ((CompletableFuture)summaryFuture.orTimeout(10L, TimeUnit.SECONDS).handleAsync((summary, throwable) -> {
                CompletableFuture finalResult = new CompletableFuture();
                callback.runOnServerThread(() -> {
                    if (throwable != null) {
                        String error = "Error: " + throwable.getMessage();
                        finalResult.complete(callback.addToolResult(error, toolCallId));
                    } else {
                        String handleSummary = "Source: Minecraft Wiki\nSummary: " + summary;
                        finalResult.complete(callback.addToolResult(handleSummary, toolCallId));
                    }
                });
                return finalResult;
            }, Runnable::run)).thenCompose(f -> f);
        }
        String body = selected.body().trim();
        LLMCallback toolResult = callback.addToolResult(body, toolCallId);
        return CompletableFuture.completedFuture(toolResult);
    }

    @Override
    public String invocationSummary(String result) {
        return "%s { %s }".formatted(TOOL_ID, result);
    }

    private String getKnowledge(SkillInstance selected, MaidAIChatManager chatManager) {
        Object knowledge = selected.body();
        String langKey = chatManager.getChatLanguage().replace('-', '_').toLowerCase(Locale.ENGLISH);
        String fileName = langKey + ".md";
        Map<String, String> references = selected.references();
        if (references.containsKey(fileName)) {
            knowledge = (String)knowledge + references.get(fileName);
        } else if (references.containsKey("en_us.md")) {
            knowledge = (String)knowledge + references.get("en_us.md");
        }
        return knowledge;
    }
}

