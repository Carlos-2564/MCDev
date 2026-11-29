/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.net.MediaType
 *  com.mojang.serialization.Codec
 *  net.minecraft.ChatFormatting
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  org.apache.commons.lang3.StringUtils
 *  org.jetbrains.annotations.NotNull
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.implement;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.ITool;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.tool.record.WikiRecord;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.LLMCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.MaidAIChatManager;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.grounded.GroundedAnswerCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.ObjectParameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.Parameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.function.schema.parameter.StringParameter;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMSite;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.util.http.UrlTool;
import com.google.common.net.MediaType;
import com.mojang.serialization.Codec;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;

public class QueryMinecraftWikiTool
implements ITool<String> {
    public static final String TOOL_ID = "query_minecraft_wiki";
    private static final String QUERY_PARAMETER_ID = "query";
    private static final Codec<String> CODEC = Codec.STRING.fieldOf("query").codec();
    private static final String USER_AGENT = "Minecraft TouhouLittleMaid Mod Search (baka943@qq.com)";
    private static final Map<String, String> WIKI_API = Map.of("en_us", "https://minecraft.wiki/api.php", "zh_cn", "https://zh.minecraft.wiki/api.php");
    private static final Duration REQUEST_TIMEOUT = Duration.ofSeconds(10L);
    private static final long TOTAL_TIMEOUT_SECONDS = 40L;

    @Override
    public String id() {
        return TOOL_ID;
    }

    @Override
    public String summary(EntityMaid maid) {
        return "LOW PRIORITY knowledge lookup for authoritative vanilla Minecraft Wiki information.\nUse only when the user explicitly asks to look up/wiki/search Minecraft knowledge, or when no more specific game, crafting, item, action, or mod-provided tool can answer or execute the request.\nDo NOT use this for crafting/recipe/item operations when a dedicated crafting or item tool is available.\nMAX 2 attempts; stop immediately if no results found.\n".trim();
    }

    @Override
    public Parameter parameters(ObjectParameter root, EntityMaid maid) {
        StringParameter query = StringParameter.create().setDescription("The search keyword or phrase. Use specific nouns (e.g., 'Creeper', 'Redstone', 'Enderman') instead of complex natural language sentences to ensure accurate wiki indexing").setRange(1, 80);
        root.addProperties(QUERY_PARAMETER_ID, query);
        return root;
    }

    @Override
    public Codec<String> codec() {
        return CODEC;
    }

    @Override
    public String invocationSummary(String result) {
        return "%s { %s }".formatted(TOOL_ID, StringUtils.abbreviate((String)result, (int)40));
    }

    @Override
    public Component invocationSummaryComponent(String result) {
        return Component.translatable((String)"ai.touhou_little_maid.chat.tool_call.query_minecraft_wiki", (Object[])new Object[]{result}).withStyle(ChatFormatting.GRAY);
    }

    @Override
    public LLMCallback onCall(String toolCallId, String result, LLMCallback callback) {
        return callback;
    }

    @Override
    public CompletableFuture<LLMCallback> onCallAsync(String toolCallId, String result, LLMCallback callback, LLMClient client) {
        String query = StringUtils.trimToEmpty((String)result);
        if (StringUtils.isBlank((CharSequence)query)) {
            LLMCallback toolResult = callback.addToolResult("Error: query is blank", toolCallId);
            return CompletableFuture.completedFuture(toolResult);
        }
        String language = callback.getChatManager().getChatLanguage();
        return ((CompletableFuture)((CompletableFuture)this.fetchWikiSearch(query, language).thenCompose(content -> {
            if (StringUtils.isBlank((CharSequence)content)) {
                return CompletableFuture.completedFuture("Cannot find relevant information");
            }
            callback.runOnServerThread(() -> {
                MutableComponent tip = Component.translatable((String)"ai.touhou_little_maid.chat.tool_call.query_minecraft_wiki.formulating.1").withStyle(ChatFormatting.GRAY);
                callback.refreshWaitingChatBubble((Component)tip);
            });
            return this.summarizeWithChildCallback((String)content, callback, client);
        })).orTimeout(40L, TimeUnit.SECONDS).handleAsync((summary, throwable) -> {
            CompletableFuture finalResult = new CompletableFuture();
            callback.runOnServerThread(() -> {
                MutableComponent tip = Component.translatable((String)"ai.touhou_little_maid.chat.tool_call.query_minecraft_wiki.formulating.2").withStyle(ChatFormatting.GRAY);
                callback.refreshWaitingChatBubble((Component)tip);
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

    private CompletableFuture<String> fetchWikiSearch(String query, String language) {
        String baseUrl = WIKI_API.getOrDefault(language, WIKI_API.get("en_us"));
        String url = UrlTool.buildQueryString(baseUrl, map -> {
            map.put("action", QUERY_PARAMETER_ID);
            map.put("list", "search");
            map.put("srsearch", query);
            map.put("srlimit", "1");
            map.put("format", "json");
        });
        HttpRequest searchRequest = QueryMinecraftWikiTool.createRequest(url);
        return ((CompletableFuture)LLMSite.LLM_HTTP_CLIENT.sendAsync(searchRequest, HttpResponse.BodyHandlers.ofString()).thenApply(this::requireSuccessfulResponse)).thenCompose(searchBody -> this.fetchWikiPage((String)searchBody, baseUrl));
    }

    @NotNull
    private CompletableFuture<String> fetchWikiPage(String searchBody, String baseUrl) {
        String title = ((WikiRecord.QueryTitleResult)LLMClient.GSON.fromJson(searchBody, WikiRecord.QueryTitleResult.class)).getFirstTitle();
        if (StringUtils.isBlank((CharSequence)title)) {
            return CompletableFuture.completedFuture(null);
        }
        String fetchUrl = UrlTool.buildQueryString(baseUrl, map -> {
            map.put("action", QUERY_PARAMETER_ID);
            map.put("prop", "extracts");
            map.put("titles", title);
            map.put("redirects", "1");
            map.put("explaintext", "1");
            map.put("format", "json");
        });
        HttpRequest pageRequest = QueryMinecraftWikiTool.createRequest(fetchUrl);
        return ((CompletableFuture)LLMSite.LLM_HTTP_CLIENT.sendAsync(pageRequest, HttpResponse.BodyHandlers.ofString()).thenApply(this::requireSuccessfulResponse)).thenApply(fetchBody -> ((WikiRecord.PageExtractResult)LLMClient.GSON.fromJson(fetchBody, WikiRecord.PageExtractResult.class)).getFirstExtract());
    }

    private CompletableFuture<String> summarizeWithChildCallback(String content, LLMCallback parentCallback, LLMClient client) {
        CompletableFuture<String> summaryFuture = new CompletableFuture<String>();
        MaidAIChatManager chatManager = parentCallback.getChatManager();
        long bubbleId = parentCallback.getWaitingChatBubbleId();
        GroundedAnswerCallback callback = new GroundedAnswerCallback(chatManager, content, bubbleId, summaryFuture);
        client.chat(callback);
        return summaryFuture;
    }

    private static HttpRequest createRequest(String fetchUrl) {
        return HttpRequest.newBuilder().uri(URI.create(fetchUrl)).header("Accept", MediaType.JSON_UTF_8.toString()).header("User-Agent", USER_AGENT).timeout(REQUEST_TIMEOUT).GET().build();
    }

    private String requireSuccessfulResponse(HttpResponse<String> response) {
        if (200 <= response.statusCode() && response.statusCode() < 300) {
            return response.body();
        }
        throw new IllegalStateException("HTTP %s: %s".formatted(response.statusCode(), response.body()));
    }
}

