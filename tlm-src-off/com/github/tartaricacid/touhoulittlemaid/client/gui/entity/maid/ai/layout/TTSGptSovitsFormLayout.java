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
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.gptsovits.TTSGptSovitsSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.Translations;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.editor.TTSSiteEditorScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.FieldDescriptor;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.TTSSiteFormLayout;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.FlatColorButton;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public class TTSGptSovitsFormLayout
extends TTSSiteFormLayout {
    private static final List<String> PROMPT_LANG_OPTIONS = List.of("en", "zh", "jp", "auto");
    private static final List<String> TEXT_SPLIT_METHOD_OPTIONS = List.of("cut0", "cut1", "cut2", "cut3", "cut4", "cut5");
    private String promptLangValue;
    private String textSplitMethodValue;

    public TTSGptSovitsFormLayout(TTSSite sourceSite) {
        super(sourceSite);
        TTSGptSovitsSite site = (TTSGptSovitsSite)sourceSite;
        this.promptLangValue = site.promptLang();
        this.textSplitMethodValue = site.textSplitMethod();
    }

    @Override
    public List<FieldDescriptor> getFieldDescriptors() {
        TTSGptSovitsSite site = (TTSGptSovitsSite)this.sourceSite;
        return List.of(new FieldDescriptor("url", site.url(), true, false), new FieldDescriptor("secret_key", site.secretKey(), true, true), new FieldDescriptor("ref_audio_path", site.refAudioPath(), true, false), new FieldDescriptor("prompt_text", site.promptText(), true, false));
    }

    @Override
    public int extraInit(int x, int y, int width, TTSSiteEditorScreen screen) {
        int oneThirdWidth = width / 3;
        screen.addRenderableWidget(new FlatColorButton(x, y + 2, oneThirdWidth, 18, (Component)this.promptLangName(), b -> b.setMessage((Component)this.nextPromptLang())));
        screen.addRenderableWidget(new FlatColorButton(x + oneThirdWidth + 4, y + 2, oneThirdWidth * 2 - 4, 18, (Component)this.textSplitMethodName(), b -> b.setMessage((Component)this.nextTextSplitMethod())));
        return 35;
    }

    public MutableComponent promptLangName() {
        return Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.gpt_sovits.lang.%s".formatted(this.promptLangValue));
    }

    public MutableComponent textSplitMethodName() {
        return Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.gpt_sovits.split.%s".formatted(this.textSplitMethodValue));
    }

    public MutableComponent nextPromptLang() {
        int index = PROMPT_LANG_OPTIONS.indexOf(this.promptLangValue);
        if (index == -1) {
            this.promptLangValue = PROMPT_LANG_OPTIONS.get(0);
        } else {
            int nextIndex = (index + 1) % PROMPT_LANG_OPTIONS.size();
            this.promptLangValue = PROMPT_LANG_OPTIONS.get(nextIndex);
        }
        return this.promptLangName();
    }

    public MutableComponent nextTextSplitMethod() {
        int index = TEXT_SPLIT_METHOD_OPTIONS.indexOf(this.textSplitMethodValue);
        if (index == -1) {
            this.textSplitMethodValue = TEXT_SPLIT_METHOD_OPTIONS.get(0);
        } else {
            int nextIndex = (index + 1) % TEXT_SPLIT_METHOD_OPTIONS.size();
            this.textSplitMethodValue = TEXT_SPLIT_METHOD_OPTIONS.get(nextIndex);
        }
        return this.textSplitMethodName();
    }

    @Override
    @Nullable
    public TTSSite buildSite(Function<String, String> fieldValues, Map<String, String> models, Consumer<Component> showStatus) {
        TTSGptSovitsSite site = (TTSGptSovitsSite)this.sourceSite;
        String url = fieldValues.apply("url");
        if (StringUtils.isBlank((CharSequence)url)) {
            showStatus.accept((Component)Translations.URL_IS_EMPTY);
            return null;
        }
        return new TTSGptSovitsSite(site.id(), site.icon(), url, site.enabled(), fieldValues.apply("secret_key"), fieldValues.apply("ref_audio_path"), fieldValues.apply("prompt_text"), this.promptLangValue, this.textSplitMethodValue, site.auxRefAudioPaths(), site.headers());
    }
}

