/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.core.Direction
 *  net.minecraft.network.chat.Component
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button;

import net.minecraft.client.gui.components.Button;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;

public class DirectButton
extends Button {
    private Direction direction = Direction.SOUTH;

    public DirectButton(int pX, int pY, int pWidth, int pHeight, Direction direction, Button.OnPress pOnPress) {
        super(Button.builder((Component)Component.empty(), (Button.OnPress)pOnPress).pos(pX, pY).size(pWidth, pHeight));
        this.direction = direction;
    }

    public Direction getDirection() {
        return this.direction;
    }

    public void onPress() {
        this.direction = Direction.from2DDataValue((int)((this.direction.get2DDataValue() + 1) % 4));
        this.onPress.onPress((Button)this);
    }

    public Component getMessage() {
        switch (this.direction) {
            case EAST: {
                return Component.translatable((String)"gui.touhou_little_maid.model_switcher.direction.east");
            }
            case WEST: {
                return Component.translatable((String)"gui.touhou_little_maid.model_switcher.direction.west");
            }
            case SOUTH: {
                return Component.translatable((String)"gui.touhou_little_maid.model_switcher.direction.south");
            }
        }
        return Component.translatable((String)"gui.touhou_little_maid.model_switcher.direction.north");
    }
}

