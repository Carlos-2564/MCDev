/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.inventory.PlayerEnderChestContainer
 *  net.minecraft.world.inventory.Slot
 *  net.minecraftforge.common.extensions.IForgeMenuType
 */
package com.github.tartaricacid.touhoulittlemaid.inventory.container.backpack;

import com.github.tartaricacid.touhoulittlemaid.inventory.container.MaidMainContainer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.PlayerEnderChestContainer;
import net.minecraft.world.inventory.Slot;
import net.minecraftforge.common.extensions.IForgeMenuType;

public class EnderChestBackpackContainer
extends MaidMainContainer {
    public static final MenuType<EnderChestBackpackContainer> TYPE = IForgeMenuType.create((windowId, inv, data) -> new EnderChestBackpackContainer(windowId, inv, data.readInt()));

    public EnderChestBackpackContainer(int id, Inventory inventory, int entityId) {
        super(TYPE, id, inventory, entityId);
    }

    @Override
    protected void addBackpackInv(Inventory inventory) {
        int i;
        PlayerEnderChestContainer enderChestContainer = inventory.player.getEnderChestInventory();
        for (i = 0; i < 6; ++i) {
            this.addSlot(new Slot((Container)enderChestContainer, i, 143 + 18 * i, 61));
        }
        for (int j = 0; j < 3; ++j) {
            for (int i2 = 0; i2 < 5; ++i2) {
                this.addSlot(new Slot((Container)enderChestContainer, 6 + 5 * j + i2, 161 + 18 * i2, 79 + j * 18));
            }
        }
        for (i = 0; i < 6; ++i) {
            this.addSlot(new Slot((Container)enderChestContainer, 21 + i, 143 + 18 * i, 133));
        }
    }
}

