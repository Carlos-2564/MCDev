/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.github.alexthe668.domesticationinnovation.server.entity.TameableUtils
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.fml.ModList
 */
package com.github.tartaricacid.touhoulittlemaid.compat.domesticationinnovation;

import com.github.alexthe668.domesticationinnovation.server.entity.TameableUtils;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.fml.ModList;

public class PetBedDrop {
    private static final String DOMESTICATION_INNOVATION = "domesticationinnovation";

    public static boolean hasPetBedPos(EntityMaid maid) {
        if (ModList.get().isLoaded(DOMESTICATION_INNOVATION)) {
            return TameableUtils.isTamed((Entity)maid) && TameableUtils.getPetBedPos((LivingEntity)maid) != null;
        }
        return false;
    }
}

