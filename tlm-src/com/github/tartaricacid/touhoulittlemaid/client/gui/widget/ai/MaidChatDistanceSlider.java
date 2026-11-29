/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.AbstractSliderButton
 *  net.minecraft.network.chat.Component
 *  net.minecraft.util.Mth
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.ai;

import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.ai.settings.AIChatSettingsHubScreen;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

public class MaidChatDistanceSlider
extends AbstractSliderButton {
    private final AIChatSettingsHubScreen.SharedState state;

    public MaidChatDistanceSlider(int x, int y, int width, int height, AIChatSettingsHubScreen.SharedState state) {
        super(x, y, width, height, (Component)Component.m_237119_(), MaidChatDistanceSlider.toSliderValueStatic(state.maidCanChatDistance));
        this.state = state;
        this.m_5695_();
    }

    private static double toSliderValueStatic(int distance) {
        int clamped = Mth.m_14045_((int)distance, (int)1, (int)80);
        return (double)(clamped - 1) / 79.0;
    }

    protected void m_5695_() {
        this.m_93666_((Component)Component.m_237113_((String)String.valueOf(this.getDistanceValue())));
    }

    protected void m_5697_() {
        this.state.maidCanChatDistance = this.getDistanceValue();
        this.m_5695_();
    }

    public int getDistanceValue() {
        return (int)Math.round(1.0 + this.f_93577_ * 79.0);
    }
}

