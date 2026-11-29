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
        super(x, y, width, height, (Component)Component.empty(), MaidChatDistanceSlider.toSliderValueStatic(state.maidCanChatDistance));
        this.state = state;
        this.updateMessage();
    }

    private static double toSliderValueStatic(int distance) {
        int clamped = Mth.clamp((int)distance, (int)1, (int)80);
        return (double)(clamped - 1) / 79.0;
    }

    protected void updateMessage() {
        this.setMessage((Component)Component.literal((String)String.valueOf(this.getDistanceValue())));
    }

    protected void applyValue() {
        this.state.maidCanChatDistance = this.getDistanceValue();
        this.updateMessage();
    }

    public int getDistanceValue() {
        return (int)Math.round(1.0 + this.value * 79.0);
    }
}

