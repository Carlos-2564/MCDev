/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  mcjty.theoneprobe.api.ElementAlignment
 *  mcjty.theoneprobe.api.IProbeHitEntityData
 *  mcjty.theoneprobe.api.IProbeInfo
 *  mcjty.theoneprobe.api.IProbeInfoEntityProvider
 *  mcjty.theoneprobe.api.ProbeMode
 *  net.minecraft.ChatFormatting
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.schedule.Activity
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.eventbus.api.Event
 */
package com.github.tartaricacid.touhoulittlemaid.compat.top.provider;

import com.github.tartaricacid.touhoulittlemaid.api.event.AddTopInfoEvent;
import com.github.tartaricacid.touhoulittlemaid.api.task.IMaidTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import mcjty.theoneprobe.api.ElementAlignment;
import mcjty.theoneprobe.api.IProbeHitEntityData;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.IProbeInfoEntityProvider;
import mcjty.theoneprobe.api.ProbeMode;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.schedule.Activity;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;

public class MaidProvider
implements IProbeInfoEntityProvider {
    private static final String ID = new ResourceLocation("touhou_little_maid", "maid").toString();

    public void addProbeEntityInfo(ProbeMode probeMode, IProbeInfo probeInfo, Player playerEntity, Level world, Entity entity, IProbeHitEntityData iProbeHitEntityData) {
        if (entity instanceof EntityMaid) {
            EntityMaid maid = (EntityMaid)entity;
            if (maid.m_21824_()) {
                IMaidTask task = maid.getTask();
                MutableComponent taskTitle = Component.m_237115_((String)"top.touhou_little_maid.entity_maid.task").m_7220_((Component)task.getName());
                probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER)).text((Component)taskTitle);
                MinecraftForge.EVENT_BUS.post((Event)new AddTopInfoEvent(maid, probeMode, probeInfo, iProbeHitEntityData));
                MutableComponent scheduleTitle = Component.m_237115_((String)"top.touhou_little_maid.entity_maid.schedule").m_7220_((Component)this.getActivityTransText(maid));
                probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER)).text((Component)scheduleTitle);
                MutableComponent favorabilityTitle = Component.m_237110_((String)"top.touhou_little_maid.entity_maid.favorability", (Object[])new Object[]{maid.getFavorabilityManager().getLevel()});
                probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER)).text((Component)favorabilityTitle);
                MutableComponent nextFavorabilityPointTitle = Component.m_237110_((String)"top.touhou_little_maid.entity_maid.nex_favorability_point", (Object[])new Object[]{maid.getFavorabilityManager().nextLevelPoint()});
                probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER)).text((Component)nextFavorabilityPointTitle);
            }
            if (maid.getIsInvulnerable()) {
                MutableComponent text = Component.m_237115_((String)"top.touhou_little_maid.entity_maid.invulnerable").m_130940_(ChatFormatting.DARK_PURPLE);
                probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER)).text((Component)text);
            }
        }
    }

    public String getID() {
        return ID;
    }

    private MutableComponent getActivityTransText(EntityMaid maid) {
        return this.getActivityTransText(maid.getScheduleDetail());
    }

    private MutableComponent getActivityTransText(Activity activity) {
        return Component.m_237115_((String)("gui.touhou_little_maid.activity." + activity.m_37998_()));
    }
}

