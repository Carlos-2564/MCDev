/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.ai.goal.Goal
 *  net.minecraft.world.entity.ai.goal.Goal$Flag
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.pathfinder.Path
 *  net.minecraft.world.phys.Vec3
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.goal;

import com.github.tartaricacid.touhoulittlemaid.entity.monster.EntityFairy;
import java.util.EnumSet;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;

public class FairyAttackGoal
extends Goal {
    private static final int MAX_WITH_IN_RANGE_TIME = 20;
    private final EntityFairy entityFairy;
    private final double minDistance;
    private final double speedIn;
    private Path path;
    private int withInRangeTime;

    public FairyAttackGoal(EntityFairy entityFairy, double minDistance, double speedIn) {
        this.entityFairy = entityFairy;
        this.minDistance = minDistance;
        this.speedIn = speedIn;
        this.m_7021_(EnumSet.of(Goal.Flag.TARGET));
    }

    public boolean m_8036_() {
        LivingEntity target = this.entityFairy.m_5448_();
        if (target == null || !target.m_6084_()) {
            return false;
        }
        this.path = this.entityFairy.m_21573_().m_6570_((Entity)target, 0);
        return this.path != null;
    }

    public void m_8056_() {
        this.entityFairy.m_21573_().m_26536_(this.path, this.speedIn);
    }

    public void m_8037_() {
        LivingEntity target = this.entityFairy.m_5448_();
        if (target == null || !target.m_6084_()) {
            return;
        }
        this.entityFairy.m_21563_().m_24960_((Entity)target, 30.0f, 30.0f);
        double distance = this.entityFairy.m_20270_((Entity)target);
        if (this.entityFairy.m_21574_().m_148306_((Entity)target) && distance >= this.minDistance) {
            this.entityFairy.m_21573_().m_5624_((Entity)target, this.speedIn);
            this.withInRangeTime = 0;
        } else if (distance < this.minDistance) {
            this.entityFairy.m_21573_().m_26573_();
            ++this.withInRangeTime;
            Vec3 motion = this.entityFairy.m_20184_();
            this.entityFairy.m_20334_(motion.f_82479_, 0.0, motion.f_82481_);
            this.entityFairy.m_20242_(true);
            if (this.withInRangeTime > 20) {
                float percent = (float)(distance / this.minDistance);
                this.entityFairy.m_6504_(target, 1.0f - percent);
                this.withInRangeTime = 0;
            }
        } else {
            this.withInRangeTime = 0;
        }
    }

    public boolean m_8045_() {
        LivingEntity target = this.entityFairy.m_5448_();
        if (target == null || !target.m_6084_()) {
            return false;
        }
        boolean isPlayerAndCanNotBeAttacked = target instanceof Player && (target.m_5833_() || ((Player)target).m_7500_());
        return !isPlayerAndCanNotBeAttacked;
    }

    public void m_8041_() {
        boolean isPlayerAndCanNotBeAttacked;
        LivingEntity target = this.entityFairy.m_5448_();
        boolean bl = isPlayerAndCanNotBeAttacked = target instanceof Player && (target.m_5833_() || ((Player)target).m_7500_());
        if (isPlayerAndCanNotBeAttacked) {
            this.entityFairy.m_6710_(null);
        }
        this.entityFairy.m_21573_().m_26573_();
        this.withInRangeTime = 0;
    }
}

