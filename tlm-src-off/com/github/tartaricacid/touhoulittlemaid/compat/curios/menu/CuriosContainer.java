/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.NonNullList
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.MenuProvider
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.common.extensions.IForgeMenuType
 *  net.minecraftforge.common.util.LazyOptional
 *  top.theillusivec4.curios.api.CuriosApi
 *  top.theillusivec4.curios.api.type.capability.ICuriosItemHandler
 *  top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler
 *  top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler
 */
package com.github.tartaricacid.touhoulittlemaid.compat.curios.menu;

import com.github.tartaricacid.touhoulittlemaid.api.backpack.ITriggerSlotChange;
import com.github.tartaricacid.touhoulittlemaid.compat.curios.menu.MaidCurioSlot;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.inventory.container.MaidMainContainer;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.CuriosS2CUpdateMessage;
import java.util.Map;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.common.util.LazyOptional;
import top.theillusivec4.curios.api.CuriosApi;
import top.theillusivec4.curios.api.type.capability.ICuriosItemHandler;
import top.theillusivec4.curios.api.type.inventory.ICurioStacksHandler;
import top.theillusivec4.curios.api.type.inventory.IDynamicStackHandler;

public class CuriosContainer
extends MaidMainContainer {
    public static final MenuType<CuriosContainer> TYPE = IForgeMenuType.create((windowId, inv, data) -> new CuriosContainer(windowId, inv, data.readInt()));
    private static final int PREV = 0;
    private static final int NEXT = 1;
    private static final int SLOTS_PER_PAGE = 36;
    private final LazyOptional<ICuriosItemHandler> curiosHandler;
    private int maxPages;
    private int page;

    public CuriosContainer(int id, Inventory inventory, int entityId) {
        super(TYPE, id, inventory, entityId);
        this.curiosHandler = CuriosApi.getCuriosInventory((LivingEntity)this.maid);
        int curiosSlotsCount = this.curiosHandler.map(ICuriosItemHandler::getVisibleSlots).orElse(0);
        this.maxPages = (curiosSlotsCount - 1) / 36;
        this.page = Math.min(this.page, this.maxPages);
        if (this.maid != null) {
            this.curiosHandler.ifPresent(this::addCuriosSlotsForPage);
        }
    }

    public static MenuProvider create(final EntityMaid maid) {
        return new MenuProvider(){

            public Component getDisplayName() {
                return Component.literal((String)"Maid Curios Container");
            }

            public AbstractContainerMenu createMenu(int index, Inventory inventory, Player player) {
                int entityId = maid.getId();
                return new CuriosContainer(index, inventory, entityId);
            }
        };
    }

    public boolean clickMenuButton(Player player, int id) {
        if (player instanceof ServerPlayer) {
            if (id == 0 && this.page > 0) {
                this.updatePage(this.page - 1, player);
                return true;
            }
            if (id == 1 && this.page < this.maxPages) {
                this.updatePage(this.page + 1, player);
                return true;
            }
        }
        return true;
    }

    public void updatePage(int page, Player player) {
        int curiosSlotsCount = this.curiosHandler.map(ICuriosItemHandler::getVisibleSlots).orElse(0);
        this.maxPages = (curiosSlotsCount - 1) / 36;
        this.page = Math.min(page, this.maxPages);
        this.curiosHandler.ifPresent(handler -> {
            this.slots.clear();
            this.lastSlots.clear();
            this.remoteSlots.clear();
            this.addPlayerInv(player.getInventory());
            this.addMaidArmorInv();
            this.addMaidHandInv();
            this.addCuriosSlotsForPage((ICuriosItemHandler)handler);
        });
        if (player instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer)player;
            NetworkHandler.sendToClientPlayer(new CuriosS2CUpdateMessage(this.page), (Player)serverPlayer);
        }
    }

    public void resetPage(Player player) {
        this.updatePage(this.page, player);
    }

    @Override
    protected void addMainDefaultInv() {
    }

    @Override
    protected void addBackpackInv(Inventory inventory) {
    }

    public void setItem(int slotId, int pStateId, ItemStack pStack) {
        if (slotId < this.slots.size()) {
            super.setItem(slotId, pStateId, pStack);
        }
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack stack1 = ItemStack.EMPTY;
        Slot slot = (Slot)this.slots.get(index);
        if (slot.hasItem()) {
            int baubleSlots;
            ItemStack stack2 = slot.getItem();
            stack1 = stack2.copy();
            if (index < 36 ? !this.moveItemStackTo(stack2, baubleSlots = 42, this.slots.size(), false) && !this.moveItemStackTo(stack2, 36, baubleSlots, false) : !this.moveItemStackTo(stack2, 0, 36, true)) {
                return ItemStack.EMPTY;
            }
            if (stack2.isEmpty()) {
                slot.setByPlayer(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
            if (stack2.getCount() == stack1.getCount()) {
                return ItemStack.EMPTY;
            }
            slot.onTake(player, stack2);
            if (slot instanceof ITriggerSlotChange) {
                ITriggerSlotChange slotChange = (ITriggerSlotChange)slot;
                slotChange.onShiftTakeoff(player, stack1);
            }
            if (36 <= index && index < 40) {
                EquipmentSlot equipmentSlot = SLOT_IDS[index - 36];
                this.maid.setLastArmorItem(equipmentSlot, stack1);
            }
            if (40 <= index && index < 42) {
                int slotIndex = index - 36 - 4;
                EquipmentSlot equipmentSlot = slotIndex == 0 ? EquipmentSlot.MAINHAND : EquipmentSlot.OFFHAND;
                this.maid.setLastHandItem(equipmentSlot, stack1);
            }
        }
        return stack1;
    }

    private void addCuriosSlotsForPage(ICuriosItemHandler curios) {
        int total = 0;
        int start = this.page * 36;
        int end = start + 36;
        for (Map.Entry entry : curios.getCurios().entrySet()) {
            ICurioStacksHandler handler = (ICurioStacksHandler)entry.getValue();
            if (!handler.isVisible()) continue;
            IDynamicStackHandler stacks = handler.getStacks();
            int maxIndex = stacks.getSlots();
            if (total + maxIndex <= start) {
                total += maxIndex;
                continue;
            }
            if (total >= end) {
                return;
            }
            String identifier = (String)entry.getKey();
            for (int i = 0; i < maxIndex && total < end; ++i, ++total) {
                if (total < start) continue;
                int displayIndex = total - start;
                int x = 143 + displayIndex % 6 * 18;
                int y = 37 + displayIndex / 6 * 18;
                this.addSlot((Slot)new MaidCurioSlot(this.maid, stacks, i, identifier, x, y, (NonNullList<Boolean>)handler.getRenders(), false));
            }
        }
    }
}

