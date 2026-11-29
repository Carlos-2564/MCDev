/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.eventbus.api.Cancelable
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.items.IItemHandler
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraftforge.eventbus.api.Cancelable;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.items.IItemHandler;

@Cancelable
public abstract class MaidWirelessIOEvent
extends Event {
    private final EntityMaid maid;
    private final IItemHandler maidInv;
    private final IItemHandler chestInv;
    private final IItemHandler filterInv;
    private final boolean isBlacklist;
    private final boolean[] slotConfig;

    public MaidWirelessIOEvent(EntityMaid maid, IItemHandler maidInv, IItemHandler chestInv, IItemHandler filterInv, boolean isBlacklist, boolean[] slotConfig) {
        this.maid = maid;
        this.maidInv = maidInv;
        this.chestInv = chestInv;
        this.filterInv = filterInv;
        this.isBlacklist = isBlacklist;
        this.slotConfig = slotConfig;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public IItemHandler getMaidInv() {
        return this.maidInv;
    }

    public IItemHandler getChestInv() {
        return this.chestInv;
    }

    public IItemHandler getFilterInv() {
        return this.filterInv;
    }

    public boolean isBlacklist() {
        return this.isBlacklist;
    }

    public boolean[] getSlotConfig() {
        return this.slotConfig;
    }

    public static class ChestToMaid
    extends MaidWirelessIOEvent {
        public ChestToMaid(EntityMaid maid, IItemHandler maidInv, IItemHandler chestInv, IItemHandler filterInv, boolean isBlacklist, boolean[] slotConfig) {
            super(maid, maidInv, chestInv, filterInv, isBlacklist, slotConfig);
        }
    }

    public static class MaidToChest
    extends MaidWirelessIOEvent {
        public MaidToChest(EntityMaid maid, IItemHandler maidInv, IItemHandler chestInv, IItemHandler filterInv, boolean isBlacklist, boolean[] slotConfig) {
            super(maid, maidInv, chestInv, filterInv, isBlacklist, slotConfig);
        }
    }
}

