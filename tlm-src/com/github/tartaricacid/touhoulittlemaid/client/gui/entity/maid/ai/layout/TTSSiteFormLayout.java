/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout;

import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.Translations;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.editor.TTSSiteEditorScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.FieldDescriptor;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.Nullable;

public abstract class TTSSiteFormLayout {
    protected final TTSSite sourceSite;

    protected TTSSiteFormLayout(TTSSite sourceSite) {
        this.sourceSite = sourceSite;
    }

    public abstract List<FieldDescriptor> getFieldDescriptors();

    @Nullable
    public abstract TTSSite buildSite(Function<String, String> var1, Map<String, String> var2, Consumer<Component> var3);

    public int extraInit(int x, int y, int width, TTSSiteEditorScreen screen) {
        return 0;
    }

    public Map<String, String> getInitialModels() {
        return Map.of();
    }

    public boolean supportsModelRows() {
        return false;
    }

    public MutableComponent modelsTitle() {
        return Translations.MODELS_NAME;
    }
}

