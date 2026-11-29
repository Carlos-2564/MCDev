/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.AnimationPointQueue;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.keyframe.BoneAnimation;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.snapshot.BoneSnapshot;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.snapshot.BoneTopLevelSnapshot;
import org.jetbrains.annotations.Nullable;

public class BoneAnimationQueue {
    public final BoneTopLevelSnapshot topLevelSnapshot;
    public final BoneSnapshot controllerSnapshot;
    @Nullable
    public BoneAnimation animation;
    public AnimationPointQueue rotationQueue = new AnimationPointQueue();
    public AnimationPointQueue positionQueue = new AnimationPointQueue();
    public AnimationPointQueue scaleQueue = new AnimationPointQueue();

    public BoneAnimationQueue(BoneTopLevelSnapshot snapshot) {
        this.topLevelSnapshot = snapshot;
        this.controllerSnapshot = new BoneSnapshot(snapshot);
    }

    public BoneSnapshot snapshot() {
        return this.controllerSnapshot;
    }

    public AnimationPointQueue rotationQueue() {
        return this.rotationQueue;
    }

    public AnimationPointQueue positionQueue() {
        return this.positionQueue;
    }

    public AnimationPointQueue scaleQueue() {
        return this.scaleQueue;
    }

    public void updateSnapshot() {
        this.controllerSnapshot.copyFrom(this.topLevelSnapshot);
    }

    public void resetQueues() {
        this.rotationQueue = new AnimationPointQueue();
        this.positionQueue = new AnimationPointQueue();
        this.scaleQueue = new AnimationPointQueue();
    }
}

