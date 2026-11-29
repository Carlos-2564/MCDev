/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  immersive_melodies.client.animation.accessors.ModelAccessor
 *  javax.annotation.Nullable
 *  net.minecraft.world.entity.Mob
 */
package com.github.tartaricacid.touhoulittlemaid.compat.immersivemelodies.client;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.model.BedrockPart;
import immersive_melodies.client.animation.accessors.ModelAccessor;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.world.entity.Mob;

public class MaidArmsAndHeadAccessor
implements ModelAccessor<Mob> {
    private final Mob maid;
    @Nullable
    private final BedrockPart head;
    @Nullable
    private final BedrockPart hat;
    @Nullable
    private final BedrockPart leftArm;
    @Nullable
    private final BedrockPart rightArm;

    MaidArmsAndHeadAccessor(Mob maid, @Nullable BedrockPart head, @Nullable BedrockPart hat, @Nullable BedrockPart leftArm, @Nullable BedrockPart rightArm) {
        this.maid = maid;
        this.head = head;
        this.hat = hat;
        this.leftArm = leftArm;
        this.rightArm = rightArm;
    }

    public Mob getEntity() {
        return this.maid;
    }

    public float headYaw() {
        return this.getMaidHead().map(part -> Float.valueOf(part.yRot)).orElse(Float.valueOf(0.0f)).floatValue();
    }

    public void headYaw(float yaw) {
        this.getMaidHead().ifPresent(part -> {
            part.yRot = this.flipHands() ? -yaw : yaw;
        });
        this.getMaidHat().ifPresent(part -> {
            part.yRot = this.flipHands() ? -yaw : yaw;
        });
    }

    public float headPitch() {
        return this.getMaidHead().map(part -> Float.valueOf(part.xRot)).orElse(Float.valueOf(0.0f)).floatValue();
    }

    public void headPitch(float pitch) {
        this.getMaidHead().ifPresent(part -> {
            part.xRot = pitch;
        });
        this.getMaidHat().ifPresent(part -> {
            part.xRot = pitch;
        });
    }

    public float leftArmYaw() {
        return this.getMaidFlippedLeftArm().map(part -> Float.valueOf(part.yRot)).orElse(Float.valueOf(0.0f)).floatValue();
    }

    public void leftArmYaw(float yaw) {
        this.getMaidFlippedLeftArm().ifPresent(part -> {
            part.yRot = this.flipHands() ? -yaw : yaw;
        });
    }

    public float leftArmPitch() {
        return this.getMaidFlippedLeftArm().map(part -> Float.valueOf(part.xRot)).orElse(Float.valueOf(0.0f)).floatValue();
    }

    public void leftArmPitch(float pitch) {
        this.getMaidFlippedLeftArm().ifPresent(part -> {
            part.xRot = pitch;
        });
    }

    public float leftArmRoll() {
        return this.getMaidFlippedLeftArm().map(part -> Float.valueOf(part.zRot)).orElse(Float.valueOf(0.0f)).floatValue();
    }

    public void leftArmRoll(float roll) {
        this.getMaidFlippedLeftArm().ifPresent(part -> {
            part.zRot = this.flipHands() ? -roll : roll;
        });
    }

    public float rightArmYaw() {
        return this.getMaidFlippedRightArm().map(part -> Float.valueOf(part.yRot)).orElse(Float.valueOf(0.0f)).floatValue();
    }

    public void rightArmYaw(float yaw) {
        this.getMaidFlippedRightArm().ifPresent(part -> {
            part.yRot = this.flipHands() ? -yaw : yaw;
        });
    }

    public float rightArmPitch() {
        return this.getMaidFlippedRightArm().map(part -> Float.valueOf(part.xRot)).orElse(Float.valueOf(0.0f)).floatValue();
    }

    public void rightArmPitch(float pitch) {
        this.getMaidFlippedRightArm().ifPresent(part -> {
            part.xRot = pitch;
        });
    }

    public float rightArmRoll() {
        return this.getMaidFlippedRightArm().map(part -> Float.valueOf(part.zRot)).orElse(Float.valueOf(0.0f)).floatValue();
    }

    public void rightArmRoll(float roll) {
        this.getMaidFlippedRightArm().ifPresent(part -> {
            part.zRot = this.flipHands() ? -roll : roll;
        });
    }

    private Optional<BedrockPart> getMaidHead() {
        return Optional.ofNullable(this.head);
    }

    private Optional<BedrockPart> getMaidHat() {
        return Optional.ofNullable(this.hat);
    }

    private Optional<BedrockPart> getMaidFlippedLeftArm() {
        return this.flipHands() ? this.getMaidRightArm() : this.getMaidLeftArm();
    }

    private Optional<BedrockPart> getMaidFlippedRightArm() {
        return this.flipHands() ? this.getMaidLeftArm() : this.getMaidRightArm();
    }

    private Optional<BedrockPart> getMaidLeftArm() {
        return Optional.ofNullable(this.leftArm);
    }

    private Optional<BedrockPart> getMaidRightArm() {
        return Optional.ofNullable(this.rightArm);
    }
}

