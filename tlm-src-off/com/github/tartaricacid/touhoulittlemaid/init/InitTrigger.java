/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.advancements.CriteriaTriggers
 *  net.minecraft.advancements.CriterionTrigger
 */
package com.github.tartaricacid.touhoulittlemaid.init;

import com.github.tartaricacid.touhoulittlemaid.advancements.altar.AltarCraftTrigger;
import com.github.tartaricacid.touhoulittlemaid.advancements.maid.MaidEventTrigger;
import com.github.tartaricacid.touhoulittlemaid.advancements.rewards.GivePatchouliBookConfigTrigger;
import com.github.tartaricacid.touhoulittlemaid.advancements.rewards.GiveSmartSlabConfigTrigger;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.advancements.CriterionTrigger;

public final class InitTrigger {
    public static GiveSmartSlabConfigTrigger GIVE_SMART_SLAB_CONFIG;
    public static GivePatchouliBookConfigTrigger GIVE_PATCHOULI_BOOK_CONFIG;
    public static AltarCraftTrigger ALTAR_CRAFT;
    public static MaidEventTrigger MAID_EVENT;

    public static void init() {
        GIVE_SMART_SLAB_CONFIG = (GiveSmartSlabConfigTrigger)CriteriaTriggers.register((CriterionTrigger)new GiveSmartSlabConfigTrigger());
        GIVE_PATCHOULI_BOOK_CONFIG = (GivePatchouliBookConfigTrigger)CriteriaTriggers.register((CriterionTrigger)new GivePatchouliBookConfigTrigger());
        ALTAR_CRAFT = (AltarCraftTrigger)CriteriaTriggers.register((CriterionTrigger)new AltarCraftTrigger());
        MAID_EVENT = (MaidEventTrigger)CriteriaTriggers.register((CriterionTrigger)new MaidEventTrigger());
    }
}

