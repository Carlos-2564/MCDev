/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraftforge.eventbus.api.Event
 *  snownee.jade.api.ITooltip
 *  snownee.jade.api.config.IPluginConfig
 */
package com.github.tartaricacid.touhoulittlemaid.api.event;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraftforge.eventbus.api.Event;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public class AddJadeInfoEvent
extends Event {
    private final EntityMaid maid;
    private final ITooltip tooltip;
    private final IPluginConfig pluginConfig;

    public AddJadeInfoEvent(EntityMaid maid, ITooltip tooltip, IPluginConfig pluginConfig) {
        this.maid = maid;
        this.tooltip = tooltip;
        this.pluginConfig = pluginConfig;
    }

    public EntityMaid getMaid() {
        return this.maid;
    }

    public ITooltip getTooltip() {
        return this.tooltip;
    }

    public IPluginConfig getPluginConfig() {
        return this.pluginConfig;
    }
}

