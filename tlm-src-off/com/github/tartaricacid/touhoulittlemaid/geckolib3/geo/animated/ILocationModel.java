/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.geo.animated;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.processor.ILocationBone;
import java.util.Collections;
import java.util.List;

public interface ILocationModel {
    default public List<? extends ILocationBone> leftHandBones() {
        return Collections.emptyList();
    }

    default public List<List<? extends ILocationBone>> extraLeftHandBones() {
        return Collections.emptyList();
    }

    default public List<? extends ILocationBone> rightHandBones() {
        return Collections.emptyList();
    }

    default public List<List<? extends ILocationBone>> extraRightHandBones() {
        return Collections.emptyList();
    }

    default public List<? extends ILocationBone> leftWaistBones() {
        return Collections.emptyList();
    }

    default public List<? extends ILocationBone> rightWaistBones() {
        return Collections.emptyList();
    }

    default public List<? extends ILocationBone> backpackBones() {
        return Collections.emptyList();
    }

    default public List<? extends ILocationBone> tacPistolBones() {
        return Collections.emptyList();
    }

    default public List<? extends ILocationBone> tacRifleBones() {
        return Collections.emptyList();
    }

    default public List<? extends ILocationBone> headBones() {
        return Collections.emptyList();
    }
}

