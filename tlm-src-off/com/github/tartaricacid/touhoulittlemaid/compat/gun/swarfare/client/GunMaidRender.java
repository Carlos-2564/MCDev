/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.atsuishio.superbwarfare.item.DispenserLaunchable
 *  com.atsuishio.superbwarfare.item.gun.GunItem
 *  com.mojang.blaze3d.vertex.PoseStack
 *  com.mojang.math.Axis
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.entity.ItemRenderer
 *  net.minecraft.client.renderer.texture.OverlayTexture
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemDisplayContext
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.registries.ForgeRegistries
 */
package com.github.tartaricacid.touhoulittlemaid.compat.gun.swarfare.client;

import com.atsuishio.superbwarfare.item.DispenserLaunchable;
import com.atsuishio.superbwarfare.item.gun.GunItem;
import com.github.tartaricacid.touhoulittlemaid.api.backpack.IMaidBackpack;
import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.compat.gun.swarfare.SWarfareCompat;
import com.github.tartaricacid.touhoulittlemaid.entity.backpack.BackpackManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.animated.ILocationModel;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.util.RenderUtils;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.registries.ForgeRegistries;

@OnlyIn(value=Dist.CLIENT)
public class GunMaidRender {
    public static void addItemTranslate(PoseStack matrixStack, ItemStack itemStack, boolean isLeft) {
        Item item;
        if (!isLeft && (item = itemStack.getItem()) instanceof GunItem) {
            GunItem gun = (GunItem)item;
            matrixStack.translate(0.0, -0.0625, 0.0);
            ResourceLocation id = ForgeRegistries.ITEMS.getKey((Object)gun);
            if (SWarfareCompat.MINIGUN_ID.equals((Object)id)) {
                matrixStack.mulPose(Axis.ZP.rotationDegrees(20.0f));
                matrixStack.mulPose(Axis.XP.rotationDegrees(25.0f));
            } else if (SWarfareCompat.M_2_HB_ID.equals((Object)id)) {
                matrixStack.mulPose(Axis.ZP.rotationDegrees(10.0f));
                matrixStack.mulPose(Axis.XP.rotationDegrees(10.0f));
            }
        }
    }

    public static void renderBackGun(PoseStack matrixStack, MultiBufferSource bufferIn, int packedLightIn, ItemStack stack, IMaid maid) {
        EntityMaid entityMaid;
        Item item = stack.getItem();
        if (!(item instanceof GunItem) && !(item instanceof DispenserLaunchable)) {
            return;
        }
        matrixStack.pushPose();
        matrixStack.mulPose(Axis.ZP.rotationDegrees(180.0f));
        matrixStack.mulPose(Axis.XP.rotationDegrees(180.0f));
        matrixStack.translate(0.0, 0.5, -0.25);
        if (maid instanceof EntityMaid && (entityMaid = (EntityMaid)maid).getConfigManager().isShowBackpack()) {
            maid.getMaidBackpackType().offsetBackpackItem(matrixStack);
        } else {
            BackpackManager.getEmptyBackpack().offsetBackpackItem(matrixStack);
        }
        matrixStack.pushPose();
        matrixStack.mulPose(Axis.XP.rotationDegrees(180.0f));
        matrixStack.mulPose(Axis.ZP.rotationDegrees(-35.0f));
        matrixStack.scale(0.6f, 0.6f, 0.6f);
        Mob mob = maid.asEntity();
        Minecraft.getInstance().getItemRenderer().renderStatic((LivingEntity)mob, stack, ItemDisplayContext.FIXED, false, matrixStack, bufferIn, mob.level(), packedLightIn, OverlayTexture.NO_OVERLAY, mob.getId());
        matrixStack.popPose();
        matrixStack.popPose();
    }

    public static void renderBackGun(ItemStack heldItem, ILocationModel geoModel, IMaid maid, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        boolean showInWaist;
        EntityMaid entityMaid;
        Item item = heldItem.getItem();
        if (!(item instanceof GunItem) && !(item instanceof DispenserLaunchable)) {
            return;
        }
        Mob entity = maid.asEntity();
        IMaidBackpack maidBackpackType = maid.getMaidBackpackType();
        if (entity instanceof EntityMaid && (entityMaid = (EntityMaid)entity).getConfigManager().isShowBackpack() && maidBackpackType != BackpackManager.getEmptyBackpack()) {
            if (!geoModel.backpackBones().isEmpty()) {
                RenderUtils.prepMatrixForLocator(poseStack, geoModel.backpackBones());
            }
            poseStack.mulPose(Axis.ZP.rotationDegrees(180.0f));
            poseStack.translate(0.0, -1.0, 0.25);
            GunMaidRender.renderBackGun(poseStack, buffer, packedLight, heldItem, maid);
            return;
        }
        ItemRenderer renderer = Minecraft.getInstance().getItemRenderer();
        boolean bl = showInWaist = heldItem.is(SWarfareCompat.PISTOL) || item instanceof DispenserLaunchable;
        if (showInWaist && !geoModel.tacPistolBones().isEmpty()) {
            RenderUtils.prepMatrixForLocator(poseStack, geoModel.tacPistolBones());
            poseStack.translate(0.0, -0.125, 0.0);
            poseStack.scale(0.65f, 0.65f, 0.65f);
            poseStack.mulPose(Axis.YP.rotationDegrees(90.0f));
            poseStack.mulPose(Axis.ZP.rotationDegrees(-90.0f));
            renderer.renderStatic(heldItem, ItemDisplayContext.FIXED, packedLight, OverlayTexture.NO_OVERLAY, poseStack, buffer, entity.level(), entity.getId());
        }
        if (!showInWaist && !geoModel.tacRifleBones().isEmpty()) {
            RenderUtils.prepMatrixForLocator(poseStack, geoModel.tacRifleBones());
            poseStack.scale(0.65f, 0.65f, 0.65f);
            poseStack.mulPose(Axis.YP.rotationDegrees(-180.0f));
            renderer.renderStatic(heldItem, ItemDisplayContext.FIXED, packedLight, OverlayTexture.NO_OVERLAY, poseStack, buffer, entity.level(), entity.getId());
        }
    }
}

