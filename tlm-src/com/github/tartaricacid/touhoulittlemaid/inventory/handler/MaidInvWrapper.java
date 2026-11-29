/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.items.IItemHandlerModifiable
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 */
package com.github.tartaricacid.touhoulittlemaid.inventory.handler;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;

public class MaidInvWrapper
extends CombinedInvWrapper {
    private final EntityMaid maid;

    public MaidInvWrapper(EntityMaid maid, IItemHandlerModifiable ... itemHandler) {
        super(itemHandler);
        this.maid = maid;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }
}

