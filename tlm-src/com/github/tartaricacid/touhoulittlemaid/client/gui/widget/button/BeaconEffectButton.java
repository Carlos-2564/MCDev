/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.StateSwitchingButton
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.renderer.texture.TextureAtlasSprite
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button;

import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.SetBeaconPotionMessage;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityMaidBeacon;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.StateSwitchingButton;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class BeaconEffectButton
extends StateSwitchingButton {
    private static final ResourceLocation BG = new ResourceLocation("touhou_little_maid", "textures/gui/maid_beacon.png");
    private final TextureAtlasSprite sprite;
    private final Component tooltips;
    private final int potionIndex;
    private final BlockPos pos;
    private final Consumer<Boolean> onClick;

    public BeaconEffectButton(TileEntityMaidBeacon.BeaconEffect effect, int xIn, int yIn, int potionIndex, TileEntityMaidBeacon beacon, Consumer<Boolean> onClick) {
        super(xIn, yIn, 22, 22, potionIndex == effect.ordinal());
        this.m_94624_(0, 111, 22, 22, BG);
        this.sprite = Minecraft.m_91087_().m_91306_().m_118732_(effect.getEffect());
        this.tooltips = effect.getEffect().m_19482_();
        this.potionIndex = effect.ordinal();
        this.pos = beacon.m_58899_();
        this.onClick = onClick;
    }

    public void m_5716_(double mouseX, double mouseY) {
        this.f_94609_ = !this.f_94609_;
        NetworkHandler.CHANNEL.sendToServer((Object)new SetBeaconPotionMessage(this.pos, this.f_94609_ ? this.potionIndex : -1));
        this.onClick.accept(this.f_94609_);
    }

    public void m_87963_(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        super.m_87963_(graphics, mouseX, mouseY, partialTicks);
        graphics.m_280159_(this.m_252754_() + 2, this.m_252907_() + 2, 0, 18, 18, this.sprite);
    }

    public void renderToolTip(GuiGraphics graphics, Screen screen, int pMouseX, int pMouseY) {
        if (this.f_93622_) {
            graphics.m_280557_(screen.getMinecraft().f_91062_, this.tooltips, pMouseX, pMouseY);
        }
    }
}

