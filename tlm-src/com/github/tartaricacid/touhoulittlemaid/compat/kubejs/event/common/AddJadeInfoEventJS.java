/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.event.EventJS
 *  snownee.jade.api.ITooltip
 *  snownee.jade.api.config.IPluginConfig
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common;

import com.github.tartaricacid.touhoulittlemaid.api.event.AddJadeInfoEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import dev.latvian.mods.kubejs.event.EventJS;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public class AddJadeInfoEventJS
extends EventJS {
    private final EntityMaid maid;
    private final ITooltip tooltip;
    private final IPluginConfig pluginConfig;

    public AddJadeInfoEventJS(AddJadeInfoEvent event) {
        this.maid = event.getMaid();
        this.tooltip = event.getTooltip();
        this.pluginConfig = event.getPluginConfig();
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

