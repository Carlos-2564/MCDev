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
package com.github.tartaricacid.touhoulittlemaid.ai.service.stt.siliconflow;

import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTApiType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.siliconflow.STTSiliconflowClient;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.STTSiliconflowFormLayout;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.STTSiteFormLayout;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public class STTSiliconflowSite
implements STTSite {
    public static final String API_TYPE = STTApiType.SILICONFLOW.getName();
    private final String id;
    private final ResourceLocation icon;
    private boolean enabled;
    private String url;
    private String secretKey;
    private String model;

    public STTSiliconflowSite(String id, ResourceLocation icon, boolean enabled, String url, String secretKey, String model) {
        this.id = id;
        this.icon = icon;
        this.enabled = enabled;
        this.url = url;
        this.secretKey = secretKey;
        this.model = model;
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public boolean enabled() {
        return this.enabled;
    }

    @Override
    public ResourceLocation icon() {
        return this.icon;
    }

    @Override
    public String url() {
        return this.url;
    }

    @Override
    public Map<String, String> headers() {
        return Map.of();
    }

    @Override
    public String getApiType() {
        return API_TYPE;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public String getModel() {
        return this.model;
    }

    @Override
    public STTSiliconflowClient client() {
        return new STTSiliconflowClient(STT_HTTP_CLIENT, this);
    }

    @Override
    public STTSiteFormLayout formLayout() {
        return new STTSiliconflowFormLayout(this);
    }

    @Override
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public static class Serializer
    implements SerializableSite<STTSiliconflowSite> {
        public static final Codec<STTSiliconflowSite> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("id").forGetter(STTSiliconflowSite::id), (App)ResourceLocation.f_135803_.fieldOf("icon").forGetter(STTSiliconflowSite::icon), (App)Codec.BOOL.fieldOf("enabled").forGetter(STTSiliconflowSite::enabled), (App)Codec.STRING.fieldOf("url").forGetter(STTSiliconflowSite::url), (App)Codec.STRING.fieldOf("secret_key").forGetter(STTSiliconflowSite::getSecretKey), (App)Codec.STRING.fieldOf("model").forGetter(STTSiliconflowSite::getModel)).apply((Applicative)instance, STTSiliconflowSite::new));

        @Override
        public Codec<STTSiliconflowSite> codec() {
            return CODEC;
        }

        @Override
        public STTSiliconflowSite defaultSite() {
            return new STTSiliconflowSite(API_TYPE, SerializableSite.defaultIcon(API_TYPE), false, "https://api.siliconflow.cn/v1/audio/transcriptions", "", "FunAudioLLM/SenseVoiceSmall");
        }
    }
}

