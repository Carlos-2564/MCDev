/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction$Axis
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.ai.control.MoveControl
 *  net.minecraft.world.entity.ai.control.MoveControl$Operation
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.shapes.VoxelShape
 */
package com.github.tartaricacid.touhoulittlemaid.entity.ai.control;

import com.github.tartaricacid.touhoulittlemaid.datagen.tag.TagBlock;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public class MaidMoveControl
extends MoveControl {
    private final EntityMaid maid;

    public MaidMoveControl(EntityMaid maid) {
        super((Mob)maid);
        this.maid = maid;
    }

    public void m_8126_() {
        if (this.maid.getSwimManager().wantToSwim()) {
            if (this.maid.m_5842_() && this.maid.m_21573_().m_26571_()) {
                this.maid.m_7910_(0.0f);
                return;
            }
            double x = this.f_24975_ - this.maid.m_20185_();
            double y = this.f_24976_ - this.maid.m_20186_();
            double z = this.f_24977_ - this.maid.m_20189_();
            double sqrt = Math.sqrt(x * x + y * y + z * z);
            float yRot = (float)(Math.toDegrees(Mth.m_14136_((double)z, (double)x)) - 90.0);
            this.maid.m_146922_(this.m_24991_(this.maid.m_146908_(), yRot, 90.0f));
            this.maid.f_20883_ = this.maid.m_146908_();
            float speed = (float)(this.f_24978_ * this.maid.m_21133_(Attributes.f_22279_));
            float speedLerp = Mth.m_14179_((float)1.0f, (float)this.maid.m_6113_(), (float)speed);
            if (this.maid.getSwimManager().getSwimTarget() != null) {
                this.maid.m_21563_().m_24964_(this.maid.getSwimManager().getSwimTarget().m_252807_());
            }
            this.maid.m_7910_(speedLerp * 3.0f);
            this.maid.m_20256_(this.maid.m_20184_().m_82520_((double)speedLerp * x * 0.005, (double)speedLerp * y / sqrt * 0.25, (double)speedLerp * z * 0.005));
        } else if (this.f_24981_ == MoveControl.Operation.MOVE_TO) {
            double z;
            double y;
            this.f_24981_ = MoveControl.Operation.WAIT;
            double x = this.f_24975_ - this.f_24974_.m_20185_();
            double sqrt = x * x + (y = this.f_24976_ - this.f_24974_.m_20186_()) * y + (z = this.f_24977_ - this.f_24974_.m_20189_()) * z;
            if (sqrt < 2.5E-7) {
                this.f_24974_.m_21564_(0.0f);
                return;
            }
            float angle = 57.295776f * (float)Mth.m_14136_((double)z, (double)x) - 90.0f;
            this.f_24974_.m_146922_(this.m_24991_(this.f_24974_.m_146908_(), angle, 90.0f));
            this.f_24974_.m_7910_((float)(this.f_24978_ * this.f_24974_.m_21133_(Attributes.f_22279_)));
            BlockPos blockPos = this.f_24974_.m_20183_();
            BlockState blockState = this.f_24974_.f_19853_.m_8055_(blockPos);
            VoxelShape voxelShape = blockState.m_60812_((BlockGetter)this.f_24974_.m_9236_(), blockPos);
            if ((double)this.f_24974_.getStepHeight() < y && x * x + z * z < (double)Math.max(1.0f, this.f_24974_.m_20205_()) || !voxelShape.m_83281_() && this.f_24974_.m_20186_() < voxelShape.m_83297_(Direction.Axis.Y) + (double)blockPos.m_123342_() && !blockState.m_204336_(TagBlock.MAID_JUMP_FORBIDDEN_BLOCK)) {
                this.f_24974_.m_21569_().m_24901_();
                this.f_24981_ = MoveControl.Operation.JUMPING;
            }
        } else if (this.f_24981_ == MoveControl.Operation.JUMPING && this.f_24974_.m_20069_()) {
            this.f_24981_ = MoveControl.Operation.WAIT;
        } else {
            super.m_8126_();
        }
    }
}

