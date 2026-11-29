/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.util.StringRepresentable
 */
package com.github.tartaricacid.touhoulittlemaid.entity.misc;

import com.mojang.serialization.Codec;
import java.util.Locale;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.StringRepresentable;

public enum MonsterType implements StringRepresentable
{
    FRIENDLY,
    NEUTRAL,
    HOSTILE;

    public static final Codec<MonsterType> CODEC;
    private final MutableComponent component = Component.translatable((String)("gui.touhou_little_maid.monster_type." + this.name().toLowerCase(Locale.ENGLISH)));

    public MonsterType getPrevious() {
        int index = this.ordinal() - 1;
        if (index < 0) {
            index = MonsterType.values().length - 1;
        }
        return MonsterType.values()[index % MonsterType.values().length];
    }

    public MonsterType getNext() {
        int ordinal = this.ordinal();
        int length = MonsterType.values().length;
        return MonsterType.values()[(ordinal + 1) % length];
    }

    public MutableComponent getComponent() {
        return this.component;
    }

    public String getSerializedName() {
        return this.name().toLowerCase(Locale.ENGLISH);
    }

    static {
        CODEC = StringRepresentable.fromEnum(MonsterType::values);
    }
}

