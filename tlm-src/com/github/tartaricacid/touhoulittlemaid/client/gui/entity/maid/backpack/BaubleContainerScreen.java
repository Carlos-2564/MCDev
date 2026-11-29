/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.player.Inventory
 *  org.anti_ad.mc.ipn.api.IPNButton
 *  org.anti_ad.mc.ipn.api.IPNGuiHint
 *  org.anti_ad.mc.ipn.api.IPNGuiHints
 *  org.anti_ad.mc.ipn.api.IPNPlayerSideOnly
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.backpack;

import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.AbstractMaidContainerGui;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.backpack.IBackpackContainerScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.BaubleButton;
import com.github.tartaricacid.touhoulittlemaid.compat.curios.CuriosCompat;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.inventory.container.backpack.BaubleContainer;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.OpenMaidGuiMessage;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import org.anti_ad.mc.ipn.api.IPNButton;
import org.anti_ad.mc.ipn.api.IPNGuiHint;
import org.anti_ad.mc.ipn.api.IPNGuiHints;
import org.anti_ad.mc.ipn.api.IPNPlayerSideOnly;

@IPNPlayerSideOnly
@IPNGuiHints(value={@IPNGuiHint(button=IPNButton.SORT, horizontalOffset=-36, bottom=-12), @IPNGuiHint(button=IPNButton.SORT_COLUMNS, horizontalOffset=-24, bottom=-24), @IPNGuiHint(button=IPNButton.SORT_ROWS, horizontalOffset=-12, bottom=-36), @IPNGuiHint(button=IPNButton.SHOW_EDITOR, horizontalOffset=-5), @IPNGuiHint(button=IPNButton.SETTINGS, horizontalOffset=-5)})
public class BaubleContainerScreen
extends AbstractMaidContainerGui<BaubleContainer>
implements IBackpackContainerScreen {
    private static final ResourceLocation BAUBLE_BG = new ResourceLocation("touhou_little_maid", "textures/gui/maid_gui_bauble.png");
    private final EntityMaid maid;
    private final int favorabilityLevel;

    public BaubleContainerScreen(BaubleContainer container, Inventory inv, Component titleIn) {
        super(container, inv, titleIn);
        this.f_97727_ = 256;
        this.f_97726_ = 256;
        this.maid = ((BaubleContainer)this.f_97732_).getMaid();
        this.favorabilityLevel = this.maid.getFavorabilityManager().getLevel();
    }

    @Override
    protected void initAdditionWidgets() {
        BaubleButton baubleButton = new BaubleButton(this.f_97735_, this.f_97736_, true, btn -> {
            OpenMaidGuiMessage message = new OpenMaidGuiMessage(this.maid.m_19879_(), 0);
            NetworkHandler.CHANNEL.sendToServer((Object)message);
        });
        this.m_142416_((GuiEventListener)baubleButton);
        if (CuriosCompat.isLoadedOrEnable()) {
            this.m_142416_((GuiEventListener)this.getCuriosButton(this.maid, this.f_97735_, this.f_97736_));
        }
    }

    @Override
    protected void m_7286_(GuiGraphics graphics, float partialTicks, int x, int y) {
        super.m_7286_(graphics, partialTicks, x, y);
        RenderSystem.setShader(GameRenderer::m_172817_);
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)BAUBLE_BG);
        graphics.m_280218_(BAUBLE_BG, this.f_97735_ + 85, this.f_97736_ + 36, 0, 0, 165, 128);
        if (this.favorabilityLevel < 2) {
            graphics.m_280509_(this.f_97735_ + 152, this.f_97736_ + 81, this.f_97735_ + 240, this.f_97736_ + 115, -1440603614);
            graphics.m_280218_(BAUBLE_BG, this.f_97735_ + 190, this.f_97736_ + 92, 165, 0, 11, 11);
        }
        if (this.favorabilityLevel < 3) {
            graphics.m_280509_(this.f_97735_ + 152, this.f_97736_ + 117, this.f_97735_ + 240, this.f_97736_ + 151, -1440603614);
            graphics.m_280218_(BAUBLE_BG, this.f_97735_ + 190, this.f_97736_ + 127, 165, 0, 11, 11);
        }
    }

    @Override
    protected void renderAdditionTransTooltip(GuiGraphics graphics, int x, int y) {
        if (this.favorabilityLevel < 2 && this.f_97735_ + 152 <= x && x < this.f_97735_ + 240 && this.f_97736_ + 81 <= y && y < this.f_97736_ + 115) {
            graphics.m_280557_(this.f_96547_, (Component)Component.m_237110_((String)"gui.touhou_little_maid.bauble_button.need_favorability_level", (Object[])new Object[]{2}), x, y);
        }
        if (this.favorabilityLevel < 3 && this.f_97735_ + 152 <= x && x < this.f_97735_ + 240 && this.f_97736_ + 117 <= y && y < this.f_97736_ + 151) {
            graphics.m_280557_(this.f_96547_, (Component)Component.m_237110_((String)"gui.touhou_little_maid.bauble_button.need_favorability_level", (Object[])new Object[]{3}), x, y);
        }
    }
}

