/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.MenuProvider
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.inventory.Slot
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.common.extensions.IForgeMenuType
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.SlotItemHandler
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.inventory.container.backpack;

import com.github.tartaricacid.touhoulittlemaid.api.backpack.ITriggerSlotChange;
import com.github.tartaricacid.touhoulittlemaid.api.bauble.IMaidBauble;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidBaubleChangeEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.inventory.container.MaidMainContainer;
import com.github.tartaricacid.touhoulittlemaid.item.bauble.BaubleManager;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.SyncBaubleMessage;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;
import org.jetbrains.annotations.Nullable;

public class BaubleContainer
extends MaidMainContainer {
    public static final MenuType<BaubleContainer> TYPE = IForgeMenuType.create((windowId, inv, data) -> new BaubleContainer(windowId, inv, data.readInt()));

    public BaubleContainer(int id, Inventory inventory, int entityId) {
        super(TYPE, id, inventory, entityId);
    }

    public static MenuProvider create(final EntityMaid maid) {
        return new MenuProvider(){

            public Component getDisplayName() {
                return Component.literal((String)"Maid Bauble Container");
            }

            public AbstractContainerMenu createMenu(int index, Inventory inventory, Player player) {
                int entityId = maid.getId();
                return new BaubleContainer(index, inventory, entityId);
            }
        };
    }

    @Override
    protected void addMainDefaultInv() {
    }

    @Override
    protected void addBackpackInv(Inventory inventory) {
        int level = this.maid.getFavorabilityManager().getLevel();
        int maxSize = this.maid.getMaidBauble().getSlots();
        for (int y = 0; !(y >= 6 || level <= 1 && y >= 2 || level == 2 && y >= 4); ++y) {
            for (int x = 0; x < 5; ++x) {
                int index = x + y * 5;
                if (index >= maxSize) {
                    return;
                }
                this.addSlot((Slot)new BaubleSlot(this.maid, index, 152 + 18 * x, 45 + 18 * y));
            }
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

    public static class BaubleSlot
    extends SlotItemHandler
    implements ITriggerSlotChange {
        private final EntityMaid maid;

        public BaubleSlot(EntityMaid maid, int index, int xPosition, int yPosition) {
            super((IItemHandler)maid.getMaidBauble(), index, xPosition, yPosition);
            this.maid = maid;
        }

        @Override
        public void onShiftTakeoff(@Nullable Player player, ItemStack stack) {
            if (this.maid.level.isClientSide || stack.isEmpty()) {
                return;
            }
            IMaidBauble bauble = BaubleManager.getBauble(stack);
            if (bauble == null) {
                return;
            }
            bauble.onTakeOff(this.maid, stack);
            MinecraftForge.EVENT_BUS.post((Event)new MaidBaubleChangeEvent.TakeOff(this.maid, stack));
            if (bauble.syncClient(this.maid, stack)) {
                SyncBaubleMessage msg = SyncBaubleMessage.partialDel(this.maid.getId(), this.getContainerSlot());
                NetworkHandler.sendToTrackingEntity(msg, (Entity)this.maid);
            }
        }

        public void onTake(Player player, ItemStack stack) {
            super.onTake(player, stack);
            this.onShiftTakeoff(player, stack);
        }

        public void setByPlayer(ItemStack stack) {
            super.setByPlayer(stack);
            if (this.maid.level.isClientSide || stack.isEmpty()) {
                return;
            }
            IMaidBauble bauble = BaubleManager.getBauble(stack);
            if (bauble == null) {
                return;
            }
            bauble.onPutOn(this.maid, stack);
            MinecraftForge.EVENT_BUS.post((Event)new MaidBaubleChangeEvent.PutOn(this.maid, stack));
            if (bauble.syncClient(this.maid, stack)) {
                SyncBaubleMessage msg = SyncBaubleMessage.partialSync(this.maid.getId(), this.getContainerSlot(), stack);
                NetworkHandler.sendToTrackingEntity(msg, (Entity)this.maid);
            }
        }
    }
}

