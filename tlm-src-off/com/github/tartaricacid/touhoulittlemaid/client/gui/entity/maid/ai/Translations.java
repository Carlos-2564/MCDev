/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public interface Translations {
    public static final MutableComponent SITE_ID_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.site_id");
    public static final MutableComponent URL_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.url");
    public static final MutableComponent SECRET_ID_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.secret_id");
    public static final MutableComponent SECRET_KEY_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.secret_key");
    public static final MutableComponent ADD_MODEL_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.add_model");
    public static final MutableComponent MODEL_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.model");
    public static final MutableComponent MODELS_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.models");
    public static final MutableComponent VOICES_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.voices");
    public static final MutableComponent SAVE_NAME = Component.translatable((String)"selectWorld.edit.save");
    public static final MutableComponent SAVE_QUIT_NAME = Component.translatable((String)"gui.touhou_little_maid.button.maid_ai_chat_config.edit_custom_setting.save_and_quit");
    public static final MutableComponent ENG_SER_VICE_TYPE_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.eng_ser_vice_type");
    public static final MutableComponent HOT_WORD_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.hot_word");
    public static final MutableComponent SITE_ID_IS_EMPTY = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.site_id_is_empty");
    public static final MutableComponent SITE_ID_ALREADY_EXISTS = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.site_id_already_exists");
    public static final MutableComponent URL_IS_EMPTY = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.url_is_empty");
    public static final MutableComponent MODEL_IS_EMPTY = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.model_is_empty");
    public static final MutableComponent SECRET_ID_IS_EMPTY = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.secret_id_is_empty");
    public static final MutableComponent SECRET_KEY_IS_EMPTY = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.secret_key_is_empty");
    public static final MutableComponent APP_KEY_IS_EMPTY = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.app_key_is_empty");
    public static final MutableComponent VOICE_IS_EMPTY = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.voice_is_empty");
    public static final MutableComponent SITE_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.site").withStyle(ChatFormatting.UNDERLINE);
    public static final MutableComponent SITE_LLM_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.site.llm");
    public static final MutableComponent SITE_TTS_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.site.tts");
    public static final MutableComponent STT_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.stt").withStyle(ChatFormatting.UNDERLINE);
    public static final MutableComponent STT_CONFIG_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.stt.config");
    public static final MutableComponent STT_SITE_NAME = Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.stt.site");

    public static MutableComponent llmEditorTitle(Object ... args) {
        return Component.translatable((String)"ai.touhou_little_maid.chat.settings.llm_editor.title", (Object[])args);
    }

    public static MutableComponent ttsEditorTitle(Object ... args) {
        return Component.translatable((String)"ai.touhou_little_maid.chat.settings.tts_editor.title", (Object[])args);
    }

    public static MutableComponent sttEditorTitle(Object ... args) {
        return Component.translatable((String)"ai.touhou_little_maid.chat.settings.stt_editor.title", (Object[])args);
    }

    public static MutableComponent sttEnable(boolean sttEnabled) {
        if (sttEnabled) {
            return Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.enabled");
        }
        return Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.disabled");
    }
}

