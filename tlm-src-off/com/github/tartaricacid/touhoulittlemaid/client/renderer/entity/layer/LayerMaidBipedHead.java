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
 *  net.minecraft.client.renderer.entity.RenderLayerParent
 *  net.minecraft.client.renderer.entity.layers.RenderLayer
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
package com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.layer;

import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.BedrockModel;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityMaidRenderer;
import com.github.tartaricacid.touhoulittlemaid.compat.simplehats.SimpleHatsCompat;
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
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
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

public class LayerMaidBipedHead
extends RenderLayer<Mob, BedrockModel<Mob>> {
    private static final String SKULL_OWNER_TAG = "SkullOwner";
    private final EntityMaidRenderer maidRenderer;
    private final Map<SkullBlock.Type, SkullModelBase> skullModels;

    public LayerMaidBipedHead(EntityMaidRenderer maidRenderer, EntityModelSet modelSet) {
        super((RenderLayerParent)maidRenderer);
        this.maidRenderer = maidRenderer;
        this.skullModels = SkullBlockRenderer.createSkullRenderers((EntityModelSet)modelSet);
    }

    /*
     * Unable to fully structure code
     */
    public void render(PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn, Mob mob, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        block7: {
            block6: {
                v0 = allowRenderHead = this.maidRenderer.getMainInfo().isShowCustomHead() != false && ((BedrockModel)this.getParentModel()).hasHead() != false;
                if (!allowRenderHead) {
                    return;
                }
                head = mob.getItemBySlot(EquipmentSlot.HEAD);
                if (!head.isEmpty()) {
                    item = head.getItem();
                    poseStack.pushPose();
                    ((BedrockModel)this.getParentModel()).getHead().translateAndRotate(poseStack);
                    if (item instanceof BlockItem && (var15_14 = ((BlockItem)item).getBlock()) instanceof AbstractSkullBlock) {
                        skullBlock = (AbstractSkullBlock)var15_14;
                        poseStack.scale(1.1875f, -1.1875f, -1.1875f);
                        gameprofile = this.getSkullGameProfile(head);
                        poseStack.translate(-0.5, 0.0, -0.5);
                        type = skullBlock.getType();
                        modelBase = this.skullModels.get(type);
                        rendertype = SkullBlockRenderer.getRenderType((SkullBlock.Type)type, (GameProfile)gameprofile);
                        SkullBlockRenderer.renderSkull(null, (float)180.0f, (float)0.0f, (PoseStack)poseStack, (MultiBufferSource)bufferIn, (int)packedLightIn, (SkullModelBase)modelBase, (RenderType)rendertype);
                    }
                    poseStack.popPose();
                }
                if ((maid = IMaid.convert(mob)) == null) {
                    return;
                }
                stack = maid.getBackpackShowItem();
                type = stack.getItem();
                if (!(type instanceof BlockItem)) break block6;
                blockItem = (BlockItem)type;
                block = blockItem.getBlock();
                if (!(block instanceof IPlantable)) ** GOTO lbl-1000
                iPlantable = (IPlantable)block;
                if (!(block instanceof DoublePlantBlock)) {
                    blockState = iPlantable.getPlant((BlockGetter)mob.level(), mob.blockPosition());
                } else lbl-1000:
                // 2 sources

                {
                    blockState = block.defaultBlockState();
                }
                poseStack.pushPose();
                ((BedrockModel)this.getParentModel()).getHead().translateAndRotate(poseStack);
                poseStack.scale(0.8f, -0.8f, -0.8f);
                poseStack.translate(-0.5, 0.625, -0.5);
                Minecraft.getInstance().getBlockRenderer().renderSingleBlock(blockState, poseStack, bufferIn, packedLightIn, OverlayTexture.NO_OVERLAY, ModelData.EMPTY, null);
                poseStack.popPose();
                break block7;
            }
            SimpleHatsCompat.renderHat(poseStack, bufferIn, packedLightIn, mob, stack, (BedrockModel)this.getParentModel());
        }
    }

    @Nullable
    private GameProfile getSkullGameProfile(ItemStack head) {
        CompoundTag nbt;
        if (head.hasTag() && (nbt = head.getTag()) != null && nbt.contains(SKULL_OWNER_TAG, 10)) {
            return NbtUtils.readGameProfile((CompoundTag)nbt.getCompound(SKULL_OWNER_TAG));
        }
        return null;
    }
}

