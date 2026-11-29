/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  org.apache.commons.lang3.StringUtils
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout;

import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.siliconflow.STTSiliconflowSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.Translations;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.FieldDescriptor;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.STTSiteFormLayout;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.network.chat.Component;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public class STTSiliconflowFormLayout
extends STTSiteFormLayout {
    public STTSiliconflowFormLayout(STTSite sourceSite) {
        super(sourceSite);
    }

    @Override
    public List<FieldDescriptor> getFieldDescriptors() {
        STTSiliconflowSite site = (STTSiliconflowSite)this.sourceSite;
        return List.of(new FieldDescriptor("url", site.url(), true, false), new FieldDescriptor("secret_key", site.getSecretKey(), true, true), new FieldDescriptor("models", site.getModel(), true, false));
    }

    @Override
    @Nullable
    public STTSite buildSite(Function<String, String> fieldValues, Consumer<Component> showStatus) {
        STTSiliconflowSite site = (STTSiliconflowSite)this.sourceSite;
        String url = StringUtils.trimToEmpty((String)fieldValues.apply("url"));
        if (StringUtils.isBlank((CharSequence)url)) {
            showStatus.accept((Component)Translations.URL_IS_EMPTY);
            return null;
        }
        if (StringUtils.isBlank((CharSequence)fieldValues.apply("secret_key"))) {
            showStatus.accept((Component)Translations.SECRET_KEY_IS_EMPTY);
            return null;
        }
        return new STTSiliconflowSite(site.id(), site.icon(), site.enabled(), url, StringUtils.trimToEmpty((String)fieldValues.apply("secret_key")), StringUtils.trimToEmpty((String)fieldValues.apply("models")));
    }
}

