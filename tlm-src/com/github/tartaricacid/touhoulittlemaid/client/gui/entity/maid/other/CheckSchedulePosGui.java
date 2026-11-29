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
        super((Component)Component.m_237113_((String)"Check Schedule Pos Screen"));
        this.parent = parent;
        this.tips = tips;
    }

    protected void m_7856_() {
        this.middleX = this.f_96543_ / 2;
        this.middleY = this.f_96544_ / 2;
        Button returnButton = Button.m_253074_((Component)Component.m_237115_((String)"button.touhou_little_maid.maid.return"), b -> this.getMinecraft().m_91152_(this.parent)).m_252794_(this.middleX - 100, this.middleY + 10).m_253046_(200, 20).m_253136_();
        this.m_142416_((GuiEventListener)returnButton);
    }

    public void m_88315_(GuiGraphics graphics, int mouseX, int mouseY, float partialTicks) {
        this.m_280273_(graphics);
        List split = this.f_96547_.m_92923_((FormattedText)this.tips, 300);
        int n = split.size();
        Objects.requireNonNull(this.f_96547_);
        int startY = this.middleY - 10 - n * (9 + 3);
        for (FormattedCharSequence text : split) {
            graphics.m_280364_(this.f_96547_, text, this.middleX, startY, 0xFFFFFF);
            Objects.requireNonNull(this.f_96547_);
            startY += 9 + 3;
        }
        super.m_88315_(graphics, mouseX, mouseY, partialTicks);
    }
}

