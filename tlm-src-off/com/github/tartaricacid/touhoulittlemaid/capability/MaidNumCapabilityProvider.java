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

import com.github.tartaricacid.touhoulittlemaid.capability.MaidNumCapability;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.Direction;
import net.minecraft.nbt.IntTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

public class MaidNumCapabilityProvider
implements ICapabilitySerializable<IntTag> {
    public static Capability<MaidNumCapability> MAID_NUM_CAP = CapabilityManager.get((CapabilityToken)new CapabilityToken<MaidNumCapability>(){});
    private MaidNumCapability instance = null;

    @Nonnull
    public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable Direction side) {
        if (cap == MAID_NUM_CAP) {
            return LazyOptional.of(this::createCapability).cast();
        }
        return LazyOptional.empty();
    }

    @Nonnull
    private MaidNumCapability createCapability() {
        if (this.instance == null) {
            this.instance = new MaidNumCapability();
        }
        return this.instance;
    }

    public void deserializeNBT(IntTag nbt) {
        this.createCapability().deserializeNBT(nbt);
    }

    public IntTag serializeNBT() {
        return this.createCapability().serializeNBT();
    }
}

