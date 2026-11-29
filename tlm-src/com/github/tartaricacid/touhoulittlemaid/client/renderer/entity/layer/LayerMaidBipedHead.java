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
        this.skullModels = SkullBlockRenderer.m_173661_((EntityModelSet)modelSet);
    }

    /*
     * Unable to fully structure code
     */
    public void render(PoseStack poseStack, MultiBufferSource bufferIn, int packedLightIn, Mob mob, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        block7: {
            block6: {
                v0 = allowRenderHead = this.maidRenderer.getMainInfo().isShowCustomHead() != false && ((BedrockModel)this.m_117386_()).hasHead() != false;
                if (!allowRenderHead) {
                    return;
                }
                head = mob.m_6844_(EquipmentSlot.HEAD);
                if (!head.m_41619_()) {
                    item = head.m_41720_();
                    poseStack.m_85836_();
                    ((BedrockModel)this.m_117386_()).getHead().translateAndRotate(poseStack);
                    if (item instanceof BlockItem && (var15_14 = ((BlockItem)item).m_40614_()) instanceof AbstractSkullBlock) {
                        skullBlock = (AbstractSkullBlock)var15_14;
                        poseStack.m_85841_(1.1875f, -1.1875f, -1.1875f);
                        gameprofile = this.getSkullGameProfile(head);
                        poseStack.m_85837_(-0.5, 0.0, -0.5);
                        type = skullBlock.m_48754_();
                        modelBase = this.skullModels.get(type);
                        rendertype = SkullBlockRenderer.m_112523_((SkullBlock.Type)type, (GameProfile)gameprofile);
                        SkullBlockRenderer.m_173663_(null, (float)180.0f, (float)0.0f, (PoseStack)poseStack, (MultiBufferSource)bufferIn, (int)packedLightIn, (SkullModelBase)modelBase, (RenderType)rendertype);
                    }
                    poseStack.m_85849_();
                }
                if ((maid = IMaid.convert(mob)) == null) {
                    return;
                }
                stack = maid.getBackpackShowItem();
                type = stack.m_41720_();
                if (!(type instanceof BlockItem)) break block6;
                blockItem = (BlockItem)type;
                block = blockItem.m_40614_();
                if (!(block instanceof IPlantable)) ** GOTO lbl-1000
                iPlantable = (IPlantable)block;
                if (!(block instanceof DoublePlantBlock)) {
                    blockState = iPlantable.getPlant((BlockGetter)mob.m_9236_(), mob.m_20183_());
                } else lbl-1000:
                // 2 sources

                {
                    blockState = block.m_49966_();
                }
                poseStack.m_85836_();
                ((BedrockModel)this.m_117386_()).getHead().translateAndRotate(poseStack);
                poseStack.m_85841_(0.8f, -0.8f, -0.8f);
                poseStack.m_85837_(-0.5, 0.625, -0.5);
                Minecraft.m_91087_().m_91289_().renderSingleBlock(blockState, poseStack, bufferIn, packedLightIn, OverlayTexture.f_118083_, ModelData.EMPTY, null);
                poseStack.m_85849_();
                break block7;
            }
            SimpleHatsCompat.renderHat(poseStack, bufferIn, packedLightIn, mob, stack, (BedrockModel)this.m_117386_());
        }
    }

    @Nullable
    private GameProfile getSkullGameProfile(ItemStack head) {
        CompoundTag nbt;
        if (head.m_41782_() && (nbt = head.m_41783_()) != null && nbt.m_128425_(SKULL_OWNER_TAG, 10)) {
            return NbtUtils.m_129228_((CompoundTag)nbt.m_128469_(SKULL_OWNER_TAG));
        }
        return null;
    }
}

