/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.syncher.EntityDataSerializer
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.brain;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.syncher.EntityDataSerializer;

public enum MaidSchedule {
    DAY,
    NIGHT,
    ALL;

    public static final EntityDataSerializer<MaidSchedule> DATA;

    static {
        DATA = new EntityDataSerializer<MaidSchedule>(){

            public void write(FriendlyByteBuf buf, MaidSchedule value) {
                buf.writeEnum((Enum)value);
            }

            public MaidSchedule read(FriendlyByteBuf buf) {
                return (MaidSchedule)buf.readEnum(MaidSchedule.class);
            }

            public MaidSchedule copy(MaidSchedule value) {
                return value;
            }
        };
    }
}

