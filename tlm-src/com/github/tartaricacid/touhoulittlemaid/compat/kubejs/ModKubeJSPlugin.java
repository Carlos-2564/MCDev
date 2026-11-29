/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.KubeJSPlugin
 *  dev.latvian.mods.kubejs.event.EventGroup
 *  dev.latvian.mods.kubejs.recipe.schema.RegisterRecipeSchemasEvent
 *  dev.latvian.mods.kubejs.script.BindingsEvent
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.fml.ModList
 *  net.minecraftforge.fml.loading.FMLEnvironment
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs;

import com.github.tartaricacid.touhoulittlemaid.api.event.RegisterKubeJSEvent;
import com.github.tartaricacid.touhoulittlemaid.client.overlay.MaidTipsOverlay;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.ModKubeJSCompat;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.CommonEventsPostJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.MaidEventsJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.compat.JadeEventsPostJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.event.compat.TopEventsPostJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.recipe.AltarOutputJS;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.recipe.AltarRecipeSchema;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.register.MaidRegisterJS;
import com.github.tartaricacid.touhoulittlemaid.entity.task.TaskManager;
import com.github.tartaricacid.touhoulittlemaid.init.InitRecipes;
import com.github.tartaricacid.touhoulittlemaid.item.bauble.BaubleManager;
import com.github.tartaricacid.touhoulittlemaid.util.ItemsUtil;
import dev.latvian.mods.kubejs.KubeJSPlugin;
import dev.latvian.mods.kubejs.event.EventGroup;
import dev.latvian.mods.kubejs.recipe.schema.RegisterRecipeSchemasEvent;
import dev.latvian.mods.kubejs.script.BindingsEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLEnvironment;

public class ModKubeJSPlugin
extends KubeJSPlugin {
    public void init() {
        ModKubeJSCompat.ENABLE = true;
        MinecraftForge.EVENT_BUS.register((Object)new CommonEventsPostJS());
        if (ModList.get().isLoaded("jade")) {
            MinecraftForge.EVENT_BUS.register((Object)new JadeEventsPostJS());
        }
        if (ModList.get().isLoaded("theoneprobe")) {
            MinecraftForge.EVENT_BUS.register((Object)new TopEventsPostJS());
        }
    }

    public void onServerReload() {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            MaidTipsOverlay.init();
        }
        BaubleManager.init();
        TaskManager.init();
    }

    public void registerEvents() {
        EventGroup group = MaidEventsJS.GROUP;
        MinecraftForge.EVENT_BUS.post((Event)new RegisterKubeJSEvent(group));
        group.register();
    }

    public void registerRecipeSchemas(RegisterRecipeSchemasEvent event) {
        event.namespace("touhou_little_maid").register(InitRecipes.ALTAR_RECIPE_SERIALIZER.getId().m_135815_(), AltarRecipeSchema.SCHEMA);
    }

    public void registerBindings(BindingsEvent event) {
        event.add("MaidAltarOutput", AltarOutputJS.class);
        event.add("MaidRegister", MaidRegisterJS.class);
        event.add("MaidItemsUtil", ItemsUtil.class);
    }
}

