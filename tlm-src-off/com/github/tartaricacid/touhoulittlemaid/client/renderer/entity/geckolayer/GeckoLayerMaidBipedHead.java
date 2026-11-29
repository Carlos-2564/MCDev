/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.blaze3d.vertex.PoseStack
 *  javax.annotation.Nullable
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.model.SkullModelBase
 *  net.minecraft.client.model.geom.EntityModelSet
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.RenderType
 *  net.minecraft.client.renderer.blockentity.SkullBlockRenderer
 *  net.minecraft.client.renderer.texture.OverlayTexture
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.AbstractSkullBlock
 *  net.minecraft.world.level.block.DoublePlantBlock
 *  net.minecraft.world.level.block.SkullBlock$Type
 *  net.minecraftforge.client.model.data.ModelData
 *  net.minecraftforge.common.IPlantable
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.geckolayer;

import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.compat.simplehats.SimpleHatsCompat;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.GeoLayerRenderer;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.IGeoEntityRenderer;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.util.RenderUtils;
import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.SkullBlockRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.AbstractSkullBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.common.IPlantable;

public class GeckoLayerMaidBipedHead<T extends Mob, R extends IGeoEntityRenderer<T>>
extends GeoLayerRenderer<T, R> {
    private static final String SKULL_OWNER_TAG = "SkullOwner";
    private final Map<SkullBlock.Type, SkullModelBase> skullModels;
    private final EntityModelSet modelSet;

    public GeckoLayerMaidBipedHead(R entityRendererIn, EntityModelSet modelSet) {
        super(entityRendererIn);
        this.modelSet = modelSet;
        this.skullModels = SkullBlockRenderer.createSkullRenderers((EntityModelSet)modelSet);
    }

    @Nullable
    private static GameProfile getSkullGameProfile(ItemStack head) {
        CompoundTag nbt;
        if (head.hasTag() && (nbt = head.getTag()) != null && nbt.contains(SKULL_OWNER_TAG, 10)) {
            return NbtUtils.readGameProfile((CompoundTag)nbt.getCompound(SKULL_OWNER_TAG));
        }
        return null;
    }

    @Override
    public GeoLayerRenderer<T, R> copy(R entityRendererIn) {
        return new GeckoLayerMaidBipedHead<T, R>(entityRendererIn, this.modelSet);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void render(PoseStack poseStack, MultiBufferSource buffer, int packedLight, T entity, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        block6: {
            block7: {
                animatableEntity = this.getGeoEntity(entity);
                if (animatableEntity.getGeoModel() == null) break block6;
                head = entity.getItemBySlot(EquipmentSlot.HEAD);
                model = animatableEntity.getGeoModel();
                v0 = allowRenderHead = animatableEntity.getMaidInfo().isShowCustomHead() != false && model.headBones().isEmpty() == false;
                if (!allowRenderHead) {
                    return;
                }
                if (!head.isEmpty()) {
                    item = head.getItem();
                    poseStack.pushPose();
                    RenderUtils.prepMatrixForLocator(poseStack, model.headBones());
                    if (item instanceof BlockItem && (var18_17 = (blockItem = (BlockItem)item).getBlock()) instanceof AbstractSkullBlock) {
                        skullBlock = (AbstractSkullBlock)var18_17;
                        poseStack.scale(-1.1875f, 1.1875f, -1.1875f);
                        gameprofile = GeckoLayerMaidBipedHead.getSkullGameProfile(head);
                        poseStack.translate(-0.5, 0.0, -0.5);
                        type = skullBlock.getType();
                        modelBase = this.skullModels.get(type);
                        rendertype = SkullBlockRenderer.getRenderType((SkullBlock.Type)type, (GameProfile)gameprofile);
                        SkullBlockRenderer.renderSkull(null, (float)180.0f, (float)0.0f, (PoseStack)poseStack, (MultiBufferSource)buffer, (int)packedLight, (SkullModelBase)modelBase, (RenderType)rendertype);
                    }
                    poseStack.popPose();
                }
                if ((maid = IMaid.convert(entity)) == null) {
                    return;
                }
                stack = maid.getBackpackShowItem();
                gameprofile = stack.getItem();
                if (!(gameprofile instanceof BlockItem)) break block7;
                blockItem = (BlockItem)gameprofile;
                block = blockItem.getBlock();
                if (!(block instanceof IPlantable)) ** GOTO lbl-1000
                iPlantable = (IPlantable)block;
                if (!(block instanceof DoublePlantBlock)) {
                    blockState = iPlantable.getPlant((BlockGetter)entity.level(), entity.blockPosition());
                } else lbl-1000:
                // 2 sources

                {
                    blockState = block.defaultBlockState();
                }
                poseStack.pushPose();
                RenderUtils.prepMatrixForLocator(poseStack, model.headBones());
                poseStack.scale(-0.8f, 0.8f, -0.8f);
                poseStack.translate(-0.5, 0.625, -0.5);
                Minecraft.getInstance().getBlockRenderer().renderSingleBlock(blockState, poseStack, buffer, packedLight, OverlayTexture.NO_OVERLAY, ModelData.EMPTY, null);
                poseStack.popPose();
                break block6;
            }
            SimpleHatsCompat.renderGeckoHat(poseStack, buffer, packedLight, entity, stack, model.headBones());
        }
    }
}

