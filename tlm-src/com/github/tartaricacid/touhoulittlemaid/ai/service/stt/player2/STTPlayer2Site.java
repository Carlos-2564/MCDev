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
package com.github.tartaricacid.touhoulittlemaid.ai.service.stt.player2;

import com.github.tartaricacid.touhoulittlemaid.ai.service.SerializableSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTApiType;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.player2.STTPlayer2Client;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.STTPlayer2FormLayout;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.STTSiteFormLayout;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;

public class STTPlayer2Site
implements STTSite {
    public static final String API_TYPE = STTApiType.PLAYER2.getName();
    private final String id;
    private final ResourceLocation icon;
    private final String url;
    private final Map<String, String> headers;
    private boolean enabled;

    public STTPlayer2Site(String id, ResourceLocation icon, String url, boolean enabled, Map<String, String> headers) {
        this.id = id;
        this.icon = icon;
        this.url = url;
        this.enabled = enabled;
        this.headers = headers;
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
    public String getApiType() {
        return API_TYPE;
    }

    @Override
    public Map<String, String> headers() {
        return this.headers;
    }

    @Override
    public STTClient client() {
        return new STTPlayer2Client(STT_HTTP_CLIENT, this);
    }

    @Override
    public STTSiteFormLayout formLayout() {
        return new STTPlayer2FormLayout(this);
    }

    @Override
    public String url() {
        return this.url;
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
    implements SerializableSite<STTPlayer2Site> {
        public static final Codec<STTPlayer2Site> CODEC = RecordCodecBuilder.create(instance -> instance.group((App)Codec.STRING.fieldOf("id").forGetter(STTPlayer2Site::id), (App)ResourceLocation.f_135803_.fieldOf("icon").forGetter(STTPlayer2Site::icon), (App)Codec.STRING.fieldOf("url").forGetter(STTPlayer2Site::url), (App)Codec.BOOL.fieldOf("enabled").forGetter(STTPlayer2Site::enabled), (App)Codec.unboundedMap((Codec)Codec.STRING, (Codec)Codec.STRING).fieldOf("headers").forGetter(STTPlayer2Site::headers)).apply((Applicative)instance, STTPlayer2Site::new));

        @Override
        public STTPlayer2Site defaultSite() {
            return new STTPlayer2Site(API_TYPE, SerializableSite.defaultIcon(API_TYPE), "http://127.0.0.1:4315/v1/stt", true, Map.of("player2-game-key", "TouhouLittleMaid"));
        }

        @Override
        public Codec<STTPlayer2Site> codec() {
            return CODEC;
        }
    }
}

