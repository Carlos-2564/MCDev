/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai;

import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SupportModelSelect;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMApiType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.LLMOpenAIClient;
import com.google.common.collect.Lists;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.minecraft.resources.ResourceLocation;

public class LLMOpenAISite
implements LLMSite,
SupportModelSelect {
    public static final String API_TYPE = LLMApiType.OPENAI.getName();
    protected final String id;
    protected final ResourceLocation icon;
    protected final Map<String, String> headers;
    protected final Map<String, String> models;
    protected final Map<String, ModelEntry> modelEntries;
    protected String url;
    protected boolean enabled;
    protected String secretKey;
    protected boolean hasThinkingField;

    public LLMOpenAISite(String id, ResourceLocation icon, String url, boolean enabled, String secretKey, boolean hasThinkingField, Map<String, String> headers, Map<String, ModelEntry> modelEntries) {
        this.id = id;
        this.icon = icon;
        this.url = url;
        this.enabled = enabled;
        this.secretKey = secretKey;
        this.hasThinkingField = hasThinkingField;
        this.headers = headers;
        this.models = modelEntries.keySet().stream().collect(Collectors.toMap(Function.identity(), k -> ((ModelEntry)modelEntries.get(k)).name()));
        this.modelEntries = modelEntries;
    }

    public LLMOpenAISite(String id, ResourceLocation icon, String url, boolean enabled, String secretKey, boolean hasThinkingField, Map<String, String> headers, List<ModelEntry> modelEntries) {
        this(id, icon, url, enabled, secretKey, hasThinkingField, headers, modelEntries.stream().collect(Collectors.toMap(ModelEntry::name, Function.identity())));
    }

    public LLMOpenAISite(String id, ResourceLocation icon, String url, boolean enabled, String secretKey, Map<String, String> headers, List<ModelEntry> modelEntries) {
        this(id, icon, url, enabled, secretKey, false, headers, modelEntries);
    }

    @Override
    public String getApiType() {
        return API_TYPE;
    }

    @Override
    public LLMClient client() {
        return new LLMOpenAIClient(LLM_HTTP_CLIENT, this);
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public ResourceLocation icon() {
        return this.icon;
    }

    @Override
    public String url() {
        return this.url;
    }

    public String secretKey() {
        return this.secretKey;
    }

    public boolean hasThinkingField() {
        return this.hasThinkingField;
    }

    public void setHasThinkingField(boolean hasThinkingField) {
        this.hasThinkingField = hasThinkingField;
    }

    @Override
    public Map<String, String> headers() {
        return this.headers;
    }

    @Override
    public Map<String, String> models() {
        return this.models;
    }

    public void addModel(String model) {
        this.addModel(model, model);
    }

    @Override
    public void addModel(String id, String name) {
        this.models.put(id, name);
        this.modelEntries.put(id, new ModelEntry(name));
    }

    @Override
    public void removeModel(String id) {
        this.models.remove(id);
        this.modelEntries.remove(id);
    }

    @Override
    public boolean enabled() {
        return this.enabled;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    public Map<String, ModelEntry> modelEntries() {
        return this.modelEntries;
    }

    public boolean isReasoningModel(String id) {
        if (!this.modelEntries.containsKey(id)) {
            return false;
        }
        return this.modelEntries.get(id).isReasoning();
    }

    public record ModelEntry(String name, boolean isReasoning) {
        public ModelEntry(String name) {
            this(name, false);
        }
    }

    public static class Serializer
    implements SerializableSite<LLMOpenAISite> {
        protected static final Codec<ModelEntry> MODEL_ENTRY_CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("name").forGetter(ModelEntry::name), (App)Codec.BOOL.fieldOf("reasoning").forGetter(ModelEntry::isReasoning)).apply((Applicative)instance, ModelEntry::new));
        protected static final Codec<ModelEntry> SINGLE_MODEL_CODEC = Codec.either((Codec)Codec.STRING, MODEL_ENTRY_CODEC).xmap(either -> (ModelEntry)either.map(ModelEntry::new, Function.identity()), entry -> entry.isReasoning() ? Either.right((Object)entry) : Either.left((Object)entry.name()));
        protected static final Codec<Map<String, ModelEntry>> MODELS_CODEC = Codec.list(SINGLE_MODEL_CODEC).xmap(list -> list.stream().collect(Collectors.toMap(ModelEntry::name, Function.identity())), map -> Lists.newArrayList(map.values()));
        public static final Codec<LLMOpenAISite> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("id").forGetter(LLMOpenAISite::id), (App)ResourceLocation.f_135803_.fieldOf("icon").forGetter(LLMOpenAISite::icon), (App)Codec.STRING.fieldOf("url").forGetter(LLMOpenAISite::url), (App)Codec.BOOL.fieldOf("enabled").forGetter(LLMOpenAISite::enabled), (App)Codec.STRING.fieldOf("secret_key").forGetter(LLMOpenAISite::secretKey), (App)Codec.BOOL.optionalFieldOf("has_thinking_field", (Object)false).forGetter(LLMOpenAISite::hasThinkingField), (App)Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING).fieldOf("headers").forGetter(LLMOpenAISite::headers), (App)MODELS_CODEC.fieldOf("models").forGetter(LLMOpenAISite::modelEntries)).apply((Applicative)instance, LLMOpenAISite::new));

        @Override
        public LLMOpenAISite defaultSite() {
            return new LLMOpenAISite(API_TYPE, SerializableSite.defaultIcon(API_TYPE), "https://api.openai.com/v1/chat/completions", false, "", Map.of(), List.of(new ModelEntry("gpt-4o"), new ModelEntry("gpt-4.1"), new ModelEntry("gpt-5-mini", true), new ModelEntry("gpt-5.1", true), new ModelEntry("gpt-5.2", true), new ModelEntry("gpt-5.4", true)));
        }

        @Override
        public Codec<LLMOpenAISite> codec() {
            return CODEC;
        }
    }
}

