/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.schedule.Activity
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.eventbus.api.Event
 *  snownee.jade.api.EntityAccessor
 *  snownee.jade.api.IEntityComponentProvider
 *  snownee.jade.api.ITooltip
 *  snownee.jade.api.config.IPluginConfig
 */
package com.github.tartaricacid.touhoulittlemaid.compat.jade.provider;

import com.github.tartaricacid.touhoulittlemaid.api.event.AddJadeInfoEvent;
import com.github.tartaricacid.touhoulittlemaid.api.task.IMaidTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.schedule.Activity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;
import snownee.jade.api.EntityAccessor;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum MaidProvider implements IEntityComponentProvider
{
    INSTANCE;

    private static final ResourceLocation UID;

    public void appendTooltip(ITooltip iTooltip, EntityAccessor entityAccessor, IPluginConfig iPluginConfig) {
        EntityMaid maid;
        Entity entity = entityAccessor.getEntity();
        if (entity instanceof EntityMaid && (maid = (EntityMaid)entity).isTame()) {
            IMaidTask task = maid.getTask();
            iTooltip.add((Component)Component.translatable((String)"top.touhou_little_maid.entity_maid.task").append((Component)task.getName()));
            MinecraftForge.EVENT_BUS.post((Event)new AddJadeInfoEvent(maid, iTooltip, iPluginConfig));
            iTooltip.add((Component)Component.translatable((String)"top.touhou_little_maid.entity_maid.schedule").append((Component)this.getActivityTransText(maid)));
            iTooltip.add((Component)Component.translatable((String)"top.touhou_little_maid.entity_maid.favorability", (Object[])new Object[]{maid.getFavorabilityManager().getLevel()}));
            iTooltip.add((Component)Component.translatable((String)"top.touhou_little_maid.entity_maid.nex_favorability_point", (Object[])new Object[]{maid.getFavorabilityManager().nextLevelPoint()}));
            if (maid.getIsInvulnerable()) {
                iTooltip.add((Component)Component.translatable((String)"top.touhou_little_maid.entity_maid.invulnerable").withStyle(ChatFormatting.DARK_PURPLE));
            }
        }
    }

    public ResourceLocation getUid() {
        return UID;
    }

    private MutableComponent getActivityTransText(EntityMaid maid) {
        return this.getActivityTransText(maid.getScheduleDetail());
    }

    private MutableComponent getActivityTransText(Activity activity) {
        return Component.translatable((String)("gui.touhou_little_maid.activity." + activity.getName()));
    }

    static {
        UID = new ResourceLocation("touhou_little_maid", "maid");
    }
}

