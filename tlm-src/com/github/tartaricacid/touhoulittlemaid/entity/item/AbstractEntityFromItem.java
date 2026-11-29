/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nonnull
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.HumanoidArm
 *  net.minecraft.world.entity.LightningBolt
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.GameRules
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.gameevent.GameEvent
 *  net.minecraft.world.phys.HitResult
 */
package com.github.tartaricacid.touhoulittlemaid.entity.item;

import java.util.Collections;
import javax.annotation.Nonnull;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.HitResult;

public abstract class AbstractEntityFromItem
extends LivingEntity {
    public AbstractEntityFromItem(EntityType<? extends LivingEntity> type, Level worldIn) {
        super(type, worldIn);
    }

    protected abstract boolean canKillEntity(Player var1);

    protected abstract SoundEvent getHitSound();

    protected abstract Item getWithItem();

    protected abstract ItemStack getKilledStack();

    public boolean m_6469_(@Nonnull DamageSource source, float amount) {
        if (!this.m_9236_().f_46443_ && !this.f_20890_ && this.m_6084_()) {
            if (this.m_6673_(source)) {
                return false;
            }
            if (source.m_7640_() instanceof Player) {
                return this.applyHitEntityLogic((Player)source.m_7640_());
            }
        }
        return false;
    }

    private boolean applyHitEntityLogic(Player player) {
        if (player.m_6144_()) {
            this.m_20153_();
            this.m_5496_(this.getHitSound(), 1.0f, 1.0f);
            if (player.m_7500_() || this.canKillEntity(player)) {
                this.killEntity();
            }
        }
        return true;
    }

    private void killEntity() {
        this.m_146870_();
        if (this.m_9236_().m_46469_().m_46207_(GameRules.f_46137_)) {
            ItemStack itemstack = this.getKilledStack();
            if (this.m_8077_()) {
                itemstack.m_41714_(this.m_7770_());
            }
            this.m_5552_(itemstack, 0.0f);
            this.dropExtraItems();
        }
    }

    protected void dropExtraItems() {
    }

    public void m_7334_(Entity entityIn) {
    }

    protected void m_7324_(Entity entity) {
    }

    public boolean m_6094_() {
        return false;
    }

    public void m_6074_() {
        this.m_142687_(Entity.RemovalReason.KILLED);
        this.m_146850_(GameEvent.f_223707_);
    }

    public boolean m_7313_(Entity entity) {
        return entity instanceof Player && !this.f_19853_.m_7966_((Player)entity, this.m_20183_());
    }

    public void m_8038_(ServerLevel pLevel, LightningBolt pLightning) {
    }

    public boolean m_20152_() {
        return false;
    }

    public boolean m_5801_() {
        return false;
    }

    public void m_147240_(double strength, double ratioX, double ratioZ) {
    }

    @Nonnull
    public ItemStack getPickedResult(HitResult target) {
        return this.getKilledStack();
    }

    public boolean m_5789_() {
        return false;
    }

    public Iterable<ItemStack> m_6168_() {
        return Collections.emptyList();
    }

    public ItemStack m_6844_(EquipmentSlot slotIn) {
        return ItemStack.f_41583_;
    }

    public void m_8061_(EquipmentSlot slotIn, ItemStack stack) {
    }

    public HumanoidArm m_5737_() {
        return HumanoidArm.LEFT;
    }
}

