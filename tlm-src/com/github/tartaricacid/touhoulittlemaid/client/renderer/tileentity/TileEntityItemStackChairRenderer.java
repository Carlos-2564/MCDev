/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.geom.EntityModelSet
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher
 *  net.minecraft.client.renderer.entity.EntityRenderDispatcher
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.item.ItemDisplayContext
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityChairRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.resource.CustomPackLoader;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityChair;
import com.github.tartaricacid.touhoulittlemaid.item.ItemChair;
import com.github.tartaricacid.touhoulittlemaid.util.EntityCacheUtil;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class TileEntityItemStackChairRenderer
extends BlockEntityWithoutLevelRenderer {
    public TileEntityItemStackChairRenderer(BlockEntityRenderDispatcher dispatcher, EntityModelSet modelSet) {
        super(dispatcher, modelSet);
    }

    public void m_108829_(ItemStack itemStackIn, ItemDisplayContext transformType, PoseStack poseStack, MultiBufferSource buffer, int combinedLight, int combinedOverlay) {
        EntityChair entityChair;
        ClientLevel world = Minecraft.m_91087_().f_91073_;
        if (world == null) {
            return;
        }
        ItemChair.Data data = ItemChair.getData(itemStackIn);
        float renderItemScale = CustomPackLoader.CHAIR_MODELS.getModelRenderItemScale(data.getModelId());
        try {
            entityChair = (EntityChair)((Object)EntityCacheUtil.ENTITY_CACHE.get(EntityChair.TYPE, () -> TileEntityItemStackChairRenderer.lambda$renderByItem$1((Level)world)));
        }
        catch (ClassCastException | ExecutionException e) {
            TouhouLittleMaid.LOGGER.error("Failed to render chair item preview", (Throwable)e);
            return;
        }
        entityChair.setModelId(data.getModelId());
        poseStack.m_85836_();
        poseStack.m_85841_(renderItemScale, renderItemScale, renderItemScale);
        EntityRenderDispatcher render = Minecraft.m_91087_().m_91290_();
        boolean isShowHitBox = render.m_114377_();
        render.m_114473_(false);
        EntityChairRenderer.renderHitBox = false;
        RenderSystem.runAsFancy(() -> render.m_114384_((Entity)entityChair, (double)(1.0f / renderItemScale) - 0.125, 0.25, 0.75, 0.0f, 0.0f, poseStack, buffer, combinedLight));
        EntityChairRenderer.renderHitBox = true;
        render.m_114473_(isShowHitBox);
        poseStack.m_85849_();
    }

    private static /* synthetic */ Entity lambda$renderByItem$1(Level world) throws Exception {
        Entity e = EntityChair.TYPE.m_20615_(world);
        return Objects.requireNonNullElseGet(e, () -> new EntityChair(world));
    }
}

