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
import com.github.tartaricacid.touhoulittlemaid.inventory.container.backpack.EmptyBackpackContainer;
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
public class EmptyBackpackContainerScreen
extends AbstractMaidContainerGui<EmptyBackpackContainer>
implements IBackpackContainerScreen {
    private static final ResourceLocation BACKPACK = new ResourceLocation("touhou_little_maid", "textures/gui/maid_gui_backpack.png");
    private final EntityMaid maid;

    public EmptyBackpackContainerScreen(EmptyBackpackContainer container, Inventory inv, Component titleIn) {
        super(container, inv, titleIn);
        this.f_97727_ = 256;
        this.f_97726_ = 256;
        this.maid = ((EmptyBackpackContainer)this.f_97732_).getMaid();
    }

    @Override
    protected void initAdditionWidgets() {
        BaubleButton button = this.getBaubleButton(this.maid, this.f_97735_, this.f_97736_);
        this.m_142416_((GuiEventListener)button);
        if (CuriosCompat.isLoadedOrEnable()) {
            this.m_142416_((GuiEventListener)this.getCuriosButton(this.maid, this.f_97735_, this.f_97736_));
        }
    }

    @Override
    protected void m_7286_(GuiGraphics graphics, float partialTicks, int x, int y) {
        super.m_7286_(graphics, partialTicks, x, y);
        RenderSystem.setShader(GameRenderer::m_172817_);
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)BACKPACK);
        graphics.m_280218_(BACKPACK, this.f_97735_ + 85, this.f_97736_ + 36, 0, 0, 165, 128);
        graphics.m_280509_(this.f_97735_ + 142, this.f_97736_ + 58, this.f_97735_ + 250, this.f_97736_ + 76, -1440603614);
        graphics.m_280218_(BACKPACK, this.f_97735_ + 190, this.f_97736_ + 62, 165, 0, 11, 11);
        graphics.m_280509_(this.f_97735_ + 142, this.f_97736_ + 81, this.f_97735_ + 250, this.f_97736_ + 117, -1440603614);
        graphics.m_280218_(BACKPACK, this.f_97735_ + 190, this.f_97736_ + 92, 165, 0, 11, 11);
        graphics.m_280509_(this.f_97735_ + 142, this.f_97736_ + 122, this.f_97735_ + 250, this.f_97736_ + 158, -1440603614);
        graphics.m_280218_(BACKPACK, this.f_97735_ + 190, this.f_97736_ + 133, 165, 0, 11, 11);
    }
}

