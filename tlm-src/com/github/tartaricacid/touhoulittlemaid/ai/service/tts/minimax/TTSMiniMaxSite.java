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
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.minimax;

import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SupportModelSelect;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSApiType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.minimax.TTSMiniMaxClient;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSMiniMaxFormLayout;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSSiteFormLayout;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public final class TTSMiniMaxSite
implements TTSSite,
SupportModelSelect {
    public static final String API_TYPE = TTSApiType.MINIMAX.getName();
    private final String id;
    private final ResourceLocation icon;
    private final Map<String, String> headers;
    private final Map<String, String> models;
    private String url;
    private boolean enabled;
    private String secretKey;
    private String siteModel;

    public TTSMiniMaxSite(String id, ResourceLocation icon, String url, boolean enabled, String secretKey, String siteModel, Map<String, String> headers, Map<String, String> models) {
        this.id = id;
        this.icon = icon;
        this.url = url;
        this.enabled = enabled;
        this.secretKey = secretKey;
        this.siteModel = siteModel;
        this.headers = headers;
        this.models = models;
    }

    @Override
    public String getApiType() {
        return API_TYPE;
    }

    @Override
    public TTSClient client() {
        return new TTSMiniMaxClient(TTS_HTTP_CLIENT, this);
    }

    @Override
    public TTSSiteFormLayout formLayout() {
        return new TTSMiniMaxFormLayout(this);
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

    public String siteModel() {
        return this.siteModel;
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

    public void setSiteModel(String siteModel) {
        this.siteModel = siteModel;
    }

    public static class Serializer
    implements SerializableSite<TTSMiniMaxSite> {
        public static final Codec<TTSMiniMaxSite> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("id").forGetter(TTSMiniMaxSite::id), (App)ResourceLocation.f_135803_.fieldOf("icon").forGetter(TTSMiniMaxSite::icon), (App)Codec.STRING.fieldOf("url").forGetter(TTSMiniMaxSite::url), (App)Codec.BOOL.fieldOf("enabled").forGetter(TTSMiniMaxSite::enabled), (App)Codec.STRING.fieldOf("secret_key").forGetter(TTSMiniMaxSite::secretKey), (App)Codec.STRING.fieldOf("site_model").forGetter(TTSMiniMaxSite::siteModel), (App)Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING).fieldOf("headers").forGetter(TTSMiniMaxSite::headers), (App)Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING).fieldOf("models").forGetter(TTSMiniMaxSite::models)).apply((Applicative)instance, TTSMiniMaxSite::new));

        @Override
        public TTSMiniMaxSite defaultSite() {
            return new TTSMiniMaxSite(API_TYPE, SerializableSite.defaultIcon(API_TYPE), "https://api.minimaxi.com/v1/t2a_v2", false, "", "speech-2.8-turbo", Map.of(), Map.of("Chinese (Mandarin)_Mature_Woman", "Mature (CN)", "Chinese (Mandarin)_Warm_Girl", "Warm (CN)", "Chinese (Mandarin)_BashfulGirl", "Bashful (CN)", "English_PlayfulGirl", "Playful (EN)", "English_Soft-spokenGirl", "Soft (EN)", "Japanese_DecisivePrincess", "Decisive (JP)", "Japanese_DependableWoman", "Dependable (JP)", "Japanese_obedient_girl_vv1", "Obedient (JP)"));
        }

        @Override
        public Codec<TTSMiniMaxSite> codec() {
            return CODEC;
        }
    }
}

