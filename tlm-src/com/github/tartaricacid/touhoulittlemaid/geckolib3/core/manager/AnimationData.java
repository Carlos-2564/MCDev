/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.ReferenceArrayList
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.manager;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.controller.AnimationController;
import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import java.util.List;

public class AnimationData {
    private final List<AnimationController> animationControllers = new ReferenceArrayList(32);
    public double tick;
    public boolean isFirstTick = true;
    public double startTick = -1.0;
    public boolean shouldPlayWhilePaused = false;
    private double resetTickLength = 1.0;

    public AnimationController addAnimationController(AnimationController value) {
        this.animationControllers.add(value);
        return value;
    }

    public double getResetSpeed() {
        return this.resetTickLength;
    }

    public void setResetSpeedInTicks(double resetTickLength) {
        this.resetTickLength = resetTickLength < 0.0 ? 0.0 : resetTickLength;
    }

    public List<AnimationController> getAnimationControllers() {
        return this.animationControllers;
    }
}

