/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nonnull
 *  javax.annotation.Nullable
 *  net.minecraft.core.Direction
 *  net.minecraft.nbt.FloatTag
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.common.capabilities.CapabilityManager
 *  net.minecraftforge.common.capabilities.CapabilityToken
 *  net.minecraftforge.common.capabilities.ICapabilitySerializable
 *  net.minecraftforge.common.util.LazyOptional
 */
package com.github.tartaricacid.touhoulittlemaid.capability;

import com.github.tartaricacid.touhoulittlemaid.capability.PowerCapability;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.core.Direction;
import net.minecraft.nbt.FloatTag;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.util.LazyOptional;

public class PowerCapabilityProvider
implements ICapabilitySerializable<FloatTag> {
    public static Capability<PowerCapability> POWER_CAP = CapabilityManager.get((CapabilityToken)new CapabilityToken<PowerCapability>(){});
    private PowerCapability instance = null;

    @Nonnull
    public <T> LazyOptional<T> getCapability(@Nonnull Capability<T> cap, @Nullable Direction side) {
        if (cap == POWER_CAP) {
            return LazyOptional.of(this::createCapability).cast();
        }
        return LazyOptional.empty();
    }

    @Nonnull
    private PowerCapability createCapability() {
        if (this.instance == null) {
            this.instance = new PowerCapability();
        }
        return this.instance;
    }

    public void deserializeNBT(FloatTag nbt) {
        this.createCapability().deserializeNBT(nbt);
    }

    public FloatTag serializeNBT() {
        return this.createCapability().serializeNBT();
    }
}

