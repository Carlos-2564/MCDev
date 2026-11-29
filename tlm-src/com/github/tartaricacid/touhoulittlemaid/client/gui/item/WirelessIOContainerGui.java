/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.ImageButton
 *  net.minecraft.client.gui.components.Tooltip
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.client.gui.screens.inventory.AbstractContainerScreen
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  org.anti_ad.mc.ipn.api.IPNIgnore
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.item;

import com.github.tartaricacid.touhoulittlemaid.client.gui.item.WirelessIOConfigSlotGui;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.WirelessIOButton;
import com.github.tartaricacid.touhoulittlemaid.inventory.container.other.WirelessIOContainer;
import com.github.tartaricacid.touhoulittlemaid.item.ItemWirelessIO;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.WirelessIOGuiMessage;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.anti_ad.mc.ipn.api.IPNIgnore;

@IPNIgnore
public class WirelessIOContainerGui
extends AbstractContainerScreen<WirelessIOContainer> {
    private static final ResourceLocation MAIN = new ResourceLocation("touhou_little_maid", "textures/gui/wireless_io.png");
    private boolean isMaidToChest;
    private boolean isBlacklist;

    public WirelessIOContainerGui(WirelessIOContainer container, Inventory inv, Component titleIn) {
        super((AbstractContainerMenu)container, inv, titleIn);
        this.isMaidToChest = ItemWirelessIO.isMaidToChest(container.getWirelessIO());
        this.isBlacklist = ItemWirelessIO.isBlacklist(container.getWirelessIO());
    }

    protected void m_7856_() {
        super.m_7856_();
        this.m_169413_();
        WirelessIOButton ioModeToggle = new WirelessIOButton(this.f_97735_ + 23, this.f_97736_ + 34, 18, 18, this.isMaidToChest, (x, y) -> {
            this.isMaidToChest = !this.isMaidToChest;
            NetworkHandler.CHANNEL.sendToServer((Object)new WirelessIOGuiMessage(this.isMaidToChest, this.isBlacklist));
        }, (m, x, y) -> m.m_280557_(this.f_96547_, (Component)Component.m_237115_((String)"gui.touhou_little_maid.wireless_io.io_mode"), x, y));
        ioModeToggle.m_94624_(194, 32, -18, 18, MAIN);
        WirelessIOButton filterModeToggle = new WirelessIOButton(this.f_97735_ + 136, this.f_97736_ + 26, 16, 16, this.isBlacklist, (x, y) -> {
            this.isBlacklist = !this.isBlacklist;
            NetworkHandler.CHANNEL.sendToServer((Object)new WirelessIOGuiMessage(this.isMaidToChest, this.isBlacklist));
        }, (m, x, y) -> m.m_280557_(this.f_96547_, (Component)Component.m_237115_((String)"gui.touhou_little_maid.wireless_io.filter_mode"), x, y));
        filterModeToggle.m_94624_(176, 0, 16, 16, MAIN);
        ImageButton configButton = new ImageButton(this.f_97735_ + 136, this.f_97736_ + 44, 16, 16, 208, 0, 16, MAIN, 256, 256, buttons -> this.getMinecraft().m_91152_((Screen)new WirelessIOConfigSlotGui(((WirelessIOContainer)this.f_97732_).getWirelessIO())));
        configButton.m_257544_(Tooltip.m_257550_((Component)Component.m_237115_((String)"gui.touhou_little_maid.wireless_io.config_slot")));
        this.m_142416_((GuiEventListener)filterModeToggle);
        this.m_142416_((GuiEventListener)configButton);
        this.m_142416_((GuiEventListener)ioModeToggle);
    }

    public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        super.m_88315_(graphics, mouseX, mouseY, partialTicks);
        this.m_280072_(graphics, mouseX, mouseY);
    }

    protected void m_7286_(GuiGraphics graphics, float partialTicks, int x, int y) {
        this.m_280273_(graphics);
        RenderSystem.setShader(GameRenderer::m_172817_);
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)MAIN);
        graphics.m_280218_(MAIN, this.f_97735_, this.f_97736_, 0, 0, this.f_97726_, this.f_97727_);
        if (this.isBlacklist) {
            graphics.m_280218_(MAIN, this.f_97735_ + 61, this.f_97736_ + 15, 0, 166, 54, 55);
        }
    }

    protected void m_280003_(GuiGraphics graphics, int x, int y) {
    }
}

