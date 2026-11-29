/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.gui.Font
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent
 *  net.minecraft.core.NonNullList
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.items.IItemHandler
 */
package com.github.tartaricacid.touhoulittlemaid.client.tooltip;

import com.github.tartaricacid.touhoulittlemaid.inventory.tooltip.ItemContainerTooltip;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class ClientItemContainerTooltip
implements ClientTooltipComponent {
    private final NonNullList<ItemStack> items = NonNullList.create();
    @Nullable
    private MutableComponent emptyTip = null;

    public ClientItemContainerTooltip(ItemContainerTooltip containerTooltip) {
        IItemHandler handler = containerTooltip.handler();
        for (int i = 0; i < handler.getSlots(); ++i) {
            ItemStack stack = handler.getStackInSlot(i);
            if (stack.isEmpty()) continue;
            this.items.add((Object)stack);
        }
        if (this.items.isEmpty()) {
            this.emptyTip = Component.translatable((String)"tooltips.touhou_little_maid.item_container.empty");
        }
    }

    public int getHeight() {
        if (this.emptyTip != null) {
            return 10;
        }
        return 20;
    }

    public int getWidth(Font font) {
        if (this.emptyTip != null) {
            return font.width((FormattedText)this.emptyTip);
        }
        return this.items.size() * 20;
    }

    public void renderImage(Font font, int pX, int pY, GuiGraphics guiGraphics) {
        if (this.emptyTip != null) {
            guiGraphics.drawString(font, (Component)this.emptyTip, pX, pY, ChatFormatting.GRAY.getColor().intValue());
        } else {
            int i = 0;
            for (ItemStack stack : this.items) {
                int xOffset = pX + i * 20;
                guiGraphics.renderFakeItem(stack, xOffset, pY);
                guiGraphics.renderItemDecorations(font, stack, xOffset, pY);
                ++i;
            }
        }
    }
}

