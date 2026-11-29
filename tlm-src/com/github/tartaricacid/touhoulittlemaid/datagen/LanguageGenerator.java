/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.data.PackOutput
 *  net.minecraft.network.chat.ComponentContents
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.network.chat.contents.TranslatableContents
 *  net.minecraftforge.common.data.LanguageProvider
 */
package com.github.tartaricacid.touhoulittlemaid.datagen;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraftforge.common.data.LanguageProvider;

public class LanguageGenerator
extends LanguageProvider {
    private static final List<MutableComponent> DATA = Lists.newArrayList();

    public LanguageGenerator(PackOutput output) {
        super(output, "touhou_little_maid", "en_us");
    }

    public static void addLanguage(MutableComponent component) {
        DATA.add(component);
    }

    protected void addTranslations() {
        DATA.forEach(component -> {
            ComponentContents patt881$temp = component.m_214077_();
            if (patt881$temp instanceof TranslatableContents) {
                TranslatableContents translatableContents = (TranslatableContents)patt881$temp;
                String key = translatableContents.m_237508_();
                this.add(key, "");
            }
        });
    }
}

