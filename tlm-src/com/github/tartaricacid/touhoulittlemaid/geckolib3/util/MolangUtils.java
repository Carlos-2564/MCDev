/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.EquipmentSlot
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.util;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.context.IContext;
import java.util.HashMap;
import java.util.Locale;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;

public class MolangUtils {
    private static final HashMap<String, EquipmentSlot> SLOT_MAP = new HashMap();

    public static float normalizeTime(long timestamp) {
        return (float)(timestamp + 6000L) / 24000.0f % 1.0f;
    }

    public static ResourceLocation parseResourceLocation(IContext<?> context, String value) {
        return ResourceLocation.m_135820_((String)value);
    }

    public static EquipmentSlot parseSlotType(IContext<?> context, String value) {
        if (value == null) {
            return null;
        }
        return SLOT_MAP.get(value.toLowerCase(Locale.ENGLISH));
    }

    static {
        SLOT_MAP.put("chest", EquipmentSlot.CHEST);
        SLOT_MAP.put("feet", EquipmentSlot.FEET);
        SLOT_MAP.put("head", EquipmentSlot.HEAD);
        SLOT_MAP.put("legs", EquipmentSlot.LEGS);
        SLOT_MAP.put("mainhand", EquipmentSlot.MAINHAND);
        SLOT_MAP.put("offhand", EquipmentSlot.OFFHAND);
    }
}

