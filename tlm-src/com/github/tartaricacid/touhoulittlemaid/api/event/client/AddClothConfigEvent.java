/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.shedaniel.clothconfig2.api.ConfigBuilder
 *  me.shedaniel.clothconfig2.api.ConfigEntryBuilder
 *  net.minecraftforge.eventbus.api.Event
 */
package com.github.tartaricacid.touhoulittlemaid.api.event.client;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraftforge.eventbus.api.Event;

public class AddClothConfigEvent
extends Event {
    private final ConfigBuilder root;
    private final ConfigEntryBuilder entryBuilder;

    public AddClothConfigEvent(ConfigBuilder root, ConfigEntryBuilder entryBuilder) {
        this.root = root;
        this.entryBuilder = entryBuilder;
    }

    public ConfigBuilder getRoot() {
        return this.root;
    }

    public ConfigEntryBuilder getEntryBuilder() {
        return this.entryBuilder;
    }
}

