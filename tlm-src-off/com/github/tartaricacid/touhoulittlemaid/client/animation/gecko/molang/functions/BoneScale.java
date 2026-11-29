/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.functions;

import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.functions.BoneParamFunction;
import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.struct.Vec3fStruct;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.processor.IBone;
import org.jetbrains.annotations.NotNull;

public final class BoneScale
extends BoneParamFunction {
    @Override
    protected Vec3fStruct getParam(@NotNull IBone bone) {
        return new BoneScaleStruct(bone);
    }

    private static final class BoneScaleStruct
    extends Vec3fStruct {
        private final IBone bone;

        public BoneScaleStruct(IBone bone) {
            this.bone = bone;
        }

        @Override
        protected float getX() {
            return this.bone.getScaleX();
        }

        @Override
        protected float getY() {
            return this.bone.getScaleY();
        }

        @Override
        protected float getZ() {
            return this.bone.getScaleZ();
        }
    }
}

