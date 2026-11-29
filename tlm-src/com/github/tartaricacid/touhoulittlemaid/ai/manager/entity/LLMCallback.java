/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonSyntaxException
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.JsonOps
 *  net.minecraft.ChatFormatting
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.ComponentContents
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.util.GsonHelper
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.Level
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.Logger
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.entity;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ITool;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ToolRegister;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.MaidAIChatManager;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.response.ResponseChat;
import com.github.tartaricacid.touhoulittlemaid.ai.service.ErrorCode;
import com.github.tartaricacid.touhoulittlemaid.ai.service.ResponseCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.service.ServiceType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMMessage;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.FunctionToolCall;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.Message;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.ToolCall;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.AIConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import java.net.http.HttpRequest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.StringJoiner;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.Logger;

public class LLMCallback
implements ResponseCallback<ResponseChat> {
    private static final int MAX_TOOL_TURN_COUNT = 16;
    private static final int MAX_REPEAT_TOOL_BATCH_COUNT = 2;
    protected final EntityMaid maid;
    protected final MaidAIChatManager chatManager;
    protected List<LLMMessage> messages;
    protected long waitingChatBubbleId;
    protected int toolTurnCount = 0;
    protected int repeatedToolBatchCount = 0;
    protected String lastToolBatchSignature = "";
    public boolean needAddTools = true;

    public LLMCallback(MaidAIChatManager chatManager, List<LLMMessage> messages, boolean subagents) {
        this.maid = chatManager.getMaid();
        this.chatManager = chatManager;
        this.messages = messages;
        if (!subagents) {
            String key = "ai.touhou_little_maid.chat.chat_bubble_waiting";
            this.waitingChatBubbleId = this.maid.getChatBubbleManager().addThinkingText(key);
        }
    }

    public LLMCallback(MaidAIChatManager chatManager, List<LLMMessage> messages) {
        this(chatManager, messages, false);
    }

    public LLMCallback addToolResult(String result, String toolId) {
        if (!this.isOnServerThread()) {
            throw new IllegalStateException("addToolResult must be called on the server thread");
        }
        this.messages.add(LLMMessage.toolChat(this.maid, result, toolId));
        this.chatManager.addToolHistory(result, toolId);
        return this;
    }

    public boolean shouldCacheTokenUsage() {
        return true;
    }

    public boolean isOnServerThread() {
        Level level = this.maid.f_19853_;
        if (!(level instanceof ServerLevel)) {
            return false;
        }
        ServerLevel serverLevel = (ServerLevel)level;
        return serverLevel.m_7654_().m_18695_();
    }

    public void runOnServerThread(Runnable runnable) {
        Level level = this.maid.f_19853_;
        if (!(level instanceof ServerLevel)) {
            return;
        }
        ServerLevel serverLevel = (ServerLevel)level;
        MinecraftServer server = serverLevel.m_7654_();
        server.m_18707_(runnable);
    }

    @Override
    public void onFailure(HttpRequest request, Throwable throwable, int errorCode) {
        Level level = this.maid.f_19853_;
        if (level instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)level;
            MinecraftServer server = serverLevel.m_7654_();
            server.m_18707_(() -> {
                LivingEntity patt5173$temp = this.maid.m_269323_();
                if (patt5173$temp instanceof ServerPlayer) {
                    ServerPlayer player = (ServerPlayer)patt5173$temp;
                    String cause = throwable.getLocalizedMessage();
                    MutableComponent errorMessage = ErrorCode.getErrorMessage(ServiceType.LLM, errorCode, cause);
                    player.m_213846_((Component)errorMessage.m_130940_(ChatFormatting.RED));
                }
                this.maid.getChatBubbleManager().removeChatBubble(this.waitingChatBubbleId);
            });
        }
        if (errorCode == 4) {
            TouhouLittleMaid.LOGGER.error("LLM return field is empty, error is {}", (Object)throwable.getMessage());
        } else if (errorCode == 2) {
            TouhouLittleMaid.LOGGER.error("Error in parsing LLM return JSON string, error is {}", (Object)throwable.getMessage());
        } else {
            TouhouLittleMaid.LOGGER.error("LLM request failed: {}, error is {}", (Object)request, (Object)throwable.getMessage());
        }
    }

    @Override
    public void onSuccess(ResponseChat responseChat) {
        Level level;
        String chatText = responseChat.getChatText();
        String ttsText = responseChat.getTtsText();
        if (chatText.isBlank() || ttsText.isBlank()) {
            String message = "Error in Response Chat: %s".formatted(responseChat);
            this.onFailure(null, new Throwable(message), 4);
            return;
        }
        this.chatManager.addAssistantHistory(responseChat.toString());
        TTSSite site = this.chatManager.getTTSSite();
        if (((Boolean)AIConfig.TTS_ENABLED.get()).booleanValue() && site != null && site.enabled()) {
            this.chatManager.tts(site, chatText, ttsText, this.waitingChatBubbleId);
        } else if (StringUtils.isNotBlank((CharSequence)chatText) && (level = this.maid.f_19853_) instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)level;
            MinecraftServer server = serverLevel.m_7654_();
            server.m_18707_(() -> this.maid.getChatBubbleManager().addLLMChatText(chatText, this.waitingChatBubbleId));
        }
    }

    public void onFunctionCall(Message choice, LLMClient client) {
        this.chatManager.addAssistantHistory("", choice.getToolCalls());
        this.messages.add(LLMMessage.assistantChat(this.maid, choice.getContent(), choice.getToolCalls()));
        List<ToolCall> deduped = this.dedupToolCalls(choice.getToolCalls());
        if (deduped.isEmpty()) {
            String message = "No valid tool calls returned by LLM";
            this.onFailure(null, new Throwable(message), 3);
            return;
        }
        if (!this.beginToolBatch(deduped)) {
            return;
        }
        Level level = this.maid.f_19853_;
        if (!(level instanceof ServerLevel)) {
            return;
        }
        ServerLevel serverLevel = (ServerLevel)level;
        boolean hasMultipleToolCalls = deduped.size() > 1;
        serverLevel.m_7654_().m_18691_(() -> this.executeToolBatch(deduped, hasMultipleToolCalls, client).whenComplete((result, throwable) -> {
            if (throwable != null) {
                String message = "Async tool execution failed: %s".formatted(throwable.getLocalizedMessage());
                TouhouLittleMaid.LOGGER.error(message, throwable);
                this.onFailure(null, (Throwable)throwable, 1);
                return;
            }
            for (LLMCallback side : result.sideCallbacks()) {
                client.chat(side);
            }
            if (result.nextCallback() != null) {
                client.chat(result.nextCallback());
            }
        }));
    }

    private CompletableFuture<LLMCallback> onSingleCall(ToolCall toolCall, LLMCallback callback, LLMClient client) throws JsonSyntaxException {
        Object result;
        FunctionToolCall function = toolCall.getFunction();
        String name = function.getName();
        String arguments = function.getArguments();
        ITool<?> tool = ToolRegister.getTool(name);
        if (tool == null) {
            String invalidMsg = "Unknown tool '%s'. It is not registered.\nUse only tool ids from the provided schema and retry.\n".formatted(name);
            LLMCallback errorCall = this.onToolErrorCall(toolCall, invalidMsg, callback);
            return CompletableFuture.completedFuture(errorCall);
        }
        try {
            JsonObject parse = GsonHelper.m_13864_((String)arguments);
            Optional optional = tool.codec().parse((DynamicOps)JsonOps.INSTANCE, (Object)parse).resultOrPartial(arg_0 -> ((Logger)TouhouLittleMaid.LOGGER).error(arg_0));
            if (optional.isEmpty()) {
                String invalidMsg = "Failed to parse arguments for tool '%s': '%s'.\nCheck the parameter schema and retry with valid JSON.\n".formatted(name, arguments);
                LLMCallback errorCall = this.onToolErrorCall(toolCall, invalidMsg, callback);
                return CompletableFuture.completedFuture(errorCall);
            }
            result = optional.get();
        }
        catch (Exception exception) {
            String invalidMsg = "Invalid arguments for tool '%s': %s (raw JSON: %s).\nFix the arguments according to the schema and retry.\n".formatted(name, exception.getLocalizedMessage(), arguments);
            LLMCallback errorCall = this.onToolErrorCall(toolCall, invalidMsg, callback);
            return CompletableFuture.completedFuture(errorCall);
        }
        TouhouLittleMaid.LOGGER.debug("Use function call: {}, arguments is {}", (Object)name, (Object)arguments);
        Object finalResult = result;
        Component summaryComponent = tool.invocationSummaryComponent(finalResult);
        if (summaryComponent.m_214077_().equals(ComponentContents.f_237124_)) {
            String summary = tool.invocationSummary(finalResult);
            callback.refreshWaitingChatBubble(summary);
        } else {
            callback.refreshWaitingChatBubble(summaryComponent);
        }
        return tool.onCallAsync(toolCall.getId(), finalResult, callback, client);
    }

    public void refreshWaitingChatBubble(String summary) {
        String key = "ai.touhou_little_maid.chat.chat_bubble_waiting_calling";
        MutableComponent secondaryText = Component.m_237110_((String)key, (Object[])new Object[]{summary}).m_130940_(ChatFormatting.GRAY);
        this.refreshWaitingChatBubble((Component)secondaryText);
    }

    public void refreshWaitingChatBubble(Component summaryComponent) {
        if (!this.isOnServerThread()) {
            throw new IllegalStateException("refreshWaitingChatBubble must be called on the server thread");
        }
        this.waitingChatBubbleId = this.maid.getChatBubbleManager().refreshThinkingText("ai.touhou_little_maid.chat.chat_bubble_waiting", this.waitingChatBubbleId, summaryComponent);
    }

    private LLMCallback onToolErrorCall(ToolCall toolCall, String invalidMsg, LLMCallback callback) {
        FunctionToolCall function = toolCall.getFunction();
        TouhouLittleMaid.LOGGER.warn("Tool call error: tool call is {}, arguments is {}", (Object)function.getName(), (Object)function.getArguments());
        return callback.addToolResult(invalidMsg, toolCall.getId());
    }

    private List<ToolCall> dedupToolCalls(List<ToolCall> toolCalls) {
        List<Object> safeToolCalls = toolCalls == null ? List.of() : toolCalls;
        HashSet seen = Sets.newHashSet();
        ArrayList deduped = Lists.newArrayList();
        for (ToolCall toolCall : safeToolCalls) {
            if (!seen.add(this.getToolCallSignature(toolCall))) continue;
            deduped.add(toolCall);
        }
        return deduped;
    }

    private boolean beginToolBatch(List<ToolCall> toolCalls) {
        ++this.toolTurnCount;
        if (this.toolTurnCount > 16) {
            String message = "Tool turn count exceed max count: %d".formatted(16);
            this.onFailure(null, new Throwable(message), 1);
            TouhouLittleMaid.LOGGER.error(message);
            return false;
        }
        String signature = this.createToolBatchSignature(toolCalls);
        if (signature.equals(this.lastToolBatchSignature)) {
            ++this.repeatedToolBatchCount;
        } else {
            this.lastToolBatchSignature = signature;
            this.repeatedToolBatchCount = 1;
        }
        if (this.repeatedToolBatchCount > 2) {
            String message = "Repeated identical tool batch exceed max count: %s".formatted(signature);
            TouhouLittleMaid.LOGGER.error(message);
            this.onFailure(null, new Throwable(message), 1);
            return false;
        }
        return true;
    }

    private CompletableFuture<ToolBatchResult> executeToolBatch(List<ToolCall> toolCalls, boolean hasMultipleToolCalls, LLMClient client) {
        ToolBatchResult initial = new ToolBatchResult(this, Lists.newArrayList());
        CompletionStage<ToolBatchResult> future = CompletableFuture.completedFuture(initial);
        for (ToolCall toolCall : toolCalls) {
            future = future.thenCompose(result -> this.executeSingleToolCall(toolCall, (ToolBatchResult)result, hasMultipleToolCalls, client));
        }
        return future;
    }

    private CompletableFuture<ToolBatchResult> executeSingleToolCall(ToolCall toolCall, ToolBatchResult batchResult, boolean hasMultipleToolCalls, LLMClient client) {
        LLMCallback nextCallback = batchResult.nextCallback();
        try {
            return this.onSingleCall(toolCall, nextCallback, client).handleAsync((returned, throwable) -> {
                if (throwable != null) {
                    String message = "Exception %s, JSON is: %s".formatted(throwable.getLocalizedMessage(), toolCall.getFunction().getArguments());
                    this.onToolErrorCall(toolCall, message, nextCallback);
                    return batchResult;
                }
                if (returned != nextCallback) {
                    String placeholder = "Tool has been dispatched to a dedicated sub-agent; answer will follow separately.";
                    if (hasMultipleToolCalls) {
                        batchResult.sideCallbacks().add((LLMCallback)returned);
                        nextCallback.addToolResult(placeholder, toolCall.getId());
                    } else {
                        this.chatManager.addToolHistory(placeholder, toolCall.getId());
                        return new ToolBatchResult((LLMCallback)returned, batchResult.sideCallbacks());
                    }
                }
                return batchResult;
            }, this.serverExecutor());
        }
        catch (JsonSyntaxException exception) {
            String message = "Exception %s, JSON is: %s".formatted(exception.getLocalizedMessage(), toolCall.getFunction().getArguments());
            this.onToolErrorCall(toolCall, message, nextCallback);
            return CompletableFuture.completedFuture(batchResult);
        }
    }

    private String createToolBatchSignature(List<ToolCall> toolCalls) {
        StringJoiner joiner = new StringJoiner("||");
        for (ToolCall toolCall : toolCalls) {
            joiner.add(this.getToolCallSignature(toolCall));
        }
        return joiner.toString();
    }

    private String getToolCallSignature(ToolCall toolCall) {
        FunctionToolCall function = toolCall.getFunction();
        String name = function != null ? function.getName() : "unknown";
        String arguments = function != null ? function.getArguments() : "";
        return name + "|" + StringUtils.deleteWhitespace((String)arguments);
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public List<LLMMessage> getMessages() {
        return this.messages;
    }

    public MaidAIChatManager getChatManager() {
        return this.chatManager;
    }

    public long getWaitingChatBubbleId() {
        return this.waitingChatBubbleId;
    }

    private Executor serverExecutor() {
        Level level = this.maid.f_19853_;
        if (level instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)level;
            return serverLevel.m_7654_();
        }
        return Runnable::run;
    }

    private record ToolBatchResult(LLMCallback nextCallback, List<LLMCallback> sideCallbacks) {
    }
}

