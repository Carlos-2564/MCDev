/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout;

import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTSite;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.layout.FieldDescriptor;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

public abstract class STTSiteFormLayout {
    protected final STTSite sourceSite;

    protected STTSiteFormLayout(STTSite sourceSite) {
        this.sourceSite = sourceSite;
    }

    public abstract List<FieldDescriptor> getFieldDescriptors();

    @Nullable
    public abstract STTSite buildSite(Function<String, String> var1, Consumer<Component> var2);
}

