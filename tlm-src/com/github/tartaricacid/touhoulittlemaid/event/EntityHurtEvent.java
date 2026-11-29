/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.TamableAnimal
 *  net.minecraft.world.phys.EntityHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraftforge.event.entity.ProjectileImpactEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.registries.ForgeRegistries
 */
package com.github.tartaricacid.touhoulittlemaid.event;

import com.github.tartaricacid.touhoulittlemaid.config.subconfig.MaidConfig;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber
public final class EntityHurtEvent {
    @SubscribeEvent
    public static void onArrowImpact(ProjectileImpactEvent event) {
        Entity attacker = event.getProjectile().m_19749_();
        HitResult ray = event.getRayTraceResult();
        if (attacker instanceof TamableAnimal) {
            TamableAnimal thrower = (TamableAnimal)attacker;
            if (ray instanceof EntityHitResult) {
                ResourceLocation registryName;
                LivingEntity livingVictim;
                TamableAnimal tameable;
                EntityHitResult hitResult = (EntityHitResult)ray;
                Entity victim = hitResult.m_82443_();
                if (victim instanceof TamableAnimal && (tameable = (TamableAnimal)victim).m_21805_() != null && tameable.m_21805_().equals(thrower.m_21805_())) {
                    event.setCanceled(true);
                }
                if (victim instanceof LivingEntity && thrower.m_7307_((Entity)(livingVictim = (LivingEntity)victim))) {
                    event.setCanceled(true);
                }
                if ((registryName = ForgeRegistries.ENTITY_TYPES.getKey((Object)victim.m_6095_())) != null && ((List)MaidConfig.MAID_RANGED_ATTACK_IGNORE.get()).contains(registryName.toString())) {
                    event.setCanceled(true);
                }
            }
        }
    }
}

