/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.event.EventJS
 *  dev.latvian.mods.kubejs.event.EventResult
 *  dev.latvian.mods.kubejs.script.ScriptType
 *  dev.latvian.mods.kubejs.script.ScriptTypeHolder
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.item.Item
 *  net.minecraftforge.eventbus.api.EventPriority
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event;

import com.github.tartaricacid.touhoulittlemaid.api.event.InteractMaidEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidAfterEatEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidAttackEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidDamageEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidDeathEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidEquipEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidFishedEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidHurtEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidPickupEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidPlaySoundEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidTamedEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidTaskEnableEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidTickEvent;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.MaidEventsJS;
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
import dev.latvian.mods.kubejs.event.EventJS;
import dev.latvian.mods.kubejs.event.EventResult;
import dev.latvian.mods.kubejs.script.ScriptType;
import dev.latvian.mods.kubejs.script.ScriptTypeHolder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class CommonEventsPostJS {
    @SubscribeEvent(priority=EventPriority.LOW)
    public void interactMaid(InteractMaidEvent event) {
        Item item;
        ScriptType scriptType;
        EventResult result;
        if (MaidEventsJS.INTERACT_MAID.hasListeners() && (result = MaidEventsJS.INTERACT_MAID.post((ScriptTypeHolder)(scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER), (Object)(item = event.getStack().getItem()), (EventJS)new InteractMaidEventJS(event))).interruptFalse()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidAfterEat(MaidAfterEatEvent event) {
        if (MaidEventsJS.MAID_AFTER_EAT.hasListeners()) {
            ScriptType scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER;
            Item item = event.getFoodAfterEat().getItem();
            MaidEventsJS.MAID_AFTER_EAT.post((ScriptTypeHolder)scriptType, (Object)item, (EventJS)new MaidAfterEatEventJS(event));
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidAttack(MaidAttackEvent event) {
        ResourceLocation id;
        ScriptType scriptType;
        EventResult result;
        if (MaidEventsJS.MAID_ATTACK.hasListeners() && (result = MaidEventsJS.MAID_ATTACK.post((ScriptTypeHolder)(scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER), (Object)(id = (ResourceLocation)event.getSource().typeHolder().unwrapKey().map(ResourceKey::location).orElse(null)), (EventJS)new MaidAttackEventJS(event))).interruptFalse()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidDamage(MaidDamageEvent event) {
        ResourceLocation id;
        ScriptType scriptType;
        EventResult result;
        if (MaidEventsJS.MAID_DAMAGE.hasListeners() && (result = MaidEventsJS.MAID_DAMAGE.post((ScriptTypeHolder)(scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER), (Object)(id = (ResourceLocation)event.getSource().typeHolder().unwrapKey().map(ResourceKey::location).orElse(null)), (EventJS)new MaidDamageEventJS(event))).interruptFalse()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidDeath(MaidDeathEvent event) {
        ResourceLocation id;
        ScriptType scriptType;
        EventResult result;
        if (MaidEventsJS.MAID_DEATH.hasListeners() && (result = MaidEventsJS.MAID_DEATH.post((ScriptTypeHolder)(scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER), (Object)(id = (ResourceLocation)event.getSource().typeHolder().unwrapKey().map(ResourceKey::location).orElse(null)), (EventJS)new MaidDeathEventJS(event))).interruptFalse()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidEquip(MaidEquipEvent event) {
        if (MaidEventsJS.MAID_EQUIP.hasListeners()) {
            ScriptType scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER;
            Item item = event.getStack().getItem();
            MaidEventsJS.MAID_EQUIP.post((ScriptTypeHolder)scriptType, (Object)item, (EventJS)new MaidEquipEventJS(event));
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidFish(MaidFishedEvent event) {
        if (MaidEventsJS.MAID_FISHED.hasListeners()) {
            ScriptType scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER;
            MaidEventsJS.MAID_FISHED.post((ScriptTypeHolder)scriptType, (EventJS)new MaidFishedEventJS(event));
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidHurt(MaidHurtEvent event) {
        ResourceLocation id;
        ScriptType scriptType;
        EventResult result;
        if (MaidEventsJS.MAID_HURT.hasListeners() && (result = MaidEventsJS.MAID_HURT.post((ScriptTypeHolder)(scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER), (Object)(id = (ResourceLocation)event.getSource().typeHolder().unwrapKey().map(ResourceKey::location).orElse(null)), (EventJS)new MaidHurtEventJS(event))).interruptFalse()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidPickupItemResultPre(MaidPickupEvent.ItemResultPre event) {
        ScriptType scriptType;
        EventResult result;
        if (MaidEventsJS.MAID_PICKUP_ITEM_RESULT_PRE.hasListeners() && (result = MaidEventsJS.MAID_PICKUP_ITEM_RESULT_PRE.post((ScriptTypeHolder)(scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER), (EventJS)new MaidPickupEventJS.ItemResultPre(event))).interruptFalse()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidPickupItemResultPost(MaidPickupEvent.ItemResultPost event) {
        if (MaidEventsJS.MAID_PICKUP_ITEM_RESULT_POST.hasListeners()) {
            ScriptType scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER;
            MaidEventsJS.MAID_PICKUP_ITEM_RESULT_POST.post((ScriptTypeHolder)scriptType, (EventJS)new MaidPickupEventJS.ItemResultPost(event));
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidPickupExperienceResult(MaidPickupEvent.ExperienceResult event) {
        ScriptType scriptType;
        EventResult result;
        if (MaidEventsJS.MAID_PICKUP_EXPERIENCE_RESULT.hasListeners() && (result = MaidEventsJS.MAID_PICKUP_EXPERIENCE_RESULT.post((ScriptTypeHolder)(scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER), (EventJS)new MaidPickupEventJS.ExperienceResult(event))).interruptFalse()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidPickupArrowResult(MaidPickupEvent.ArrowResult event) {
        ScriptType scriptType;
        EventResult result;
        if (MaidEventsJS.MAID_PICKUP_ARROW_RESULT.hasListeners() && (result = MaidEventsJS.MAID_PICKUP_ARROW_RESULT.post((ScriptTypeHolder)(scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER), (EventJS)new MaidPickupEventJS.ArrowResult(event))).interruptFalse()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidPickupPowerPointResult(MaidPickupEvent.PowerPointResult event) {
        ScriptType scriptType;
        EventResult result;
        if (MaidEventsJS.MAID_PICKUP_POWER_POINT_RESULT.hasListeners() && (result = MaidEventsJS.MAID_PICKUP_POWER_POINT_RESULT.post((ScriptTypeHolder)(scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER), (EventJS)new MaidPickupEventJS.PowerPointResult(event))).interruptFalse()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidPlaySound(MaidPlaySoundEvent event) {
        ScriptType scriptType;
        EventResult result;
        if (MaidEventsJS.MAID_PLAY_SOUND.hasListeners() && (result = MaidEventsJS.MAID_PLAY_SOUND.post((ScriptTypeHolder)(scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER), (EventJS)new MaidPlaySoundEventJS(event))).interruptFalse()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidTick(MaidTickEvent event) {
        ScriptType scriptType;
        EventResult result;
        if (MaidEventsJS.MAID_TICK.hasListeners() && (result = MaidEventsJS.MAID_TICK.post((ScriptTypeHolder)(scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER), (EventJS)new MaidTickEventJS(event))).interruptFalse()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidTaskEnable(MaidTaskEnableEvent event) {
        ResourceLocation uid;
        ScriptType scriptType;
        EventResult result;
        if (MaidEventsJS.MAID_TASK_ENABLE.hasListeners() && (result = MaidEventsJS.MAID_TASK_ENABLE.post((ScriptTypeHolder)(scriptType = event.getEntityMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER), (Object)(uid = event.getTargetTask().getUid()), (EventJS)new MaidTaskEnableEventJS(event))).interruptFalse()) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent(priority=EventPriority.LOW)
    public void maidTamed(MaidTamedEvent event) {
        if (MaidEventsJS.MAID_TAMED.hasListeners()) {
            ScriptType scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER;
            MaidEventsJS.MAID_TAMED.post((ScriptTypeHolder)scriptType, (EventJS)new MaidTamedEventJS(event));
        }
    }
}

