/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.inventory.Slot
 *  net.minecraftforge.common.extensions.IForgeMenuType
 */
package com.github.tartaricacid.touhoulittlemaid.inventory.container.backpack;

import com.github.tartaricacid.touhoulittlemaid.inventory.container.MaidMainContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraftforge.common.extensions.IForgeMenuType;

public class BigBackpackContainer
extends MaidMainContainer {
    public static final MenuType<BigBackpackContainer> TYPE = IForgeMenuType.create((windowId, inv, data) -> new BigBackpackContainer(windowId, inv, data.readInt()));

    public BigBackpackContainer(int id, Inventory inventory, int entityId) {
        super(TYPE, id, inventory, entityId);
    }

    @Override
    protected void addBackpackInv(Inventory inventory) {
        int i;
        for (i = 0; i < 6; ++i) {
            this.m_38897_((Slot)new MaidMainContainer.BackpackSlot(this.maid, 6 + i, 143 + 18 * i, 59));
        }
        for (i = 0; i < 6; ++i) {
            this.m_38897_((Slot)new MaidMainContainer.BackpackSlot(this.maid, 12 + i, 143 + 18 * i, 82));
        }
        for (i = 0; i < 6; ++i) {
            this.m_38897_((Slot)new MaidMainContainer.BackpackSlot(this.maid, 18 + i, 143 + 18 * i, 100));
        }
        for (i = 0; i < 6; ++i) {
            this.m_38897_((Slot)new MaidMainContainer.BackpackSlot(this.maid, 24 + i, 143 + 18 * i, 123));
        }
        for (i = 0; i < 6; ++i) {
            this.m_38897_((Slot)new MaidMainContainer.BackpackSlot(this.maid, 30 + i, 143 + 18 * i, 141));
        }
    }
}

