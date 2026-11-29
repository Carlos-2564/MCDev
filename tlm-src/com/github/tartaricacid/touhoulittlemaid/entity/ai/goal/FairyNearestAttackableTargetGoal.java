/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.goal.Goal$Flag
 *  net.minecraft.world.entity.ai.goal.target.TargetGoal
 *  net.minecraft.world.entity.ai.targeting.TargetingConditions
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.goal;

import com.github.tartaricacid.touhoulittlemaid.datagen.tag.TagEntity;
import com.github.tartaricacid.touhoulittlemaid.entity.monster.EntityFairy;
import java.util.EnumSet;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

public class FairyNearestAttackableTargetGoal<T extends LivingEntity>
extends TargetGoal {
    private static final int DEFAULT_RANDOM_INTERVAL = 5;
    private final TargetingConditions targetConditions;
    @Nullable
    private LivingEntity target;

    public FairyNearestAttackableTargetGoal(EntityFairy fairy) {
        super((Mob)fairy, true, false);
        this.m_7021_(EnumSet.of(Goal.Flag.TARGET));
        this.targetConditions = TargetingConditions.m_148352_().m_26883_(this.m_7623_());
    }

    public boolean m_8036_() {
        if (this.f_26135_.m_217043_().m_188503_(5) != 0) {
            return false;
        }
        this.findTarget();
        return this.target != null;
    }

    private AABB getTargetSearchArea(double distance) {
        return this.f_26135_.m_20191_().m_82377_(distance, 4.0, distance);
    }

    private void findTarget() {
        Level level = this.f_26135_.f_19853_;
        AABB searchArea = this.getTargetSearchArea(this.m_7623_());
        List entities = level.m_6443_(LivingEntity.class, searchArea, e -> e.m_6095_().m_204039_(TagEntity.MAID_FAIRY_ATTACK_GOAL));
        this.target = level.m_45982_(entities, this.targetConditions, (LivingEntity)this.f_26135_, this.f_26135_.m_20185_(), this.f_26135_.m_20188_(), this.f_26135_.m_20189_());
    }

    public void m_8056_() {
        this.f_26135_.m_6710_(this.target);
        super.m_8056_();
    }
}

