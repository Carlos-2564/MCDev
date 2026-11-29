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
        super(Button.m_253074_((Component)Component.m_237119_(), (Button.OnPress)pOnPress).m_252794_(pX, pY).m_253046_(pWidth, pHeight));
        this.direction = direction;
    }

    public Direction getDirection() {
        return this.direction;
    }

    public void m_5691_() {
        this.direction = Direction.m_122407_((int)((this.direction.m_122416_() + 1) % 4));
        this.f_93717_.m_93750_((Button)this);
    }

    public Component m_6035_() {
        switch (this.direction) {
            case EAST: {
                return Component.m_237115_((String)"gui.touhou_little_maid.model_switcher.direction.east");
            }
            case WEST: {
                return Component.m_237115_((String)"gui.touhou_little_maid.model_switcher.direction.west");
            }
            case SOUTH: {
                return Component.m_237115_((String)"gui.touhou_little_maid.model_switcher.direction.south");
            }
        }
        return Component.m_237115_((String)"gui.touhou_little_maid.model_switcher.direction.north");
    }
}

