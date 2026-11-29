/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  org.apache.commons.lang3.StringUtils
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout;

import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.minimax.TTSMiniMaxSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.Translations;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.FieldDescriptor;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSSiteFormLayout;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public class TTSMiniMaxFormLayout
extends TTSSiteFormLayout {
    public TTSMiniMaxFormLayout(TTSSite sourceSite) {
        super(sourceSite);
    }

    @Override
    public List<FieldDescriptor> getFieldDescriptors() {
        TTSMiniMaxSite site = (TTSMiniMaxSite)this.sourceSite;
        return List.of(new FieldDescriptor("url", site.url(), true, false), new FieldDescriptor("secret_key", site.secretKey(), true, true), new FieldDescriptor("model", site.siteModel(), true, false));
    }

    @Override
    public boolean supportsModelRows() {
        return true;
    }

    @Override
    public Map<String, String> getInitialModels() {
        return ((TTSMiniMaxSite)this.sourceSite).models();
    }

    @Override
    public MutableComponent modelsTitle() {
        return Translations.VOICES_NAME;
    }

    @Override
    @Nullable
    public TTSSite buildSite(Function<String, String> fieldValues, Map<String, String> models, Consumer<Component> showStatus) {
        TTSMiniMaxSite site = (TTSMiniMaxSite)this.sourceSite;
        String url = fieldValues.apply("url");
        if (StringUtils.isBlank((CharSequence)url)) {
            showStatus.accept((Component)Translations.URL_IS_EMPTY);
            return null;
        }
        String secretKey = fieldValues.apply("secret_key");
        if (StringUtils.isBlank((CharSequence)secretKey)) {
            showStatus.accept((Component)Translations.SECRET_KEY_IS_EMPTY);
            return null;
        }
        String siteModel = fieldValues.apply("model");
        if (StringUtils.isBlank((CharSequence)siteModel)) {
            showStatus.accept((Component)Translations.MODEL_IS_EMPTY);
            return null;
        }
        if (models.isEmpty()) {
            showStatus.accept((Component)Translations.VOICE_IS_EMPTY);
            return null;
        }
        return new TTSMiniMaxSite(site.id(), site.icon(), url, site.enabled(), fieldValues.apply("secret_key"), siteModel, site.headers(), models);
    }
}

