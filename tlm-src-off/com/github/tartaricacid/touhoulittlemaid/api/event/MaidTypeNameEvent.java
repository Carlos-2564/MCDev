/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.network.chat.Component
 *  net.minecraftforge.eventbus.api.Event
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraftforge.eventbus.api.Event;

public class MaidTypeNameEvent
extends Event {
    private final EntityMaid maid;
    @Nullable
    private Component typeName = null;

    public MaidTypeNameEvent(EntityMaid maid) {
        this.maid = maid;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    @Nullable
    public Component getTypeName() {
        return this.typeName;
    }

    public void setTypeName(@Nullable Component typeName) {
        this.typeName = typeName;
    }
}

