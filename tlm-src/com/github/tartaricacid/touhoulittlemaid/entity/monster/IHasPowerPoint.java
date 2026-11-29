/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.level.GameRules
 */
package com.github.tartaricacid.touhoulittlemaid.entity.monster;

import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityPowerPoint;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.GameRules;

public interface IHasPowerPoint {
    public int getPowerPoint();

    default public void dropPowerPoint(LivingEntity entity) {
        if (!entity.f_19853_.m_46469_().m_46207_(GameRules.f_46135_)) {
            return;
        }
        int dropTime = 20;
        if (entity.f_20919_ == dropTime && !entity.f_19853_.f_46443_) {
            int powerSplit;
            for (int totalPowerPoint = this.getPowerPoint(); totalPowerPoint > 0; totalPowerPoint -= powerSplit) {
                powerSplit = EntityPowerPoint.getPowerValue(totalPowerPoint);
                EntityPowerPoint powerPoint = new EntityPowerPoint(entity.f_19853_, entity.m_20185_(), entity.m_20186_(), entity.m_20189_(), powerSplit);
                entity.f_19853_.m_7967_((Entity)powerPoint);
            }
        }
    }
}

