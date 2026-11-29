/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.HolderLookup$Provider
 *  net.minecraft.data.PackOutput
 *  net.minecraft.data.tags.DamageTypeTagsProvider
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.DamageTypeTags
 *  net.minecraftforge.common.data.ExistingFileHelper
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.datagen.tag;

import com.github.tartaricacid.touhoulittlemaid.init.InitDamage;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.DamageTypeTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

public class TagDamage
extends DamageTypeTagsProvider {
    public TagDamage(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, "touhou_little_maid", existingFileHelper);
    }

    protected void m_6577_(HolderLookup.Provider pProvider) {
        this.m_206424_(DamageTypeTags.f_268524_).m_255204_(InitDamage.DANMAKU);
        this.m_206424_(DamageTypeTags.f_273821_).m_255204_(InitDamage.DANMAKU_ENDER_KILLER).m_176839_(new ResourceLocation("tacz", "bullet"));
    }
}

