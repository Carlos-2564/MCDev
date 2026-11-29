/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.bone;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.bone.EasingType;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.bone.Vector3v;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.value.DoubleValue;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.value.IValue;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.molang.value.RotationValue;

public class RawBoneKeyFrame {
    public double startTick;
    public EasingType easingType;
    public double preX;
    public IValue preXValue;
    public double preY;
    public IValue preYValue;
    public double preZ;
    public IValue preZValue;
    public double postX;
    public IValue postXValue;
    public double postY;
    public IValue postYValue;
    public double postZ;
    public IValue postZValue;
    public boolean contiguous = true;
    public Vector3v preValue;
    public Vector3v postValue;

    private IValue getValue(IValue value, double primitive, boolean isRotation, boolean flip) {
        if (value == null) {
            if (isRotation) {
                return new DoubleValue(RotationValue.processValue(primitive, flip));
            }
            return new DoubleValue(primitive);
        }
        if (isRotation) {
            return new RotationValue(value, flip);
        }
        return value;
    }

    public void init(boolean isRotation) {
        if (this.preValue != null) {
            return;
        }
        this.preValue = new Vector3v(this.getValue(this.preXValue, this.preX, isRotation, true), this.getValue(this.preYValue, this.preY, isRotation, true), this.getValue(this.preZValue, this.preZ, isRotation, false));
        this.postValue = this.contiguous ? this.preValue : new Vector3v(this.getValue(this.postXValue, this.postX, isRotation, true), this.getValue(this.postYValue, this.postY, isRotation, true), this.getValue(this.postZValue, this.postZ, isRotation, false));
        if (this.easingType == null) {
            this.easingType = EasingType.LINEAR;
        }
    }

    public double startTick() {
        return this.startTick;
    }

    public EasingType easingType() {
        return this.easingType;
    }

    public Vector3v preValue() {
        return this.preValue;
    }

    public Vector3v postValue() {
        return this.postValue;
    }
}

