/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.blaze3d.vertex.VertexConsumer
 *  com.mojang.math.Axis
 *  net.minecraft.Util
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.blockentity.BlockEntityRenderer
 *  net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider$Context
 *  net.minecraft.core.Direction
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.level.block.HorizontalDirectionalBlock
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity;

import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.SimpleBedrockModel;
import com.github.tartaricacid.touhoulittlemaid.client.resource.BedrockModelLoader;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityMaidBed;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.util.function.Function;
import net.minecraft.Util;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.properties.Property;

public class TileEntityMaidBedRenderer
implements BlockEntityRenderer<TileEntityMaidBed> {
    private final BlockEntityRendererProvider.Context context;
    private final Function<DyeColor, SimpleBedrockModel<?>> cacheModel = Util.memoize(color -> {
        ResourceLocation id = new ResourceLocation("touhou_little_maid", "bedrock/block/maid_bed/" + color.getName());
        return BedrockModelLoader.getModel(id);
    });
    private final Function<DyeColor, ResourceLocation> cacheTexture = Util.memoize(color -> new ResourceLocation("touhou_little_maid", "textures/bedrock/block/maid_bed/" + color.getName() + ".png"));

    public TileEntityMaidBedRenderer(BlockEntityRendererProvider.Context context) {
        this.context = context;
    }

    public void render(TileEntityMaidBed bed, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay) {
        DyeColor dyeColor = bed.getColor();
        SimpleBedrockModel<?> model = this.cacheModel.apply(dyeColor);
        ResourceLocation texture = this.cacheTexture.apply(dyeColor);
        poseStack.pushPose();
        int rotation = ((Direction)bed.getBlockState().getValue((Property)HorizontalDirectionalBlock.FACING)).get2DDataValue();
        poseStack.rotateAround(Axis.YN.rotationDegrees((float)(rotation * 90)), 0.5f, 0.0f, 0.5f);
        poseStack.translate(0.5, 1.5, -0.5);
        poseStack.scale(-1.0f, -1.0f, 1.0f);
        VertexConsumer vertexConsumer = dyeColor == DyeColor.BLUE ? buffer.getBuffer(RenderType.entityTranslucent((ResourceLocation)texture)) : buffer.getBuffer(RenderType.entityCutoutNoCull((ResourceLocation)texture));
        model.renderToBuffer(poseStack, vertexConsumer, packedLight, packedOverlay, 1.0f, 1.0f, 1.0f, 1.0f);
        poseStack.popPose();
    }

    public boolean shouldRenderOffScreen(TileEntityMaidBed pBlockEntity) {
        return true;
    }
}

