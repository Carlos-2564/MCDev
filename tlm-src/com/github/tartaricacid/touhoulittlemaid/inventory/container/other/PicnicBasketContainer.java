/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.ClickType
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.common.extensions.IForgeMenuType
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.ItemStackHandler
 *  net.minecraftforge.items.SlotItemHandler
 *  org.jetbrains.annotations.NotNull
 */
package com.github.tartaricacid.touhoulittlemaid.inventory.container.other;

import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.item.ItemPicnicBasket;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.SlotItemHandler;
import org.jetbrains.annotations.NotNull;

public class PicnicBasketContainer
extends AbstractContainerMenu {
    public static final MenuType<PicnicBasketContainer> TYPE = IForgeMenuType.create((windowId, inv, data) -> new PicnicBasketContainer(windowId, inv, data.m_130267_()));
    private final ItemStack picnicBasket;
    private final ItemStackHandler container;

    public PicnicBasketContainer(int id, Inventory inventory, ItemStack picnicBasket) {
        super(TYPE, id);
        int i;
        this.picnicBasket = picnicBasket;
        this.container = ItemPicnicBasket.getContainer(picnicBasket);
        for (i = 0; i < 9; ++i) {
            this.m_38897_((Slot)new SlotItemHandler((IItemHandler)this.container, i, 8 + i * 18, 18){

                public boolean m_5857_(@NotNull ItemStack stack) {
                    return stack.m_41614_();
                }
            });
        }
        for (i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.m_38897_(new Slot((Container)inventory, j + i * 9 + 9, 8 + j * 18, 49 + i * 18));
            }
        }
        for (i = 0; i < 9; ++i) {
            this.m_38897_(new Slot((Container)inventory, i, 8 + i * 18, 107));
        }
    }

    public void m_150399_(int slotId, int button, ClickType clickTypeIn, Player player) {
        if (slotId == 36 + player.m_150109_().f_35977_) {
            return;
        }
        if (clickTypeIn == ClickType.SWAP) {
            return;
        }
        super.m_150399_(slotId, button, clickTypeIn, player);
        ItemPicnicBasket.setContainer(this.picnicBasket, this.container);
    }

    public ItemStack m_7648_(Player player, int index) {
        ItemStack output = ItemStack.f_41583_;
        Slot slot = (Slot)this.f_38839_.get(index);
        if (slot != null && slot.m_6657_()) {
            ItemStack stack = slot.m_7993_();
            output = stack.m_41777_();
            if (index < 9 ? !this.m_38903_(stack, 9, this.f_38839_.size(), true) : !this.m_38903_(stack, 0, 9, false)) {
                return ItemStack.f_41583_;
            }
            if (stack.m_41619_()) {
                slot.m_269060_(ItemStack.f_41583_);
            } else {
                slot.m_6654_();
            }
        }
        return output;
    }

    public boolean m_6875_(Player player) {
        return player.m_21205_().m_41720_() == InitItems.PICNIC_BASKET.get();
    }
}

