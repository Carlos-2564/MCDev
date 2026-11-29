/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.GuiGraphics
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.events.GuiEventListener
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.FormattedText
 *  net.minecraft.util.FormattedCharSequence
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.other;

import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.AbstractMaidContainerGui;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.util.FormattedCharSequence;

public class CheckSchedulePosGui
extends Screen {
    private final AbstractMaidContainerGui<?> parent;
    private final Component tips;
    private int middleX;
    private int middleY;

    public CheckSchedulePosGui(AbstractMaidContainerGui<?> parent, Component tips) {
        super((Component)Component.literal((String)"Check Schedule Pos Screen"));
        this.parent = parent;
        this.tips = tips;
    }

    protected void init() {
        this.middleX = this.width / 2;
        this.middleY = this.height / 2;
        Button returnButton = Button.builder((Component)Component.translatable((String)"button.touhou_little_maid.maid.return"), b -> this.getMinecraft().setScreen(this.parent)).pos(this.middleX - 100, this.middleY + 10).size(200, 20).build();
        this.addRenderableWidget((GuiEventListener)returnButton);
    }

    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        this.renderBackground(graphics);
        List split = this.font.split((FormattedText)this.tips, 300);
        int n = split.size();
        Objects.requireNonNull(this.font);
        int startY = this.middleY - 10 - n * (9 + 3);
        for (FormattedCharSequence text : split) {
            graphics.drawCenteredString(this.font, text, this.middleX, startY, 0xFFFFFF);
            Objects.requireNonNull(this.font);
            startY += 9 + 3;
        }
        super.render(graphics, mouseX, mouseY, partialTicks);
    }
}

