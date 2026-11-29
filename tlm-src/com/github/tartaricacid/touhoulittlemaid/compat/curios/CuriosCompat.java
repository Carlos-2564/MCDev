/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.MenuScreens
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.world.MenuProvider
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.common.MinecraftForge
 */
package com.github.tartaricacid.touhoulittlemaid.compat.curios;

import com.github.tartaricacid.touhoulittlemaid.compat.curios.CuriosEvent;
import com.github.tartaricacid.touhoulittlemaid.compat.curios.client.CuriosContainerScreen;
import com.github.tartaricacid.touhoulittlemaid.compat.curios.menu.CuriosContainer;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.MaidConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.world.MenuProvider;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.MinecraftForge;

public class CuriosCompat {
    private static boolean IS_LOADED = false;

    public static void init() {
        IS_LOADED = true;
        MinecraftForge.EVENT_BUS.register((Object)new CuriosEvent());
    }

    public static boolean isLoaded() {
        return IS_LOADED;
    }

    public static boolean isLoadedOrEnable() {
        return CuriosCompat.isLoaded() && (Boolean)MaidConfig.ENABLE_MAID_CURIOS.get() != false;
    }

    public static MenuProvider create(EntityMaid maid) {
        if (CuriosCompat.isLoadedOrEnable()) {
            return CuriosContainer.create(maid);
        }
        return maid.getMaidBackpackType().getGuiProvider(maid.m_19879_());
    }

    @OnlyIn(value=Dist.CLIENT)
    public static void registerScreen() {
        MenuScreens.m_96206_(CuriosContainer.TYPE, CuriosContainerScreen::new);
    }

    @OnlyIn(value=Dist.CLIENT)
    public static void clientUpdatePage(int page) {
        if (CuriosCompat.isLoadedOrEnable()) {
            Minecraft mc = Minecraft.m_91087_();
            Screen screen = mc.f_91080_;
            if (screen instanceof CuriosContainerScreen) {
                CuriosContainerScreen screen2 = (CuriosContainerScreen)screen;
                screen2.updatePage(page);
            }
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    public static void clientResetPage() {
        if (CuriosCompat.isLoadedOrEnable()) {
            Minecraft mc = Minecraft.m_91087_();
            Screen screen = mc.f_91080_;
            if (screen instanceof CuriosContainerScreen) {
                CuriosContainerScreen screen2 = (CuriosContainerScreen)screen;
                screen2.updatePage(screen2.getPage());
            }
        }
    }
}

