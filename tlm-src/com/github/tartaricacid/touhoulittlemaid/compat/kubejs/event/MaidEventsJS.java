/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.bindings.event.ItemEvents
 *  dev.latvian.mods.kubejs.event.EventGroup
 *  dev.latvian.mods.kubejs.event.EventHandler
 *  dev.latvian.mods.kubejs.event.Extra
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event;

import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.AddJadeInfoEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.AddTopInfoEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.InteractMaidEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.MaidAfterEatEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.MaidAttackEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.MaidDamageEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.MaidDeathEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.MaidEquipEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.MaidFishedEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.MaidHurtEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.MaidPickupEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.MaidPlaySoundEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.MaidTamedEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.MaidTaskEnableEventJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.MaidTickEventJS;
import dev.latvian.mods.kubejs.bindings.event.ItemEvents;
import dev.latvian.mods.kubejs.event.EventGroup;
import dev.latvian.mods.kubejs.event.EventHandler;
import dev.latvian.mods.kubejs.event.Extra;

public interface MaidEventsJS {
    public static final EventGroup GROUP = EventGroup.of((String)"MaidEvents");
    public static final EventHandler ADD_JADE_INFO = GROUP.common("addJadeInfo", () -> AddJadeInfoEventJS.class);
    public static final EventHandler ADD_TOP_INFO = GROUP.common("addTopInfo", () -> AddTopInfoEventJS.class);
    public static final EventHandler INTERACT_MAID = GROUP.common("interactMaid", () -> InteractMaidEventJS.class).extra(ItemEvents.SUPPORTS_ITEM).hasResult();
    public static final EventHandler MAID_AFTER_EAT = GROUP.common("maidAfterEat", () -> MaidAfterEatEventJS.class).extra(ItemEvents.SUPPORTS_ITEM);
    public static final EventHandler MAID_ATTACK = GROUP.common("maidAttack", () -> MaidAttackEventJS.class).extra(Extra.ID).hasResult();
    public static final EventHandler MAID_DAMAGE = GROUP.common("maidDamage", () -> MaidDamageEventJS.class).extra(Extra.ID).hasResult();
    public static final EventHandler MAID_DEATH = GROUP.common("maidDeath", () -> MaidDeathEventJS.class).extra(Extra.ID).hasResult();
    public static final EventHandler MAID_EQUIP = GROUP.common("maidEquip", () -> MaidEquipEventJS.class).extra(ItemEvents.SUPPORTS_ITEM);
    public static final EventHandler MAID_FISHED = GROUP.common("maidFished", () -> MaidFishedEventJS.class);
    public static final EventHandler MAID_HURT = GROUP.common("maidHurt", () -> MaidHurtEventJS.class).extra(Extra.ID).hasResult();
    public static final EventHandler MAID_PICKUP_ITEM_RESULT_PRE = GROUP.common("maidPickupItemResultPre", () -> MaidPickupEventJS.ItemResultPre.class).hasResult();
    public static final EventHandler MAID_PICKUP_ITEM_RESULT_POST = GROUP.common("maidPickupItemResultPost", () -> MaidPickupEventJS.ItemResultPost.class);
    public static final EventHandler MAID_PICKUP_EXPERIENCE_RESULT = GROUP.common("maidPickupExperienceResult", () -> MaidPickupEventJS.ExperienceResult.class).hasResult();
    public static final EventHandler MAID_PICKUP_ARROW_RESULT = GROUP.common("maidPickupArrowResult", () -> MaidPickupEventJS.ArrowResult.class).hasResult();
    public static final EventHandler MAID_PICKUP_POWER_POINT_RESULT = GROUP.common("maidPickupPowerPointResult", () -> MaidPickupEventJS.PowerPointResult.class).hasResult();
    public static final EventHandler MAID_PLAY_SOUND = GROUP.common("maidPlaySound", () -> MaidPlaySoundEventJS.class).hasResult();
    public static final EventHandler MAID_TICK = GROUP.common("maidTick", () -> MaidTickEventJS.class).hasResult();
    public static final EventHandler MAID_TASK_ENABLE = GROUP.common("maidTaskEnable", () -> MaidTaskEnableEventJS.class).extra(Extra.ID).hasResult();
    public static final EventHandler MAID_TAMED = GROUP.common("maidTamed", () -> MaidTamedEventJS.class);
}

