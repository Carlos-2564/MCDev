/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.event.entity.living.LivingEvent
 *  net.minecraftforge.eventbus.api.Cancelable
 *  org.jetbrains.annotations.ApiStatus$AvailableSince
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.Cancelable;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.AvailableSince(value="1.4.0")
public abstract class MaidHurtTarget
extends LivingEvent {
    private final EntityMaid maid;
    private final Entity target;

    public MaidHurtTarget(EntityMaid maid, Entity target) {
        super((LivingEntity)maid);
        this.maid = maid;
        this.target = target;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public Entity getTarget() {
        return this.target;
    }

    public static class Post
    extends MaidHurtTarget {
        private final boolean isHurt;

        public Post(EntityMaid maid, Entity target, boolean isHurt) {
            super(maid, target);
            this.isHurt = isHurt;
        }

        public boolean isHurt() {
            return this.isHurt;
        }
    }

    @Cancelable
    public static class Pre
    extends MaidHurtTarget {
        public Pre(EntityMaid maid, Entity target) {
            super(maid, target);
        }
    }
}

