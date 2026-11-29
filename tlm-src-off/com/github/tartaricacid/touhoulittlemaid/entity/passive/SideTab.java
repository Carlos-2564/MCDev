/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.entity.passive;

public enum SideTab {
    TASK_BOOK(0),
    GLOBAL_CONFIG(1);

    private final int index;

    private SideTab(int index) {
        this.index = index;
    }

    public int getIndex() {
        return this.index;
    }
}

