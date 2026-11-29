/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.model.EntityModel
 *  net.minecraft.client.model.geom.EntityModelSet
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.layer;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.model.BedrockPart;
import com.github.tartaricacid.touhoulittlemaid.api.backpack.IMaidBackpack;
import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.BedrockModel;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityMaidRenderer;
import com.github.tartaricacid.touhoulittlemaid.entity.backpack.BackpackManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;

public class LayerMaidBackpack
extends RenderLayer<Mob, BedrockModel<Mob>> {
    private final EntityMaidRenderer renderer;

    public LayerMaidBackpack(EntityMaidRenderer renderer, EntityModelSet modelSet) {
        super((RenderLayerParent)renderer);
        this.renderer = renderer;
        BackpackManager.initClient(modelSet);
    }

    public void render(PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn, Mob mob, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        EntityMaid maid = IMaid.convertToMaid(mob);
        if (maid == null) {
            return;
        }
        if (!this.renderer.getMainInfo().isShowBackpack() || mob.isSleeping() || mob.isInvisible()) {
            return;
        }
        poseStack.scale(1.01f, 1.01f, 1.01f);
        if (((BedrockModel)this.getParentModel()).hasBackpackPositioningModel()) {
            BedrockPart renderer = ((BedrockModel)this.getParentModel()).getBackpackPositioningModel();
            poseStack.translate((double)renderer.x * 0.0625, 0.0625 * (double)(renderer.y - 23.0f + 8.0f), 0.0625 * (double)(renderer.z + 4.0f));
        } else {
            poseStack.translate(0.0, -0.5, 0.25);
        }
        IMaidBackpack type = maid.getConfigManager().isShowBackpack() ? maid.getMaidBackpackType() : BackpackManager.getEmptyBackpack();
        BackpackManager.findBackpackModel(type.getId()).ifPresent(pair -> LayerMaidBackpack.renderColoredCutoutModel((EntityModel)((EntityModel)pair.getLeft()), (ResourceLocation)((ResourceLocation)pair.getRight()), (PoseStack)poseStack, (MultiBufferSource)bufferIn, (int)packedLightIn, (LivingEntity)maid, (float)1.0f, (float)1.0f, (float)1.0f));
    }
}

