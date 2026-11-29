/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraft.world.entity.ai.attributes.RangedAttribute
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package com.github.tartaricacid.touhoulittlemaid.init;

import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public interface InitAttribute {
    public static final DeferredRegister<Attribute> ATTRIBUTES = DeferredRegister.create((IForgeRegistry)ForgeRegistries.ATTRIBUTES, (String)"touhou_little_maid");
    public static final RegistryObject<Attribute> MAID_USE_ITEM_SPEED = InitAttribute.newAttribute("maid_use_item_speed", 1.0, -2.147483648E9, 2.147483647E9);
    public static final RegistryObject<Attribute> MAID_CROSSBOW_ATTACK_SPEED = InitAttribute.newAttribute("maid_crossbow_attack_speed", 1.0, 0.0, 2.147483647E9);
    public static final RegistryObject<Attribute> MAID_GUN_ATTACK_SPEED = InitAttribute.newAttribute("maid_gun_attack_speed", 1.0, 0.0, 2.147483647E9);
    public static final RegistryObject<Attribute> MAID_SHOOT_COOLDOWN = InitAttribute.newAttribute("maid_shoot_cooldown", 2.0, 0.0, 2.147483647E9);
    public static final RegistryObject<Attribute> MAID_TRIDENT_COOLDOWN = InitAttribute.newAttribute("maid_trident_cooldown", 20.0, 0.0, 2.147483647E9);
    public static final RegistryObject<Attribute> MAID_PICKUP_RANGE = InitAttribute.newAttribute("maid_pickup_range", 0.5, 0.0, Double.MAX_VALUE);
    public static final RegistryObject<Attribute> MAID_PASSIVE_USE_SHIELD_TICK = InitAttribute.newAttribute("maid_passive_use_shield_tick", 100.0, 0.0, 2.147483647E9);
    public static final RegistryObject<Attribute> MAID_HUNGER = InitAttribute.newAttribute("maid_hunger", 20.0, 0.0, 2.147483647E9);

    private static RegistryObject<Attribute> newAttribute(String id, double defaultValue, double min, double max) {
        String key = "attribute.touhou_little_maid." + id;
        return ATTRIBUTES.register(id, () -> new RangedAttribute(key, defaultValue, min, max).setSyncable(true));
    }
}

