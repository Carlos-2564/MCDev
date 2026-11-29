/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.ImageButton
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.multiplayer.MultiPlayerGameMode
 *  net.minecraft.client.player.LocalPlayer
 *  net.minecraft.client.renderer.GameRenderer
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.Slot
 *  org.anti_ad.mc.ipn.api.IPNButton
 *  org.anti_ad.mc.ipn.api.IPNGuiHint
 *  org.anti_ad.mc.ipn.api.IPNGuiHints
 *  org.anti_ad.mc.ipn.api.IPNPlayerSideOnly
 *  top.theillusivec4.curios.api.CuriosApi
 *  top.theillusivec4.curios.api.type.capability.ICuriosItemHandler
 */
package com.github.tartaricacid.touhoulittlemaid.compat.curios.client;

import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.AbstractMaidContainerGui;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.backpack.IBackpackContainerScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.BaubleButton;
import com.github.tartaricacid.touhoulittlemaid.compat.curios.client.CuriosButton;
import com.github.tartaricacid.touhoulittlemaid.compat.curios.menu.CuriosContainer;
import com.github.tartaricacid.touhoulittlemaid.compat.curios.menu.MaidCurioSlot;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.OpenMaidGuiMessage;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ImageButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import org.anti_ad.mc.ipn.api.IPNButton;
import org.anti_ad.mc.ipn.api.IPNGuiHint;
import org.anti_ad.mc.ipn.api.IPNGuiHints;
import org.anti_ad.mc.ipn.api.IPNPlayerSideOnly;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.capability.ICuriosItemHandler;

@IPNPlayerSideOnly
@IPNGuiHints(value={@IPNGuiHint(button=IPNButton.SORT, horizontalOffset=-36, bottom=-12), @IPNGuiHint(button=IPNButton.SORT_COLUMNS, horizontalOffset=-24, bottom=-24), @IPNGuiHint(button=IPNButton.SORT_ROWS, horizontalOffset=-12, bottom=-36), @IPNGuiHint(button=IPNButton.SHOW_EDITOR, horizontalOffset=-5), @IPNGuiHint(button=IPNButton.SETTINGS, horizontalOffset=-5)})
public class CuriosContainerScreen
extends AbstractMaidContainerGui<CuriosContainer>
implements IBackpackContainerScreen {
    private static final ResourceLocation CURIOS_BG = new ResourceLocation("touhou_little_maid", "textures/gui/maid_gui_curios.png");
    private static final int PREV = 0;
    private static final int NEXT = 1;
    private final EntityMaid maid;
    private int maxPages;
    private int maxSlots;
    private int page;
    private int slotCount;

    public CuriosContainerScreen(CuriosContainer container, Inventory inv, Component titleIn) {
        super(container, inv, titleIn);
        this.imageHeight = 256;
        this.imageWidth = 256;
        this.maid = ((CuriosContainer)this.menu).getMaid();
        this.maxSlots = CuriosApi.getCuriosInventory((LivingEntity)this.maid).map(ICuriosItemHandler::getVisibleSlots).orElse(0);
        this.maxPages = (this.maxSlots - 1) / 36;
        this.page = Math.min(this.page, this.maxPages);
        this.slotCount = Math.min(this.maxSlots - this.page * 36, 36);
    }

    public void updatePage(int page) {
        this.maxSlots = CuriosApi.getCuriosInventory((LivingEntity)this.maid).map(ICuriosItemHandler::getVisibleSlots).orElse(0);
        this.maxPages = (this.maxSlots - 1) / 36;
        this.page = Math.min(page, this.maxPages);
        this.slotCount = Math.min(this.maxSlots - this.page * 36, 36);
        ((CuriosContainer)this.getMenu()).updatePage(page, (Player)this.getMinecraft().player);
        this.init();
    }

    @Override
    protected void initAdditionWidgets() {
        BaubleButton button = this.getBaubleButton(this.maid, this.leftPos, this.topPos);
        this.addRenderableWidget((GuiEventListener)button);
        CuriosButton curiosButton = new CuriosButton(this.leftPos, this.topPos, true, btn -> {
            OpenMaidGuiMessage message = new OpenMaidGuiMessage(this.maid.getId(), 0);
            NetworkHandler.CHANNEL.sendToServer((Object)message);
        });
        this.addRenderableWidget((GuiEventListener)curiosButton);
        if (this.maxPages > 0) {
            ImageButton prevButton = new ImageButton(this.leftPos + 168, this.topPos + 147, 11, 12, 166, 0, 12, CURIOS_BG, b -> {
                MultiPlayerGameMode gameMode = this.getMinecraft().gameMode;
                if (gameMode != null && this.page > 0) {
                    gameMode.handleInventoryButtonClick(((CuriosContainer)this.menu).containerId, 0);
                }
            });
            ImageButton nextButton = new ImageButton(this.leftPos + 214, this.topPos + 147, 11, 12, 177, 0, 12, CURIOS_BG, b -> {
                MultiPlayerGameMode gameMode = this.getMinecraft().gameMode;
                if (gameMode != null && this.page < this.maxPages) {
                    gameMode.handleInventoryButtonClick(((CuriosContainer)this.menu).containerId, 1);
                }
            });
            this.addRenderableWidget((GuiEventListener)prevButton);
            this.addRenderableWidget((GuiEventListener)nextButton);
        }
    }

    @Override
    protected void renderAddition(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        if (this.maxPages > 0) {
            MutableComponent page = Component.literal((String)"%d/%d".formatted(this.page + 1, this.maxPages + 1));
            int width = this.font.width((FormattedText)page);
            graphics.drawString(this.font, (Component)page, this.leftPos + 197 - width / 2, this.topPos + 150, 0x555555, false);
        } else {
            MutableComponent name = Component.translatable((String)"curios.name");
            int width = this.font.width((FormattedText)name);
            graphics.drawString(this.font, (Component)name, this.leftPos + 197 - width / 2, this.topPos + 150, 0x555555, false);
        }
    }

    @Override
    protected void renderAdditionTransTooltip(GuiGraphics graphics, int x, int y) {
        Slot slot;
        LocalPlayer clientPlayer = Minecraft.getInstance().player;
        if (clientPlayer != null && clientPlayer.inventoryMenu.getCarried().isEmpty() && this.getSlotUnderMouse() != null && (slot = this.getSlotUnderMouse()) instanceof MaidCurioSlot) {
            MaidCurioSlot slotCurio = (MaidCurioSlot)slot;
            if (!slot.hasItem()) {
                MutableComponent name = Component.literal((String)slotCurio.getSlotName());
                graphics.renderTooltip(this.font, (Component)name, x, y);
            }
        }
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTicks, int x, int y) {
        super.renderBg(graphics, partialTicks, x, y);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.setShaderTexture((int)0, (ResourceLocation)CURIOS_BG);
        graphics.blit(CURIOS_BG, this.leftPos + 85, this.topPos + 36, 0, 0, 57, 58);
        if (this.slotCount > 0) {
            int rows = (this.slotCount - 1) / 6;
            int width = (this.slotCount - 1) % 6 * 18 + 18;
            if (rows > 0) {
                int height = rows * 18;
                graphics.blit(CURIOS_BG, this.leftPos + 142, this.topPos + 36, 57, 0, 108, height);
                graphics.blit(CURIOS_BG, this.leftPos + 142, this.topPos + 36 + height, 57, height, width, 18);
            } else {
                graphics.blit(CURIOS_BG, this.leftPos + 142, this.topPos + 36, 57, 0, width, 18);
            }
        }
    }

    public int getPage() {
        return this.page;
    }
}

