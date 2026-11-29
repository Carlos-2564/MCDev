/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.util.StringRepresentable
 */
package com.github.tartaricacid.touhoulittlemaid.block.properties;

import java.util.Locale;
import net.minecraft.util.StringRepresentable;

public enum PicnicMatPart implements StringRepresentable
{
    CENTER,
    SIDE;


    public String getSerializedName() {
        return this.name().toLowerCase(Locale.US);
    }

    public boolean isCenter() {
        return this == CENTER;
    }
}

