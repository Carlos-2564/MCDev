/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.network.chat.Component
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button;

import java.util.function.Consumer;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class ButtonWithId
extends Button {
    private final Consumer<Integer> onClick;
    private final int id;

    public ButtonWithId(int id, int x, int y, int width, int height, Component title, Consumer<Integer> onClick) {
        super(Button.builder((Component)title, b -> {}).pos(x, y).size(width, height));
        this.id = id;
        this.onClick = onClick;
    }

    public void onPress() {
        super.onPress();
        this.onClick.accept(this.id);
    }
}

