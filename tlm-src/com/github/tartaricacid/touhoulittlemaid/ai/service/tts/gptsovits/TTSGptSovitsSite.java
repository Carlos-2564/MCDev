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
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.gptsovits;

import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSApiType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.gptsovits.TTSGptSovitsClient;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSGptSovitsFormLayout;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSSiteFormLayout;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public final class TTSGptSovitsSite
implements TTSSite {
    public static final String API_TYPE = TTSApiType.GPT_SOVITS.getName();
    private final String id;
    private final ResourceLocation icon;
    private final List<String> auxRefAudioPaths;
    private final Map<String, String> headers;
    private String url;
    private boolean enabled;
    private String secretKey;
    private String refAudioPath;
    private String promptText;
    private String promptLang;
    private String textSplitMethod;

    public TTSGptSovitsSite(String id, ResourceLocation icon, String url, boolean enabled, String secretKey, String refAudioPath, String promptText, String promptLang, String textSplitMethod, List<String> auxRefAudioPaths, Map<String, String> headers) {
        this.id = id;
        this.icon = icon;
        this.url = url;
        this.enabled = enabled;
        this.secretKey = secretKey;
        this.refAudioPath = refAudioPath;
        this.promptText = promptText;
        this.promptLang = promptLang;
        this.textSplitMethod = textSplitMethod;
        this.auxRefAudioPaths = auxRefAudioPaths;
        this.headers = headers;
    }

    @Override
    public String getApiType() {
        return API_TYPE;
    }

    @Override
    public TTSClient client() {
        return new TTSGptSovitsClient(TTS_HTTP_CLIENT, this);
    }

    @Override
    public TTSSiteFormLayout formLayout() {
        return new TTSGptSovitsFormLayout(this);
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

    public String refAudioPath() {
        return this.refAudioPath;
    }

    public String promptText() {
        return this.promptText;
    }

    public String promptLang() {
        return this.promptLang;
    }

    public String textSplitMethod() {
        return this.textSplitMethod;
    }

    public List<String> auxRefAudioPaths() {
        return this.auxRefAudioPaths;
    }

    @Override
    public Map<String, String> headers() {
        return this.headers;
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

    public void setRefAudioPath(String refAudioPath) {
        this.refAudioPath = refAudioPath;
    }

    public void setPromptText(String promptText) {
        this.promptText = promptText;
    }

    public void setPromptLang(String promptLang) {
        this.promptLang = promptLang;
    }

    public void setTextSplitMethod(String textSplitMethod) {
        this.textSplitMethod = textSplitMethod;
    }

    public static class Serializer
    implements SerializableSite<TTSGptSovitsSite> {
        public static final Codec<TTSGptSovitsSite> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("id").forGetter(TTSGptSovitsSite::id), (App)ResourceLocation.f_135803_.fieldOf("icon").forGetter(TTSGptSovitsSite::icon), (App)Codec.STRING.fieldOf("url").forGetter(TTSGptSovitsSite::url), (App)Codec.BOOL.fieldOf("enabled").forGetter(TTSGptSovitsSite::enabled), (App)Codec.STRING.fieldOf("secret_key").forGetter(TTSGptSovitsSite::secretKey), (App)Codec.STRING.fieldOf("ref_audio_path").forGetter(TTSGptSovitsSite::refAudioPath), (App)Codec.STRING.fieldOf("prompt_text").forGetter(TTSGptSovitsSite::promptText), (App)Codec.STRING.fieldOf("prompt_lang").forGetter(TTSGptSovitsSite::promptLang), (App)Codec.STRING.fieldOf("text_split_method").forGetter(TTSGptSovitsSite::textSplitMethod), (App)Codec.list((Codec)Codec.STRING).fieldOf("aux_ref_audio_paths").forGetter(TTSGptSovitsSite::auxRefAudioPaths), (App)Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING).fieldOf("headers").forGetter(TTSGptSovitsSite::headers)).apply((Applicative)instance, TTSGptSovitsSite::new));

        @Override
        public TTSGptSovitsSite defaultSite() {
            return new TTSGptSovitsSite(API_TYPE, SerializableSite.defaultIcon(API_TYPE), "http://127.0.0.1:9880/tts", false, "", "", "", "zh", "cut1", List.of(), Map.of());
        }

        @Override
        public Codec<TTSGptSovitsSite> codec() {
            return CODEC;
        }
    }
}

