/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.vehicle.Boat
 *  net.minecraftforge.event.entity.EntityMountEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package com.github.tartaricacid.touhoulittlemaid.event.maid;

import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityChair;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntitySit;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraftforge.event.entity.EntityMountEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public final class MaidMountEvent {
    @SubscribeEvent
    public static void onMaidMount(EntityMountEvent event) {
        Entity entityMounting = event.getEntityMounting();
        Entity entityBeingMounted = event.getEntityBeingMounted();
        if (event.isMounting() && entityMounting instanceof EntityMaid) {
            EntityMaid maid = (EntityMaid)entityMounting;
            if (!(entityBeingMounted instanceof EntitySit)) {
                EntityChair chair;
                Boat boat;
                LivingEntity livingEntity;
                if (!maid.isRideable()) {
                    event.setCanceled(true);
                    return;
                }
                if (entityBeingMounted instanceof Boat && (livingEntity = (boat = (Boat)entityBeingMounted).getControllingPassenger()) instanceof EntityChair && (chair = (EntityChair)livingEntity).getPassengers().isEmpty()) {
                    event.setCanceled(true);
                }
            }
        }
    }
}

