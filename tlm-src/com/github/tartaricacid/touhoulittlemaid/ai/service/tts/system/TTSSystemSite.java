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
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.system;

import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSApiType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.system.TTSSystemClient;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSSiteFormLayout;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSSystemFormLayout;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Collections;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public final class TTSSystemSite
implements TTSSite {
    public static final String API_TYPE = TTSApiType.SYSTEM.getName();
    private final String id;
    private final ResourceLocation icon;
    private boolean enabled;

    public TTSSystemSite(String id, ResourceLocation icon, boolean enabled) {
        this.id = id;
        this.icon = icon;
        this.enabled = enabled;
    }

    @Override
    public TTSClient client() {
        return new TTSSystemClient();
    }

    @Override
    public TTSSiteFormLayout formLayout() {
        return new TTSSystemFormLayout(this);
    }

    @Override
    public String url() {
        return "";
    }

    @Override
    public Map<String, String> headers() {
        return Collections.emptyMap();
    }

    @Override
    public String getApiType() {
        return API_TYPE;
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
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public static class Serializer
    implements SerializableSite<TTSSystemSite> {
        public static final Codec<TTSSystemSite> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("id").forGetter(TTSSystemSite::id), (App)ResourceLocation.f_135803_.fieldOf("icon").forGetter(TTSSystemSite::icon), (App)Codec.BOOL.fieldOf("enabled").forGetter(TTSSystemSite::enabled)).apply((Applicative)instance, TTSSystemSite::new));

        @Override
        public TTSSystemSite defaultSite() {
            return new TTSSystemSite(API_TYPE, SerializableSite.defaultIcon(API_TYPE), true);
        }

        @Override
        public Codec<TTSSystemSite> codec() {
            return CODEC;
        }
    }
}

