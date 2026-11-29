/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.renderer.MultiBufferSource
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.world.entity.Mob
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.entity;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.api.ILittleMaid;
import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.capability.GeckoMaidEntityCapabilityProvider;
import com.github.tartaricacid.touhoulittlemaid.client.entity.GeckoMaidEntity;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.geckolayer.GeckoLayerMaidBackItem;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.geckolayer.GeckoLayerMaidBackpack;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.geckolayer.GeckoLayerMaidBanner;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.geckolayer.GeckoLayerMaidBipedHead;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.geckolayer.GeckoLayerMaidHeld;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.GeoLayerRenderer;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.GeoReplacedEntityRenderer;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.IGeoEntity;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.IGeoEntityRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.Mob;

public class GeckoEntityMaidRenderer<T extends Mob>
extends GeoReplacedEntityRenderer<T, GeckoMaidEntity<T>>
implements IGeoEntityRenderer<T> {
    public GeckoEntityMaidRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager);
        this.addLayer(new GeckoLayerMaidHeld(this, renderManager.getItemInHandRenderer()));
        this.addLayer(new GeckoLayerMaidBipedHead(this, renderManager.getModelSet()));
        this.addLayer(new GeckoLayerMaidBackpack(this));
        this.addLayer(new GeckoLayerMaidBackItem(this));
        this.addLayer(new GeckoLayerMaidBanner(this, renderManager.getModelSet()));
        this.addAdditionGeckoEntityMaidRenderer(renderManager);
    }

    @Override
    public void render(T entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        if (!entity.getCapability(GeckoMaidEntityCapabilityProvider.CAP).isPresent()) {
            return;
        }
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }

    @Override
    public GeckoMaidEntity<T> getAnimatableEntity(T entity) {
        return entity.getCapability(GeckoMaidEntityCapabilityProvider.CAP).map(e -> e).orElseGet(() -> new GeckoMaidEntity<Mob>((Mob)entity, IMaid.convert(entity)));
    }

    @Override
    public float getHeightScale(T entity) {
        return this.getAnimatableEntity(entity).getMaidInfo().getRenderEntityScale();
    }

    @Override
    public float getWidthScale(T entity) {
        return this.getAnimatableEntity(entity).getMaidInfo().getRenderEntityScale();
    }

    private void addAdditionGeckoEntityMaidRenderer(EntityRendererProvider.Context renderManager) {
        for (ILittleMaid littleMaid : TouhouLittleMaid.EXTENSIONS) {
            littleMaid.addAdditionGeckoMaidLayer(this, renderManager);
        }
    }

    @Override
    public IGeoEntity getGeoEntity(T entity) {
        return this.getAnimatableEntity(entity);
    }

    @Override
    public void addGeoLayerRenderer(GeoLayerRenderer<?, ?> geoLayerMaidRender2) {
        this.addLayer(geoLayerMaidRender2);
    }

    @Override
    public void geoRender(T entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
        this.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}

