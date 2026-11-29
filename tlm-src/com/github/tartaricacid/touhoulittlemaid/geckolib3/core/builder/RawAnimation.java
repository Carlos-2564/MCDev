/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.builder;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.builder.ILoopType;
import java.util.Objects;

public class RawAnimation {
    public final String animationName;
    public final ILoopType loopType;

    public RawAnimation(String animationName, ILoopType loop) {
        this.animationName = animationName;
        this.loopType = loop;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RawAnimation)) {
            return false;
        }
        RawAnimation animation = (RawAnimation)obj;
        return animation.loopType == this.loopType && animation.animationName.equals(this.animationName);
    }

    public int hashCode() {
        return Objects.hash(this.animationName, this.loopType);
    }
}

