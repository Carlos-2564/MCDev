/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DynamicOps
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtOps
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.resources.ResourceLocation
 *  org.apache.logging.log4j.Logger
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.ai.service.Site;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import org.apache.logging.log4j.Logger;

public interface SerializableSite<T extends Site> {
    public Codec<T> codec();

    public T defaultSite();

    default public void writeToNetwork(T site, FriendlyByteBuf buffer) {
        this.codec().encodeStart((DynamicOps)NbtOps.f_128958_, site).resultOrPartial(arg_0 -> ((Logger)TouhouLittleMaid.LOGGER).error(arg_0)).ifPresent(tag -> {
            if (tag instanceof CompoundTag) {
                CompoundTag compoundTag = (CompoundTag)tag;
                buffer.m_130079_(compoundTag);
            }
        });
    }

    default public T fromNetwork(FriendlyByteBuf buffer) {
        return (T)((Site)this.codec().parse((DynamicOps)NbtOps.f_128958_, (Object)buffer.m_130260_()).resultOrPartial(arg_0 -> ((Logger)TouhouLittleMaid.LOGGER).error(arg_0)).orElse(null));
    }

    public static ResourceLocation defaultIcon(String id) {
        return new ResourceLocation("touhou_little_maid", "textures/gui/ai_chat/%s.png".formatted(id));
    }
}

