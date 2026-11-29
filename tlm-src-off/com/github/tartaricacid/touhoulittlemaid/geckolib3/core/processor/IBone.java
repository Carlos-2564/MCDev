/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.processor;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.processor.ILocationBone;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.snapshot.BoneSnapshot;

public interface IBone
extends ILocationBone {
    public void setRotationX(float var1);

    public void setRotationY(float var1);

    public void setRotationZ(float var1);

    public void setPositionX(float var1);

    public void setPositionY(float var1);

    public void setPositionZ(float var1);

    public void setScaleX(float var1);

    public void setScaleY(float var1);

    public void setScaleZ(float var1);

    public boolean isHidden();

    public void setHidden(boolean var1);

    public boolean cubesAreHidden();

    public boolean childBonesAreHiddenToo();

    public void setCubesHidden(boolean var1);

    public void setHidden(boolean var1, boolean var2);

    public BoneSnapshot getInitialSnapshot();

    public String getName();
}

