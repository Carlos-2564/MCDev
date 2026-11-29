/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.renderer.blockentity.BlockEntityRenderers
 *  net.minecraft.client.renderer.entity.EntityRenderers
 *  net.minecraft.client.renderer.entity.ThrownItemRenderer
 *  net.minecraft.world.entity.EntityType
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.client.event.EntityRenderersEvent$RegisterLayerDefinitions
 *  net.minecraftforge.client.event.EntityRenderersEvent$RegisterRenderers
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber$Bus
 */
package com.github.tartaricacid.touhoulittlemaid.client.init;

import com.github.tartaricacid.touhoulittlemaid.client.model.DebugFloorModel;
import com.github.tartaricacid.touhoulittlemaid.client.model.NewEntityFairyModel;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityBoxRender;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityBroomRender;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityChairRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityDanmakuRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityExtinguishingAgentRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityFairyRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityMaidRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityMarisaYukkuriSlimeRender;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityPowerPointRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntitySitRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityTombstoneRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.EntityYukkuriSlimeRender;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.MaidFishingHookRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.entity.ReplaceExperienceOrbRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.PicnicMatRender;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.TileEntityAltarRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.TileEntityBookshelfRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.TileEntityCChessRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.TileEntityComputerRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.TileEntityGarageKitRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.TileEntityGomokuRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.TileEntityKeyboardRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.TileEntityMaidBedRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.TileEntityShrineRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.TileEntitySnackCabinetRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.TileEntityStatueRenderer;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.tileentity.TileEntityWChessRenderer;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityBox;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityBroom;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityChair;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityExtinguishingAgent;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityPowerPoint;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntitySit;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityTombstone;
import com.github.tartaricacid.touhoulittlemaid.entity.monster.EntityFairy;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.projectile.EntityDanmaku;
import com.github.tartaricacid.touhoulittlemaid.entity.projectile.EntityThrowPowerPoint;
import com.github.tartaricacid.touhoulittlemaid.entity.projectile.MaidFishingHook;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityAltar;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityBookshelf;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityCChess;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityComputer;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityGarageKit;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityGomoku;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityKeyboard;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityMaidBed;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityPicnicMat;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityShrine;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntitySnackCabinet;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityStatue;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityWChess;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value={Dist.CLIENT}, bus=Mod.EventBusSubscriber.Bus.MOD)
public final class InitEntitiesRender {
    @SubscribeEvent
    public static void onEntityRenderers(EntityRenderersEvent.RegisterRenderers evt) {
        EntityRenderers.m_174036_(EntityMaid.TYPE, EntityMaidRenderer::new);
        EntityRenderers.m_174036_(EntityChair.TYPE, EntityChairRenderer::new);
        EntityRenderers.m_174036_(EntityFairy.TYPE, EntityFairyRenderer::new);
        EntityRenderers.m_174036_(EntityDanmaku.TYPE, EntityDanmakuRenderer::new);
        EntityRenderers.m_174036_(EntityPowerPoint.TYPE, EntityPowerPointRenderer::new);
        EntityRenderers.m_174036_(EntityExtinguishingAgent.TYPE, EntityExtinguishingAgentRenderer::new);
        EntityRenderers.m_174036_(EntityBox.TYPE, EntityBoxRender::new);
        EntityRenderers.m_174036_(EntityThrowPowerPoint.TYPE, ThrownItemRenderer::new);
        EntityRenderers.m_174036_(EntityTombstone.TYPE, EntityTombstoneRenderer::new);
        EntityRenderers.m_174036_(EntitySit.TYPE, EntitySitRenderer::new);
        EntityRenderers.m_174036_(EntityBroom.TYPE, EntityBroomRender::new);
        EntityRenderers.m_174036_(MaidFishingHook.TYPE, MaidFishingHookRenderer::new);
        EntityRenderers.m_174036_((EntityType)EntityType.f_20526_, EntityYukkuriSlimeRender::new);
        EntityRenderers.m_174036_((EntityType)EntityType.f_20468_, EntityMarisaYukkuriSlimeRender::new);
        EntityRenderers.m_174036_((EntityType)EntityType.f_20570_, ReplaceExperienceOrbRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntityAltar.TYPE, TileEntityAltarRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntityStatue.TYPE, TileEntityStatueRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntityGarageKit.TYPE, TileEntityGarageKitRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntityGomoku.TYPE, TileEntityGomokuRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntityCChess.TYPE, TileEntityCChessRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntityWChess.TYPE, TileEntityWChessRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntityKeyboard.TYPE, TileEntityKeyboardRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntityBookshelf.TYPE, TileEntityBookshelfRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntityComputer.TYPE, TileEntityComputerRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntityShrine.TYPE, TileEntityShrineRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntityShrine.TYPE, TileEntityShrineRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntityPicnicMat.TYPE, PicnicMatRender::new);
        BlockEntityRenderers.m_173590_(TileEntityMaidBed.TYPE, TileEntityMaidBedRenderer::new);
        BlockEntityRenderers.m_173590_(TileEntitySnackCabinet.TYPE, TileEntitySnackCabinetRenderer::new);
    }

    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(DebugFloorModel.LAYER, DebugFloorModel::createBodyLayer);
        event.registerLayerDefinition(NewEntityFairyModel.LAYER, NewEntityFairyModel::createBodyLayer);
    }
}

