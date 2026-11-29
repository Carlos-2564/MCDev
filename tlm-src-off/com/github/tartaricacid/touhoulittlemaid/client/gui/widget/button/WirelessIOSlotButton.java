/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.StateSwitchingButton
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button;

import net.minecraft.client.gui.components.StateSwitchingButton;

public class WirelessIOSlotButton
extends StateSwitchingButton {
    private final int index;
    private final boolean[] config;

    public WirelessIOSlotButton(int index, int xIn, int yIn, int widthIn, int heightIn, boolean[] config) {
        super(xIn, yIn, widthIn, heightIn, config[index]);
        this.index = index;
        this.config = config;
    }

    public void onClick(double mouseX, double mouseY) {
        this.config[this.index] = this.isStateTriggered = !this.isStateTriggered;
    }
}

