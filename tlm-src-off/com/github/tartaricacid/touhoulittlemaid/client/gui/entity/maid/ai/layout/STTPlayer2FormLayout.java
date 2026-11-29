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
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.player2.STTPlayer2Site;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.Translations;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.FieldDescriptor;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.STTSiteFormLayout;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.network.chat.Component;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public class STTPlayer2FormLayout
extends STTSiteFormLayout {
    public STTPlayer2FormLayout(STTSite sourceSite) {
        super(sourceSite);
    }

    @Override
    public List<FieldDescriptor> getFieldDescriptors() {
        return List.of(new FieldDescriptor("url", this.sourceSite.url(), true, false));
    }

    @Override
    @Nullable
    public STTSite buildSite(Function<String, String> fieldValues, Consumer<Component> showStatus) {
        STTPlayer2Site site = (STTPlayer2Site)this.sourceSite;
        String url = StringUtils.trimToEmpty((String)fieldValues.apply("url"));
        if (StringUtils.isBlank((CharSequence)url)) {
            showStatus.accept((Component)Translations.URL_IS_EMPTY);
            return null;
        }
        return new STTPlayer2Site(site.id(), site.icon(), url, site.enabled(), site.headers());
    }
}

