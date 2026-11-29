/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.FloatTag
 *  net.minecraft.util.Mth
 */
package com.github.tartaricacid.touhoulittlemaid.capability;

import net.minecraft.nbt.FloatTag;
import net.minecraft.util.Mth;

public class PowerCapability {
    public static final float MAX_POWER = 5.0f;
    private float power = 0.0f;
    private boolean dirty;

    public void add(float points) {
        this.power = points + this.power <= 5.0f ? (this.power += points) : 5.0f;
        this.markDirty();
    }

    public void min(float points) {
        this.power = points <= this.power ? (this.power -= points) : 0.0f;
        this.markDirty();
    }

    public void set(float points) {
        this.power = Mth.m_14036_((float)points, (float)0.0f, (float)5.0f);
        this.markDirty();
    }

    public float get() {
        return this.power;
    }

    public void markDirty() {
        this.dirty = true;
    }

    public boolean isDirty() {
        return this.dirty;
    }

    public void setDirty(boolean dirty) {
        this.dirty = dirty;
    }

    public FloatTag serializeNBT() {
        return FloatTag.m_128566_((float)this.power);
    }

    public void deserializeNBT(FloatTag nbt) {
        this.power = nbt.m_7057_();
    }
}

