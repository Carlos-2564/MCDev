/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.world.Container
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.inventory.Slot
 */
package com.github.tartaricacid.touhoulittlemaid.inventory.container;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import javax.annotation.Nullable;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;

public abstract class AbstractMaidContainer
extends AbstractContainerMenu {
    protected final EntityMaid maid;

    public AbstractMaidContainer(@Nullable MenuType<?> type, int id, Inventory inventory, int entityId) {
        super(type, id);
        this.maid = (EntityMaid)inventory.f_35978_.f_19853_.m_6815_(entityId);
        if (this.maid != null) {
            this.addPlayerInv(inventory);
            this.maid.guiOpening = true;
        }
    }

    protected void addPlayerInv(Inventory playerInventory) {
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.m_38897_(new Slot((Container)playerInventory, col + row * 9 + 9, 88 + col * 18, 174 + row * 18));
            }
        }
        for (int col = 0; col < 9; ++col) {
            this.m_38897_(new Slot((Container)playerInventory, col, 88 + col * 18, 232));
        }
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public void m_6877_(Player playerIn) {
        super.m_6877_(playerIn);
        if (this.maid != null) {
            this.maid.guiOpening = false;
        }
    }

    public boolean m_6875_(Player playerIn) {
        if (this.maid == null) {
            return false;
        }
        if (!this.maid.m_21830_((LivingEntity)playerIn)) {
            return false;
        }
        if (!this.maid.m_6084_() || this.maid.m_5803_()) {
            return false;
        }
        return playerIn.canReach((Entity)this.maid, 3.0);
    }
}

