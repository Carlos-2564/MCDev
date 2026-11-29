/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.snapshot;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.processor.IBone;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.processor.PointData;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.snapshot.BoneSnapshot;

public class BoneTopLevelSnapshot
extends BoneSnapshot {
    public final IBone bone;
    public final PointData cachedPointData = new PointData();
    public float mostRecentResetRotationTick = 0.0f;
    public float mostRecentResetPositionTick = 0.0f;
    public float mostRecentResetScaleTick = 0.0f;
    public boolean isCurrentlyRunningRotationAnimation = true;
    public boolean isCurrentlyRunningPositionAnimation = true;
    public boolean isCurrentlyRunningScaleAnimation = true;

    public BoneTopLevelSnapshot(IBone bone) {
        super(bone.getName());
        this.rotationValueX = bone.getRotationX();
        this.rotationValueY = bone.getRotationY();
        this.rotationValueZ = bone.getRotationZ();
        this.positionOffsetX = bone.getPositionX();
        this.positionOffsetY = bone.getPositionY();
        this.positionOffsetZ = bone.getPositionZ();
        this.scaleValueX = bone.getScaleX();
        this.scaleValueY = bone.getScaleY();
        this.scaleValueZ = bone.getScaleZ();
        this.hidden = bone.isHidden();
        this.childrenHidden = bone.childBonesAreHiddenToo();
        this.bone = bone;
    }

    public BoneTopLevelSnapshot(IBone bone, boolean dontSaveRotations) {
        this(bone);
        if (dontSaveRotations) {
            this.rotationValueX = 0.0f;
            this.rotationValueY = 0.0f;
            this.rotationValueZ = 0.0f;
        }
    }

    public void commit() {
        this.bone.setHidden(this.hidden, this.childrenHidden);
        this.bone.setRotationX(this.rotationValueX);
        this.bone.setRotationY(this.rotationValueY);
        this.bone.setRotationZ(this.rotationValueZ);
        this.bone.setPositionX(this.positionOffsetX);
        this.bone.setPositionY(this.positionOffsetY);
        this.bone.setPositionZ(this.positionOffsetZ);
        this.bone.setScaleX(this.scaleValueX);
        this.bone.setScaleY(this.scaleValueY);
        this.bone.setScaleZ(this.scaleValueZ);
        this.cachedPointData.rotationValueX = 0.0f;
        this.cachedPointData.rotationValueY = 0.0f;
        this.cachedPointData.rotationValueZ = 0.0f;
    }
}

