/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.EditBox
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai;

import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class FormField {
    public static final String URL = "url";
    public static final String SECRET_ID = "secret_id";
    public static final String SECRET_KEY = "secret_key";
    public static final String MODEL = "model";
    public static final String MODELS = "models";
    public static final String APP_KEY = "app_key";
    public static final String ENG_SER_VICE_TYPE = "eng_ser_vice_type";
    public static final String HOT_WORD = "hot_word";
    public static final String REF_AUDIO_PATH = "ref_audio_path";
    public static final String PROMPT_TEXT = "prompt_text";
    public final String label;
    public final boolean editable;
    public final boolean secret;
    public String value;
    public EditBox box;

    public FormField(String label, String value, boolean editable, boolean secret) {
        this.label = label;
        this.value = value;
        this.editable = editable;
        this.secret = secret;
    }

    public void syncFromBox() {
        if (this.box != null) {
            this.value = this.box.getValue();
        }
    }

    public String value() {
        return this.box != null ? this.box.getValue() : this.value;
    }

    public MutableComponent i18nName() {
        return Component.translatable((String)"ai.touhou_little_maid.chat.settings.hub.%s".formatted(this.label));
    }
}

