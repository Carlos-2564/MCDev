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
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.fishaudio;

import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SupportModelSelect;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSApiType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.fishaudio.TTSFishAudioClient;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSFishAudioFormLayout;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSSiteFormLayout;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public final class TTSFishAudioSite
implements TTSSite,
SupportModelSelect {
    public static final String API_TYPE = TTSApiType.FISH_AUDIO.getName();
    private final String id;
    private final ResourceLocation icon;
    private final Map<String, String> headers;
    private final Map<String, String> models;
    private String url;
    private boolean enabled;
    private String secretKey;

    public TTSFishAudioSite(String id, ResourceLocation icon, String url, boolean enabled, String secretKey, Map<String, String> headers, Map<String, String> models) {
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
        return new TTSFishAudioClient(TTS_HTTP_CLIENT, this);
    }

    @Override
    public TTSSiteFormLayout formLayout() {
        return new TTSFishAudioFormLayout(this);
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
    implements SerializableSite<TTSFishAudioSite> {
        public static final Codec<TTSFishAudioSite> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("id").forGetter(TTSFishAudioSite::id), (App)ResourceLocation.f_135803_.fieldOf("icon").forGetter(TTSFishAudioSite::icon), (App)Codec.STRING.fieldOf("url").forGetter(TTSFishAudioSite::url), (App)Codec.BOOL.fieldOf("enabled").forGetter(TTSFishAudioSite::enabled), (App)Codec.STRING.fieldOf("secret_key").forGetter(TTSFishAudioSite::secretKey), (App)Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING).fieldOf("headers").forGetter(TTSFishAudioSite::headers), (App)Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING).fieldOf("models").forGetter(TTSFishAudioSite::models)).apply((Applicative)instance, TTSFishAudioSite::new));

        @Override
        public TTSFishAudioSite defaultSite() {
            return new TTSFishAudioSite(API_TYPE, SerializableSite.defaultIcon(API_TYPE), "https://api.fish.audio/v1/tts", false, "", Map.of(), Map.of("b2b2d0fa88ee44d789da28ebbd97421e", "Neuro-sama (EN)", "4858e0be678c4449bf3a7646186edd42", "Nahida (EN)", "1aacaeb1b840436391b835fd5513f4c4", "Furina (CN)", "ec4875ed4e154ed09d1b501a2214579a", "Baal (CN)", "bcbb6d60721c44a489bc33dd59ce7cfc", "Firefly (CN)", "bca87f0aa93f4e85aee1e132ca6bd254", "Hina (CN)", "b85f3ec7e48b4abfaa723d95c1cdaff5", "Kusanagi Nene (JP)", "ac7df666cedb48fda3820bf404691c88", "Asahina Mafuyu (JP)", "0b808d6e6c4a47999e50ffbbc47172c3", "Anegasaki Nene (JP)"));
        }

        @Override
        public Codec<TTSFishAudioSite> codec() {
            return CODEC;
        }
    }
}

