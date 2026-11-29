/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.NativeImage
 *  com.mojang.blaze3d.platform.TextureUtil
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.packs.resources.ResourceManager
 */
package com.github.tartaricacid.touhoulittlemaid.client.renderer.texture;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.client.renderer.texture.SizeTexture;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.systems.RenderSystem;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;

public class ZipPackTexture
extends SizeTexture {
    private final ResourceLocation texturePath;
    private final Path zipFilePath;
    private int width = 16;
    private int height = 16;

    public ZipPackTexture(String zipFilePath, ResourceLocation texturePath) {
        this.zipFilePath = Paths.get(zipFilePath, new String[0]);
        this.texturePath = texturePath;
    }

    @Override
    public boolean isExist() {
        boolean bl;
        ZipFile zipFile = new ZipFile(this.zipFilePath.toFile());
        try {
            ZipEntry entry = zipFile.getEntry(String.format("assets/%s/%s", this.texturePath.m_135827_(), this.texturePath.m_135815_()));
            bl = entry != null;
        }
        catch (Throwable throwable) {
            try {
                try {
                    zipFile.close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            catch (IOException e) {
                TouhouLittleMaid.LOGGER.error("Failed to inspect zip texture {}", (Object)this.texturePath, (Object)e);
                return false;
            }
        }
        zipFile.close();
        return bl;
    }

    public void m_6704_(ResourceManager manager) {
        if (!RenderSystem.isOnRenderThreadOrInit()) {
            RenderSystem.recordRenderCall(this::doLoad);
        } else {
            this.doLoad();
        }
    }

    private void doLoad() {
        try (ZipFile zipFile = new ZipFile(this.zipFilePath.toFile());){
            ZipEntry entry = zipFile.getEntry(String.format("assets/%s/%s", this.texturePath.m_135827_(), this.texturePath.m_135815_()));
            if (entry == null) {
                return;
            }
            try (InputStream stream = zipFile.getInputStream(entry);){
                NativeImage imageIn = NativeImage.m_85058_((InputStream)stream);
                this.width = imageIn.m_84982_();
                this.height = imageIn.m_85084_();
                TextureUtil.prepareImage((int)this.m_117963_(), (int)0, (int)this.width, (int)this.height);
                imageIn.m_85013_(0, 0, 0, 0, 0, this.width, this.height, false, false, false, true);
            }
            catch (IOException e) {
                TouhouLittleMaid.LOGGER.error("Failed to load zip texture {}", (Object)this.texturePath, (Object)e);
            }
        }
        catch (IOException e) {
            TouhouLittleMaid.LOGGER.error("Failed to open zip texture {}", (Object)this.texturePath, (Object)e);
        }
    }

    @Override
    public int getWidth() {
        return this.width;
    }

    @Override
    public int getHeight() {
        return this.height;
    }
}

