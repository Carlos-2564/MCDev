/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.net.MediaType
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.LivingEntity
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ITool;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ToolRegister;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.LLMCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.response.ResponseChat;
import com.github.tartaricacid.touhoulittlemaid.ai.service.ResponseCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.FunctionTool;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.ObjectParameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.Parameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.DefaultLLMSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMMessage;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.Role;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.LLMOpenAISite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.request.ChatCompletion;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.request.ResponseFormat;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.ChatCompletionResponse;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.Message;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.Usage;
import com.github.tartaricacid.touhoulittlemaid.capability.ChatTokensCapabilityProvider;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.AIConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.net.MediaType;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import org.apache.commons.lang3.StringUtils;

public class LLMOpenAIClient
implements LLMClient {
    protected static final Duration MAX_TIMEOUT = Duration.ofSeconds(60L);
    protected final HttpClient httpClient;
    protected final LLMOpenAISite site;

    public LLMOpenAIClient(HttpClient httpClient, LLMOpenAISite site) {
        this.httpClient = httpClient;
        this.site = site;
    }

    @Override
    public void chat(LLMCallback callback) {
        EntityMaid maid = callback.getMaid();
        URI url = URI.create(this.site.url());
        String apiKey = this.site.secretKey();
        String model = maid.getAiChatManager().getLLMModel();
        boolean isReasoningModel = this.site.isReasoningModel(model);
        ChatCompletion chatCompletion = ChatCompletion.create().model(model).setResponseFormat(ResponseFormat.text());
        chatCompletion = this.extraArgs(chatCompletion);
        for (LLMMessage lLMMessage : callback.getMessages()) {
            if (lLMMessage.role() == Role.USER) {
                chatCompletion.userChat(lLMMessage.message());
                continue;
            }
            if (lLMMessage.role() == Role.ASSISTANT) {
                if (lLMMessage.toolCalls() == null || lLMMessage.toolCalls().isEmpty()) {
                    chatCompletion.assistantChat(lLMMessage.message());
                    continue;
                }
                chatCompletion.assistantChat(lLMMessage.message(), lLMMessage.toolCalls());
                continue;
            }
            if (lLMMessage.role() == Role.SYSTEM) {
                if (isReasoningModel) {
                    chatCompletion.developerChat(lLMMessage.message());
                    continue;
                }
                chatCompletion.systemChat(lLMMessage.message());
                continue;
            }
            if (lLMMessage.role() != Role.TOOL) continue;
            chatCompletion.toolChat(lLMMessage.message(), lLMMessage.toolCallId());
        }
        if (callback.needAddTools) {
            for (Map.Entry entry : ToolRegister.getAllTools().entrySet()) {
                String toolId = (String)entry.getKey();
                ITool tool = (ITool)entry.getValue();
                if (tool == null || !tool.trigger(maid, chatCompletion)) continue;
                String summary = tool.summary(maid);
                ObjectParameter root = ObjectParameter.create();
                Parameter parameter = tool.parameters(root, maid);
                chatCompletion.addTool(FunctionTool.create().setName(toolId).setDescription(summary).setParameters(parameter).build());
            }
        }
        if (this.site.id().equals(DefaultLLMSite.MINIMAX.id())) {
            chatCompletion.mergeSystemMessages();
        }
        HttpRequest.Builder builder = HttpRequest.newBuilder().header("Content-Type", MediaType.JSON_UTF_8.toString()).header("Authorization", "Bearer " + apiKey).POST(HttpRequest.BodyPublishers.ofString(GSON.toJson((Object)chatCompletion))).timeout(MAX_TIMEOUT).uri(url);
        if (TouhouLittleMaid.DEBUG) {
            TouhouLittleMaid.LOGGER.info(GSON.toJson((Object)chatCompletion));
        }
        this.site.headers().forEach(builder::header);
        HttpRequest httpRequest = builder.build();
        this.httpClient.sendAsync(httpRequest, HttpResponse.BodyHandlers.ofString()).whenComplete((response, throwable) -> this.handle(callback, (HttpResponse<String>)response, (Throwable)throwable, httpRequest));
    }

    protected ChatCompletion extraArgs(ChatCompletion chatCompletion) {
        if (this.site.hasThinkingField()) {
            return chatCompletion.disableThinking();
        }
        return chatCompletion;
    }

    protected void handle(LLMCallback callback, HttpResponse<String> response, Throwable throwable, HttpRequest request) {
        EntityMaid maid = callback.getMaid();
        if (this.shouldStopChat(maid)) {
            return;
        }
        this.handleResponse(callback, response, throwable, request, chat -> {
            Message firstChoice;
            Usage usage;
            if (TouhouLittleMaid.DEBUG) {
                TouhouLittleMaid.LOGGER.info(GSON.toJson(chat));
            }
            if ((usage = chat.getUsage()) != null) {
                int tokenLimit;
                ServerPlayer serverPlayer;
                int tokenCount;
                LivingEntity patt7307$temp;
                int totalTokens = usage.getTotalTokens();
                if (totalTokens > 0 && callback.shouldCacheTokenUsage()) {
                    callback.getMaid().getAiChatManager().setLastChatTokenUsage(totalTokens);
                }
                if (totalTokens > 0 && (patt7307$temp = callback.getMaid().m_269323_()) instanceof ServerPlayer && (tokenCount = (serverPlayer = (ServerPlayer)patt7307$temp).getCapability(ChatTokensCapabilityProvider.CHAT_TOKENS_CAP).map(tokens -> {
                    tokens.addCount(totalTokens);
                    return tokens.getCount();
                }).orElse(0).intValue()) > (tokenLimit = ((Integer)AIConfig.MAX_TOKENS_PER_PLAYER.get()).intValue())) {
                    String message = "Token Limit Exceeded: %d tokens used, limit is %d".formatted(tokenCount, tokenLimit);
                    callback.onFailure(request, new Throwable(message), 6);
                    return;
                }
            }
            if ((firstChoice = chat.getFirstChoice()) == null) {
                String message = "No Choice Found: %s".formatted(response);
                callback.onFailure(request, new Throwable(message), 3);
                return;
            }
            if (firstChoice.hasToolCall()) {
                callback.onFunctionCall(firstChoice, this);
            } else {
                this.onTextCall(callback, firstChoice);
            }
        }, (Type)((Object)ChatCompletionResponse.class));
    }

    protected void onTextCall(ResponseCallback<ResponseChat> callback, Message firstChoice) {
        String content = firstChoice.getContent();
        if (StringUtils.isBlank((CharSequence)content)) {
            callback.onSuccess(new ResponseChat("", ""));
            return;
        }
        callback.onSuccess(new ResponseChat(content));
    }
}

