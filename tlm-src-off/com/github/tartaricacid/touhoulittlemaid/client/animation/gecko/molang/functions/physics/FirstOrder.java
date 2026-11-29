/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.functions.physics;

import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.functions.physics.IPhysics;

public class FirstOrder
implements IPhysics {
    private float input;
    private float response;
    private float lastSimulation = 0.0f;

    public FirstOrder(float input, float response) {
        this.input = input;
        this.response = response;
    }

    @Override
    public void update(float timeStep) {
        this.lastSimulation = (1.0f - timeStep / this.response) * this.lastSimulation + timeStep / this.response * this.input;
    }

    @Override
    public void setArgs(float arg0, float arg1, float arg2, float arg3) {
        this.input = arg0;
        this.response = arg1;
    }

    @Override
    public float getValue() {
        return this.lastSimulation;
    }
}

