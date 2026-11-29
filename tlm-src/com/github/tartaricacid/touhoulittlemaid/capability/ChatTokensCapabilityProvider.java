/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nonnull
 *  javax.annotation.Nullable
 *  net.minecraft.core.Direction
 *  net.minecraft.nbt.IntTag
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.common.capabilities.CapabilityManager
 *  net.minecraftforge.common.capabilities.CapabilityToken
 *  net.minecraftforge.common.capabilities.ICapabilitySerializable
 *  net.minecraftforge.common.util.LazyOptional
 */
package com.github.tartaricacid.touhoulittlemaid.capability;

import com.github.tartaricacid.touhoulittlemaid.capability.ChatTokensCapability;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.Direction;
import net.minecraft.nbt.IntTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

public class ChatTokensCapabilityProvider
implements ICapabilitySerializable<IntTag> {
    public static Capability<ChatTokensCapability> CHAT_TOKENS_CAP = CapabilityManager.get((CapabilityToken)new CapabilityToken<ChatTokensCapability>(){});
    private ChatTokensCapability instance = null;

    @Nonnull
    public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable Direction side) {
        if (cap == CHAT_TOKENS_CAP) {
            return LazyOptional.of(this::createCapability).cast();
        }
        return LazyOptional.empty();
    }

    @Nonnull
    private ChatTokensCapability createCapability() {
        if (this.instance == null) {
            this.instance = new ChatTokensCapability();
        }
        return this.instance;
    }

    public void deserializeNBT(IntTag nbt) {
        this.createCapability().deserialize(nbt);
    }

    public IntTag serializeNBT() {
        return this.createCapability().serialize();
    }
}

