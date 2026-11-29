/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.entity.Entity
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.fml.event.IModBusEvent
 */
package com.github.tartaricacid.simplebedrockmodel.client.manager;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.AbstractBedrockEntityModel;
import com.github.tartaricacid.simplebedrockmodel.client.manager.BedrockEntityModelSet;
import java.io.InputStream;
import java.util.function.Function;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.fml.event.IModBusEvent;

public class BedrockEntityModelRegisterEvent<T extends AbstractBedrockEntityModel<? extends Entity>>
extends Event
implements IModBusEvent {
    private final BedrockEntityModelSet<T> modelSet;

    public BedrockEntityModelRegisterEvent(BedrockEntityModelSet<T> modelSet) {
        this.modelSet = modelSet;
    }

    public void register(ResourceLocation location, Function<InputStream, T> function) {
        this.modelSet.addModel(location, function);
    }

    public boolean isCancelable() {
        return false;
    }
}

