/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.event.EventJS
 *  dev.latvian.mods.kubejs.script.ScriptType
 *  dev.latvian.mods.kubejs.script.ScriptTypeHolder
 *  net.minecraftforge.eventbus.api.EventPriority
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.compat;

import com.github.tartaricacid.touhoulittlemaid.api.event.AddJadeInfoEvent;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.MaidEventsJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.common.AddJadeInfoEventJS;
import dev.latvian.mods.kubejs.event.EventJS;
import dev.latvian.mods.kubejs.script.ScriptType;
import dev.latvian.mods.kubejs.script.ScriptTypeHolder;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class JadeEventsPostJS {
    @SubscribeEvent(priority=EventPriority.LOW)
    public void addJadeInfo(AddJadeInfoEvent event) {
        if (MaidEventsJS.ADD_JADE_INFO.hasListeners()) {
            ScriptType scriptType = event.getMaid().level.isClientSide ? ScriptType.CLIENT : ScriptType.SERVER;
            MaidEventsJS.ADD_JADE_INFO.post((ScriptTypeHolder)scriptType, (EventJS)new AddJadeInfoEventJS(event));
        }
    }
}

