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
package com.github.tartaricacid.touhoulittlemaid.ai.service.stt.tencent;

import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTApiType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.tencent.STTTencentClient;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.STTSiteFormLayout;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.STTTencentFormLayout;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public class STTTencentSite
implements STTSite {
    public static final String API_TYPE = STTApiType.TENCENT.getName();
    private final String id;
    private final ResourceLocation icon;
    private boolean enabled;
    private String url;
    private String secretId;
    private String secretKey;
    private String engSerViceType;
    private String hotWord;

    public STTTencentSite(String id, ResourceLocation icon, boolean enabled, String url, String secretId, String secretKey, String engSerViceType, String hotWord) {
        this.id = id;
        this.icon = icon;
        this.enabled = enabled;
        this.url = url;
        this.secretId = secretId;
        this.secretKey = secretKey;
        this.engSerViceType = engSerViceType;
        this.hotWord = hotWord;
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
    public boolean enabled() {
        return this.enabled;
    }

    @Override
    public String getApiType() {
        return API_TYPE;
    }

    @Override
    public STTClient client() {
        return new STTTencentClient(STT_HTTP_CLIENT, this);
    }

    @Override
    public STTSiteFormLayout formLayout() {
        return new STTTencentFormLayout(this);
    }

    @Override
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public Map<String, String> headers() {
        return Map.of();
    }

    @Override
    public String url() {
        return this.url;
    }

    public void setEngSerViceType(String engSerViceType) {
        this.engSerViceType = engSerViceType;
    }

    public String getHotWord() {
        return this.hotWord;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setSecretId(String secretId) {
        this.secretId = secretId;
    }

    public void setSecretKey(String secretKey) {
        this.secretKey = secretKey;
    }

    public String getSecretId() {
        return this.secretId;
    }

    public String getSecretKey() {
        return this.secretKey;
    }

    public String getEngSerViceType() {
        return this.engSerViceType;
    }

    public void setHotWord(String hotWord) {
        this.hotWord = hotWord;
    }

    public static class Serializer
    implements SerializableSite<STTTencentSite> {
        public static final Codec<STTTencentSite> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("id").forGetter(STTTencentSite::id), (App)ResourceLocation.f_135803_.fieldOf("icon").forGetter(STTTencentSite::icon), (App)Codec.BOOL.fieldOf("enabled").forGetter(STTTencentSite::enabled), (App)Codec.STRING.fieldOf("url").forGetter(STTTencentSite::url), (App)Codec.STRING.fieldOf("secret_id").forGetter(STTTencentSite::getSecretId), (App)Codec.STRING.fieldOf("secret_key").forGetter(STTTencentSite::getSecretKey), (App)Codec.STRING.fieldOf("eng_ser_vice_type").forGetter(STTTencentSite::getEngSerViceType), (App)Codec.STRING.fieldOf("hot_word").forGetter(STTTencentSite::getHotWord)).apply((Applicative)instance, STTTencentSite::new));

        @Override
        public STTTencentSite defaultSite() {
            return new STTTencentSite(API_TYPE, SerializableSite.defaultIcon(API_TYPE), false, "https://asr.tencentcloudapi.com", "", "", "16k_zh", "");
        }

        @Override
        public Codec<STTTencentSite> codec() {
            return CODEC;
        }
    }
}

