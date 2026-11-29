/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.nbt.IntTag
 *  net.minecraft.util.Mth
 */
package com.github.tartaricacid.touhoulittlemaid.capability;

import com.github.tartaricacid.touhoulittlemaid.config.subconfig.MaidConfig;
import net.minecraft.nbt.IntTag;
import net.minecraft.util.Mth;

public class MaidNumCapability {
    private int num = 0;
    private boolean dirty;

    public boolean canAdd() {
        return this.num + 1 <= this.getMaxNum();
    }

    public void add() {
        this.add(1);
    }

    public void add(int num) {
        this.num = num + this.num <= this.getMaxNum() ? (this.num += num) : this.getMaxNum();
        this.markDirty();
    }

    public void min(int num) {
        this.num = num <= this.num ? (this.num -= num) : 0;
        this.markDirty();
    }

    public void set(int num) {
        this.num = Mth.m_14045_((int)num, (int)0, (int)this.getMaxNum());
        this.markDirty();
    }

    public int getMaxNum() {
        return (Integer)MaidConfig.OWNER_MAX_MAID_NUM.get();
    }

    public int get() {
        return this.num;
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

    public IntTag serializeNBT() {
        return IntTag.m_128679_((int)this.num);
    }

    public void deserializeNBT(IntTag nbt) {
        this.num = nbt.m_7047_();
    }
}

