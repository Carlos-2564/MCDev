/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.NativeImage
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.renderer.texture.AbstractTexture
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.apache.commons.lang3.time.StopWatch
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.cache;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.texture.CacheIconTexture;
import com.github.tartaricacid.touhoulittlemaid.client.resource.pojo.IModelInfo;
import com.github.tartaricacid.touhoulittlemaid.util.EntityCacheUtil;
import com.github.tartaricacid.touhoulittlemaid.util.IconCache;
import com.mojang.blaze3d.platform.NativeImage;
import java.util.Queue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.apache.commons.lang3.time.StopWatch;

@OnlyIn(value=Dist.CLIENT)
public class CacheScreen<T extends LivingEntity, E extends IModelInfo>
extends Screen {
    protected final Screen parent;
    protected final EntityType<T> entityType;
    protected final Queue<E> modelInfos;
    protected final EntityRender<T, E> entityRender;
    protected final int totalCount;
    protected final StopWatch stopWatch;

    public CacheScreen(Screen parent, EntityType<T> entityType, Queue<E> modelInfos, EntityRender<T, E> entityRender) {
        super((Component)Component.m_237113_((String)"Cache Screen"));
        this.parent = parent;
        this.entityType = entityType;
        this.modelInfos = modelInfos;
        this.entityRender = entityRender;
        this.totalCount = modelInfos.size();
        this.stopWatch = StopWatch.createStarted();
    }

    private void drawEntity(GuiGraphics graphics, int posX, int posY, E modelInfo, int scaleModified) {
        LivingEntity entity;
        ClientLevel world = this.getMinecraft().f_91073_;
        if (world == null) {
            return;
        }
        try {
            entity = (LivingEntity)EntityCacheUtil.ENTITY_CACHE.get(this.entityType, () -> this.lambda$drawEntity$0((Level)world));
        }
        catch (ClassCastException | ExecutionException e) {
            e.fillInStackTrace();
            return;
        }
        this.entityRender.render(graphics, posX, posY, modelInfo, scaleModified, entity);
    }

    public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.m_280273_(graphics);
        super.m_88315_(graphics, mouseX, mouseY, partialTick);
        if (this.modelInfos.isEmpty()) {
            this.stopWatch.stop();
            double timeCost = (double)this.stopWatch.getTime(TimeUnit.MILLISECONDS) / 1000.0;
            TouhouLittleMaid.LOGGER.info("Cache icon time: {} seconds", (Object)timeCost);
            Minecraft.m_91087_().m_91152_(this.parent);
            return;
        }
        graphics.m_280168_().m_85836_();
        for (int i = 0; i < 5; ++i) {
            if (this.modelInfos.isEmpty()) {
                return;
            }
            graphics.m_280168_().m_252880_(0.0f, 0.0f, 200.0f);
            this.doCacheIcon(graphics);
        }
        graphics.m_280168_().m_85849_();
        int finishSize = this.totalCount - this.modelInfos.size();
        graphics.m_280653_(this.f_96547_, (Component)Component.m_237110_((String)"gui.touhou_little_maid.cache_screen.progress", (Object[])new Object[]{finishSize, this.totalCount}), this.f_96543_ / 2, this.f_96544_ - 42, 0xFFFFFF);
        graphics.m_280653_(this.f_96547_, (Component)Component.m_237115_((String)"gui.touhou_little_maid.cache_screen.desc"), this.f_96543_ / 2, this.f_96544_ - 30, 0xFFFFFF);
    }

    protected void doCacheIcon(GuiGraphics graphics) {
        IModelInfo modelInfo = (IModelInfo)this.modelInfos.poll();
        if (modelInfo != null) {
            double guiScale = Minecraft.m_91087_().m_91268_().m_85449_();
            int scaleModified = (int)Math.ceil(256.0 / guiScale);
            graphics.m_280509_(0, 0, scaleModified, scaleModified + 2, -16711936);
            this.drawEntity(graphics, 0, 0, modelInfo, scaleModified);
            NativeImage nativeImage = IconCache.exportImageFromScreenshot(256, -16711936);
            ResourceLocation modelId = modelInfo.getModelId();
            CacheIconTexture cacheIconTexture = new CacheIconTexture(modelId, nativeImage);
            Minecraft.m_91087_().f_90987_.m_118495_(modelInfo.getCacheIconId(), (AbstractTexture)cacheIconTexture);
        }
    }

    private /* synthetic */ Entity lambda$drawEntity$0(Level world) throws Exception {
        return this.entityType.m_20615_(world);
    }

    public static interface EntityRender<T extends LivingEntity, E extends IModelInfo> {
        public void render(GuiGraphics var1, int var2, int var3, E var4, int var5, T var6);
    }
}

