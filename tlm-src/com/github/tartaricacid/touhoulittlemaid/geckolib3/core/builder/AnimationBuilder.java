/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 */
package com.github.tartaricacid.touhoulittlemaid.geckolib3.core.builder;

import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.builder.ILoopType;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.builder.RawAnimation;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.List;

public class AnimationBuilder {
    private final List<RawAnimation> animationList = new ObjectArrayList();

    public AnimationBuilder addAnimation(String animationName, ILoopType loopType) {
        this.animationList.add(new RawAnimation(animationName, loopType));
        return this;
    }

    public AnimationBuilder addAnimation(String animationName) {
        this.animationList.add(new RawAnimation(animationName, null));
        return this;
    }

    public AnimationBuilder addRepeatingAnimation(String animationName, int timesToRepeat) {
        assert (timesToRepeat > 0);
        for (int i = 0; i < timesToRepeat; ++i) {
            this.addAnimation(animationName, ILoopType.EDefaultLoopTypes.PLAY_ONCE);
        }
        return this;
    }

    public AnimationBuilder playOnce(String animationName) {
        return this.addAnimation(animationName, ILoopType.EDefaultLoopTypes.PLAY_ONCE);
    }

    public AnimationBuilder loop(String animationName) {
        return this.addAnimation(animationName, ILoopType.EDefaultLoopTypes.LOOP);
    }

    public AnimationBuilder playAndHold(String animationName) {
        return this.addAnimation(animationName, ILoopType.EDefaultLoopTypes.HOLD_ON_LAST_FRAME);
    }

    public AnimationBuilder clearAnimations() {
        this.animationList.clear();
        return this;
    }

    public List<RawAnimation> getRawAnimationList() {
        return this.animationList;
    }
}

