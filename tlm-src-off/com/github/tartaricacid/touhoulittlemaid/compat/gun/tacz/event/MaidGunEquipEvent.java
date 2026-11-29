/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.tacz.guns.api.entity.IGunOperator
 *  com.tacz.guns.api.item.IGun
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 */
package com.github.tartaricacid.touhoulittlemaid.compat.gun.tacz.event;

import com.github.tartaricacid.touhoulittlemaid.api.event.MaidEquipEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.tacz.guns.api.entity.IGunOperator;
import com.tacz.guns.api.item.IGun;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class MaidGunEquipEvent {
    @SubscribeEvent
    public void onMaidEquip(MaidEquipEvent event) {
        EntityMaid maid = event.getMaid();
        if (IGun.mainhandHoldGun((LivingEntity)maid)) {
            IGunOperator operator = IGunOperator.fromLivingEntity((LivingEntity)maid);
            operator.draw(() -> ((EntityMaid)maid).getMainHandItem());
        }
    }
}

