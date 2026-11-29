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
    private final NonNullList<ItemStack> items = NonNullList.m_122779_();
    @Nullable
    private MutableComponent emptyTip = null;

    public ClientItemContainerTooltip(ItemContainerTooltip containerTooltip) {
        IItemHandler handler = containerTooltip.handler();
        for (int i = 0; i < handler.getSlots(); ++i) {
            ItemStack stack = handler.getStackInSlot(i);
            if (stack.m_41619_()) continue;
            this.items.add((Object)stack);
        }
        if (this.items.isEmpty()) {
            this.emptyTip = Component.m_237115_((String)"tooltips.touhou_little_maid.item_container.empty");
        }
    }

    public int m_142103_() {
        if (this.emptyTip != null) {
            return 10;
        }
        return 20;
    }

    public int m_142069_(Font font) {
        if (this.emptyTip != null) {
            return font.m_92852_((FormattedText)this.emptyTip);
        }
        return this.items.size() * 20;
    }

    public void m_183452_(Font font, int pX, int pY, GuiGraphics guiGraphics) {
        if (this.emptyTip != null) {
            guiGraphics.m_280430_(font, (Component)this.emptyTip, pX, pY, ChatFormatting.GRAY.m_126665_().intValue());
        } else {
            int i = 0;
            for (ItemStack stack : this.items) {
                int xOffset = pX + i * 20;
                guiGraphics.m_280203_(stack, xOffset, pY);
                guiGraphics.m_280370_(font, stack, xOffset, pY);
                ++i;
            }
        }
    }
}

