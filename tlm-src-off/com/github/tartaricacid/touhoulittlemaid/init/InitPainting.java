/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.entity.decoration.PaintingVariant
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.RegistryObject
 */
package com.github.tartaricacid.touhoulittlemaid.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.decoration.PaintingVariant;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class InitPainting {
    public static final DeferredRegister<PaintingVariant> PAINTING_VARIANTS = DeferredRegister.create((ResourceKey)Registries.PAINTING_VARIANT, (String)"touhou_little_maid");
    public static final RegistryObject<PaintingVariant> WINE_FOX = PAINTING_VARIANTS.register("wine_fox", () -> new PaintingVariant(32, 48));
}

