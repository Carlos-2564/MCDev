/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.siliconflow;

import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SupportModelSelect;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSApiType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.siliconflow.TTSSiliconflowClient;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSSiliconflowFormLayout;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSSiteFormLayout;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public class TTSSiliconflowSite
implements TTSSite,
SupportModelSelect {
    public static final String API_TYPE = TTSApiType.SILICONFLOW.getName();
    public static final String VOICE_MODEL = "FunAudioLLM/CosyVoice2-0.5B";
    private final String id;
    private final ResourceLocation icon;
    private final Map<String, String> headers;
    private final Map<String, String> models;
    private String url;
    private boolean enabled;
    private String secretKey;

    public TTSSiliconflowSite(String id, ResourceLocation icon, String url, boolean enabled, String secretKey, Map<String, String> headers, Map<String, String> models) {
        this.id = id;
        this.icon = icon;
        this.url = url;
        this.enabled = enabled;
        this.secretKey = secretKey;
        this.headers = headers;
        this.models = models;
    }

    @Override
    public String getApiType() {
        return API_TYPE;
    }

    @Override
    public TTSClient client() {
        return new TTSSiliconflowClient(TTS_HTTP_CLIENT, this);
    }

    @Override
    public TTSSiteFormLayout formLayout() {
        return new TTSSiliconflowFormLayout(this);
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

    @Override
    public Map<String, String> headers() {
        return this.headers;
    }

    @Override
    public Map<String, String> models() {
        return this.models;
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

    public static class Serializer
    implements SerializableSite<TTSSiliconflowSite> {
        public static final Codec<TTSSiliconflowSite> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("id").forGetter(TTSSiliconflowSite::id), (App)ResourceLocation.f_135803_.fieldOf("icon").forGetter(TTSSiliconflowSite::icon), (App)Codec.STRING.fieldOf("url").forGetter(TTSSiliconflowSite::url), (App)Codec.BOOL.fieldOf("enabled").forGetter(TTSSiliconflowSite::enabled), (App)Codec.STRING.fieldOf("secret_key").forGetter(TTSSiliconflowSite::secretKey), (App)Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING).fieldOf("headers").forGetter(TTSSiliconflowSite::headers), (App)Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING).fieldOf("models").forGetter(TTSSiliconflowSite::models)).apply((Applicative)instance, TTSSiliconflowSite::new));

        @Override
        public TTSSiliconflowSite defaultSite() {
            return new TTSSiliconflowSite(API_TYPE, SerializableSite.defaultIcon(API_TYPE), "https://api.siliconflow.cn/v1/audio/speech", false, "", Map.of(), Map.of("FunAudioLLM/CosyVoice2-0.5B:anna", "anna", "FunAudioLLM/CosyVoice2-0.5B:bella", "bella", "FunAudioLLM/CosyVoice2-0.5B:claire", "claire", "FunAudioLLM/CosyVoice2-0.5B:diana", "diana"));
        }

        @Override
        public Codec<TTSSiliconflowSite> codec() {
            return CODEC;
        }
    }
}

