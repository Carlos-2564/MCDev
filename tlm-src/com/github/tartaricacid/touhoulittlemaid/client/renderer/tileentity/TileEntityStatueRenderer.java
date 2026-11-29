/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.math.Axis
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.blockentity.BlockEntityRenderer
 *  net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider$Context
 *  net.minecraft.client.renderer.entity.EntityRenderDispatcher
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.level.Level
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.api.client.render.MaidRenderState;
import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.SimpleBedrockModel;
import com.github.tartaricacid.touhoulittlemaid.client.resource.BedrockModelLoader;
import com.github.tartaricacid.touhoulittlemaid.compat.ysm.YsmCompat;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityStatue;
import com.github.tartaricacid.touhoulittlemaid.util.EntityCacheUtil;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

public class TileEntityStatueRenderer
implements BlockEntityRenderer<TileEntityStatue> {
    private static final ResourceLocation TEXTURE = new ResourceLocation("touhou_little_maid", "textures/bedrock/block/statue_base.png");
    private final SimpleBedrockModel<Entity> BASE_MODEL = BedrockModelLoader.getModel(BedrockModelLoader.STATUE_BASE);

    public TileEntityStatueRenderer(BlockEntityRendererProvider.Context context) {
    }

    public void render(TileEntityStatue te, float partialTicks, PoseStack poseStack, MultiBufferSource bufferIn, int combinedLightIn, int combinedOverlayIn) {
        if (!te.isCoreBlock()) {
            return;
        }
        poseStack.m_85836_();
        this.setTranslateAndPose(te, poseStack);
        poseStack.m_252781_(Axis.f_252393_.m_252977_(180.0f));
        VertexConsumer buffer = bufferIn.m_6299_(RenderType.m_110458_((ResourceLocation)TEXTURE));
        this.BASE_MODEL.m_7695_(poseStack, buffer, combinedLightIn, combinedOverlayIn, 1.0f, 1.0f, 1.0f, 1.0f);
        poseStack.m_85849_();
        CompoundTag data = te.getExtraMaidData();
        ClientLevel world = Minecraft.m_91087_().f_91073_;
        if (data == null || world == null) {
            return;
        }
        EntityType.m_20632_((String)data.m_128461_("id")).ifPresent(arg_0 -> this.lambda$render$0(te, poseStack, bufferIn, combinedLightIn, data, (Level)world, arg_0));
    }

    private void renderEntity(TileEntityStatue te, PoseStack poseStack, MultiBufferSource bufferIn, int combinedLightIn, CompoundTag data, Level world, EntityType<?> type) throws ExecutionException {
        Entity entity;
        if (type.equals(InitEntities.MAID.get())) {
            long posId = te.m_58899_().m_121878_();
            entity = (Entity)EntityCacheUtil.STATUE_CACHE.get((Object)posId, () -> new EntityMaid(world));
        } else {
            entity = (Entity)EntityCacheUtil.ENTITY_CACHE.get(type, () -> {
                Entity e = type.m_20615_(world);
                return Objects.requireNonNullElseGet(e, () -> new EntityMaid(world));
            });
        }
        entity.m_20258_(data);
        if (entity instanceof EntityMaid) {
            EntityMaid maid = (EntityMaid)entity;
            EntityCacheUtil.clearMaidDataResidue(maid, true);
            maid.renderState = MaidRenderState.STATUE;
            maid.f_19797_ = YsmCompat.isInstalled() && maid.isYsmModel() ? (int)world.m_46467_() : 0;
        }
        float size = te.getSize().getScale();
        float offset = 0.0f;
        if (te.getSize() == TileEntityStatue.Size.MIDDLE) {
            offset = 0.25f;
        } else if (te.getSize() == TileEntityStatue.Size.BIG) {
            offset = 0.33333334f;
        }
        poseStack.m_85836_();
        poseStack.m_85841_(size, size, size);
        poseStack.m_85837_(0.5 / (double)size, 0.21328125, 0.5 / (double)size);
        switch (te.getFacing()) {
            case EAST: {
                poseStack.m_252781_(Axis.f_252436_.m_252977_(90.0f));
                break;
            }
            case WEST: {
                poseStack.m_252781_(Axis.f_252436_.m_252977_(270.0f));
                break;
            }
            case SOUTH: {
                break;
            }
            default: {
                poseStack.m_252781_(Axis.f_252436_.m_252977_(180.0f));
            }
        }
        EntityRenderDispatcher render = Minecraft.m_91087_().m_91290_();
        boolean isShowHitBox = render.m_114377_();
        render.m_114473_(false);
        render.m_114384_(entity, (double)offset, 0.0, (double)(-offset), 0.0f, 0.0f, poseStack, bufferIn, combinedLightIn);
        render.m_114473_(isShowHitBox);
        poseStack.m_85849_();
    }

    private void setTranslateAndPose(TileEntityStatue te, PoseStack poseStack) {
        float size = te.getSize().getScale();
        float offset = 0.0f;
        if (te.getSize() == TileEntityStatue.Size.MIDDLE) {
            offset = 0.25f;
        } else if (te.getSize() == TileEntityStatue.Size.BIG) {
            offset = 0.33333334f;
        }
        switch (te.getFacing()) {
            case EAST: {
                poseStack.m_252880_(-offset * size, 0.0f, -offset * size);
                break;
            }
            case NORTH: {
                poseStack.m_252880_(-offset * size, 0.0f, offset * size);
                break;
            }
            case WEST: {
                poseStack.m_252880_(offset * size, 0.0f, offset * size);
                break;
            }
            case SOUTH: {
                poseStack.m_252880_(offset * size, 0.0f, -offset * size);
                break;
            }
            default: {
                poseStack.m_252880_(0.0f, 0.0f, 0.0f);
            }
        }
        poseStack.m_85841_(size, size, size);
        poseStack.m_85837_(0.5 / (double)size, 1.5, 0.5 / (double)size);
    }

    private /* synthetic */ void lambda$render$0(TileEntityStatue te, PoseStack poseStack, MultiBufferSource bufferIn, int combinedLightIn, CompoundTag data, Level world, EntityType type) {
        try {
            this.renderEntity(te, poseStack, bufferIn, combinedLightIn, data, world, type);
        }
        catch (ExecutionException e) {
            TouhouLittleMaid.LOGGER.error("Failed to render statue preview entity", (Throwable)e);
        }
    }
}

