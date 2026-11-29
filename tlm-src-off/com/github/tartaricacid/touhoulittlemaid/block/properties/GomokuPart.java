/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.util.StringRepresentable
 */
package com.github.tartaricacid.touhoulittlemaid.block.properties;

import javax.annotation.Nullable;
import net.minecraft.util.StringRepresentable;

public enum GomokuPart implements StringRepresentable
{
    LEFT_UP("left_up", -1, -1),
    UP("up", 0, -1),
    RIGHT_UP("right_up", 1, -1),
    LEFT_CENTER("left_center", -1, 0),
    CENTER("center", 0, 0),
    RIGHT_CENTER("right_center", 1, 0),
    LEFT_DOWN("left_down", -1, 1),
    DOWN("down", 0, 1),
    RIGHT_DOWN("right_down", 1, 1);

    private final String name;
    private final int posX;
    private final int posY;

    private GomokuPart(String name, int posX, int posY) {
        this.name = name;
        this.posX = posX;
        this.posY = posY;
    }

    public int getPosX() {
        return this.posX;
    }

    public int getPosY() {
        return this.posY;
    }

    public String toString() {
        return String.format("%s[%d, %d]", this.getSerializedName(), this.posX, this.posY);
    }

    public String getSerializedName() {
        return this.name;
    }

    public boolean isCenter() {
        return this == CENTER;
    }

    @Nullable
    public static GomokuPart getPartByPos(int x, int y) {
        for (GomokuPart part : GomokuPart.values()) {
            if (part.getPosX() != x || part.getPosY() != y) continue;
            return part;
        }
        return null;
    }
}

