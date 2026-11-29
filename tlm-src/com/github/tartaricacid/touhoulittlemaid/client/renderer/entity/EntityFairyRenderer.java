/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.entity.MobRenderer
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.entity;

import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.SimpleBedrockModel;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityBabyFairyRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.NewEntityFairyRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.resource.BedrockModelLoader;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.MiscConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.monster.EntityFairy;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.Objects;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;

public class EntityFairyRenderer
extends MobRenderer<EntityFairy, SimpleBedrockModel<EntityFairy>> {
    private static final ResourceLocation TEXTURE_0 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_0.png");
    private static final ResourceLocation TEXTURE_1 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_1.png");
    private static final ResourceLocation TEXTURE_2 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_2.png");
    private static final ResourceLocation TEXTURE_3 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_3.png");
    private static final ResourceLocation TEXTURE_4 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_4.png");
    private static final ResourceLocation TEXTURE_5 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_5.png");
    private static final ResourceLocation TEXTURE_6 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_6.png");
    private static final ResourceLocation TEXTURE_7 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_7.png");
    private static final ResourceLocation TEXTURE_8 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_8.png");
    private static final ResourceLocation TEXTURE_9 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_9.png");
    private static final ResourceLocation TEXTURE_10 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_10.png");
    private static final ResourceLocation TEXTURE_11 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_11.png");
    private static final ResourceLocation TEXTURE_12 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_12.png");
    private static final ResourceLocation TEXTURE_13 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_13.png");
    private static final ResourceLocation TEXTURE_14 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_14.png");
    private static final ResourceLocation TEXTURE_15 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_15.png");
    private static final ResourceLocation TEXTURE_16 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_16.png");
    private static final ResourceLocation TEXTURE_17 = new ResourceLocation("touhou_little_maid", "textures/bedrock/entity/maid_fairy/maid_fairy_17.png");
    private final NewEntityFairyRenderer newEntityFairyRenderer;
    private final EntityBabyFairyRenderer babyFairyRenderer;

    public EntityFairyRenderer(EntityRendererProvider.Context context) {
        super(context, Objects.requireNonNull(BedrockModelLoader.getModel(BedrockModelLoader.MAID_FAIRY)), 0.5f);
        this.newEntityFairyRenderer = new NewEntityFairyRenderer(context);
        this.babyFairyRenderer = new EntityBabyFairyRenderer(context);
    }

    public void render(EntityFairy fairy, float entityYaw, float partialTicks, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        if (((Boolean)MiscConfig.USE_NEW_MAID_FAIRY_MODEL.get()).booleanValue()) {
            if (fairy.m_6162_()) {
                this.babyFairyRenderer.m_7392_((Mob)fairy, entityYaw, partialTicks, poseStack, buffer, packedLight);
            } else {
                this.newEntityFairyRenderer.m_7392_((Mob)fairy, entityYaw, partialTicks, poseStack, buffer, packedLight);
            }
        } else {
            super.m_7392_((Mob)fairy, entityYaw, partialTicks, poseStack, buffer, packedLight);
        }
    }

    protected void setupRotations(EntityFairy fairy, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTicks) {
        super.m_7523_((LivingEntity)fairy, poseStack, ageInTicks, rotationYaw, partialTicks);
        if (!fairy.m_20096_()) {
            poseStack.m_252781_(Axis.f_252495_.m_252961_(0.13962634f));
        }
    }

    public ResourceLocation getTextureLocation(EntityFairy entity) {
        if (((Boolean)MiscConfig.USE_NEW_MAID_FAIRY_MODEL.get()).booleanValue()) {
            return this.newEntityFairyRenderer.getTextureLocation(entity);
        }
        return switch (entity.getFairyTypeOrdinal()) {
            case 1 -> TEXTURE_1;
            case 2 -> TEXTURE_2;
            case 3 -> TEXTURE_3;
            case 4 -> TEXTURE_4;
            case 5 -> TEXTURE_5;
            case 6 -> TEXTURE_6;
            case 7 -> TEXTURE_7;
            case 8 -> TEXTURE_8;
            case 9 -> TEXTURE_9;
            case 10 -> TEXTURE_10;
            case 11 -> TEXTURE_11;
            case 12 -> TEXTURE_12;
            case 13 -> TEXTURE_13;
            case 14 -> TEXTURE_14;
            case 15 -> TEXTURE_15;
            case 16 -> TEXTURE_16;
            case 17 -> TEXTURE_17;
            default -> TEXTURE_0;
        };
    }
}

