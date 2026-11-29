/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  mods.flammpfeil.slashblade.capability.slashblade.CapabilitySlashBlade
 *  mods.flammpfeil.slashblade.item.ItemSlashBlade
 *  mods.flammpfeil.slashblade.util.AttackManager
 *  mods.flammpfeil.slashblade.util.KnockBacks
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.fml.ModList
 */
package com.github.tartaricacid.touhoulittlemaid.compat.slashblade;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.task.TaskAttack;
import mods.flammpfeil.slashblade.capability.slashblade.CapabilitySlashBlade;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.util.AttackManager;
import mods.flammpfeil.slashblade.util.KnockBacks;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.fml.ModList;

public class SlashBladeCompat {
    private static final String SLASH_BLADE = "slashblade";

    public static boolean isSlashBladeLoaded() {
        return ModList.get().isLoaded(SLASH_BLADE);
    }

    public static boolean isSlashBladeItem(ItemStack stack) {
        return SlashBladeCompat.isSlashBladeLoaded() && stack.m_41720_() instanceof ItemSlashBlade;
    }

    public static void swingSlashBlade(EntityMaid maid, ItemStack itemInHand) {
        if (SlashBladeCompat.isSlashBladeItem(itemInHand) && maid.getTask().getUid().equals((Object)TaskAttack.UID)) {
            int roll = maid.m_217043_().m_188503_(60) - 30;
            AttackManager.doSlash((LivingEntity)maid, (float)roll, (Vec3)Vec3.f_82478_, (boolean)false, (boolean)false, (double)1.0, (KnockBacks)KnockBacks.smash);
            itemInHand.getCapability(CapabilitySlashBlade.BLADESTATE).ifPresent(bladeState -> bladeState.setLastActionTime(maid.f_19853_.m_46467_()));
        }
    }
}

