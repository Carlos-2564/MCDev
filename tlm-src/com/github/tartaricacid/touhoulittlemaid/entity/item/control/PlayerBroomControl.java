/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.phys.Vec3
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.entity.item.control;

import com.github.tartaricacid.touhoulittlemaid.api.entity.IBroomControl;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityBroom;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class PlayerBroomControl
implements IBroomControl {
    private final EntityBroom broom;
    private float FCMP_THRE = 1.0E-4f;

    public PlayerBroomControl(EntityBroom broom) {
        this.broom = broom;
    }

    @Override
    public int getPriority() {
        return 0;
    }

    @Override
    public boolean inControl(Player player, @Nullable EntityMaid maid) {
        return true;
    }

    @Override
    public void travel(Player player, EntityMaid maid) {
        boolean hasInput;
        boolean keyForward = player.f_20902_ > this.FCMP_THRE;
        boolean keyBack = player.f_20902_ < -this.FCMP_THRE;
        boolean keyLeft = player.f_20900_ > this.FCMP_THRE;
        boolean keyRight = player.f_20900_ < -this.FCMP_THRE;
        boolean keySneak = player.m_6144_();
        boolean keyJump = IBroomControl.keyJump(player);
        Vec3 currentMotion = this.broom.m_20184_();
        boolean bl = hasInput = keyForward || keyBack || keyLeft || keyRight || keyJump || keySneak;
        if (hasInput) {
            float strafe = player.f_20900_ * 0.2f;
            float vertical = 0.0f;
            if (keyJump) {
                vertical = 0.25f;
            } else if (keySneak) {
                vertical = -0.2f;
            } else if (keyForward) {
                vertical = -(player.m_146909_() - 10.0f) / 360.0f;
            }
            float forward = keyForward ? player.f_20902_ * 0.375f : player.f_20902_ * 0.2f;
            double playerSpeed = player.m_21133_(Attributes.f_22279_);
            double speed = Math.max(playerSpeed - 0.1, 0.0) * 2.5 + 0.1;
            Vec3 targetMotion = new Vec3((double)strafe, (double)vertical, (double)forward).m_82490_(speed * 20.0);
            targetMotion = targetMotion.m_82524_((float)((double)(-this.broom.m_146908_()) * Math.PI / 180.0));
            Vec3 newMotion = currentMotion.m_165921_(targetMotion, 0.25);
            this.broom.m_20256_(newMotion);
        } else {
            this.broom.m_20256_(currentMotion.m_82490_(0.75));
        }
    }

    @Override
    public void tickRot(Player player, EntityMaid maid) {
        this.broom.f_20883_ = this.broom.f_20885_ = this.broom.m_146908_();
        this.broom.f_19859_ = this.broom.f_20885_;
        this.broom.m_19915_(player.m_146908_(), player.m_146909_());
    }
}

