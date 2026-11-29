/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.block.model.BakedQuad
 *  net.minecraft.client.renderer.block.model.ItemOverrides
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.client.resources.model.BakedModel
 *  net.minecraft.core.Direction
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.item.ItemDisplayContext
 *  net.minecraft.world.level.block.state.BlockState
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.item;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

public class ReplaceableBakedModel
implements BakedModel {
    private final BakedModel rawBakedModel;
    private final BakedModel replacedBakedModel;
    private final Supplier<Boolean> isReplace;

    public ReplaceableBakedModel(BakedModel rawBakedModel, BakedModel replacedBakedModel, Supplier<Boolean> isReplace) {
        this.rawBakedModel = rawBakedModel;
        this.replacedBakedModel = replacedBakedModel;
        this.isReplace = isReplace;
    }

    public List<BakedQuad> m_213637_(@Nullable BlockState pState, @Nullable Direction pDirection, RandomSource random) {
        if (this.isReplace.get().booleanValue()) {
            return this.replacedBakedModel.m_213637_(pState, pDirection, random);
        }
        return this.rawBakedModel.m_213637_(pState, pDirection, random);
    }

    public boolean m_7541_() {
        return this.rawBakedModel.m_7541_();
    }

    public boolean m_7539_() {
        return this.rawBakedModel.m_7539_();
    }

    public boolean m_7547_() {
        return this.rawBakedModel.m_7547_();
    }

    public boolean m_7521_() {
        return false;
    }

    public TextureAtlasSprite m_6160_() {
        return this.rawBakedModel.m_6160_();
    }

    public ItemOverrides m_7343_() {
        if (this.isReplace.get().booleanValue()) {
            return this.replacedBakedModel.m_7343_();
        }
        return this.rawBakedModel.m_7343_();
    }

    public BakedModel applyTransform(ItemDisplayContext type, PoseStack mat, boolean applyLeftHandTransform) {
        if (this.isReplace.get().booleanValue()) {
            return this.replacedBakedModel.applyTransform(type, mat, applyLeftHandTransform);
        }
        return this.rawBakedModel.applyTransform(type, mat, applyLeftHandTransform);
    }
}

