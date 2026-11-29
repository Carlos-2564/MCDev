/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.entity.projectile;

import java.util.Random;

public enum DanmakuType {
    PELLET(0.6),
    BALL(0.5),
    ORBS(0.3),
    BIG_BALL(0.5);

    private final double size;

    private DanmakuType(double size) {
        this.size = size;
    }

    public static DanmakuType getType(int index) {
        if (index < 0 || index >= DanmakuType.values().length) {
            return PELLET;
        }
        return DanmakuType.values()[index];
    }

    public static DanmakuType random(Random random) {
        return DanmakuType.getType(random.nextInt(DanmakuType.getLength()));
    }

    public static int getLength() {
        return DanmakuType.values().length;
    }

    public double getSize() {
        return this.size;
    }
}

