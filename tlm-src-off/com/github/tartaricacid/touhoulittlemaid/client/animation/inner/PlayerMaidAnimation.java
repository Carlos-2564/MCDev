/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Mob
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.inner;

import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.IAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.InnerAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.script.GlWrapper;
import com.github.tartaricacid.touhoulittlemaid.client.animation.script.ModelRendererWrapper;
import java.util.HashMap;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Mob;

public final class PlayerMaidAnimation {
    private static final float[] FIXED_HAND_ROTATION = new float[]{0.0f, 0.0f, 0.0f};

    public static void init() {
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/player/arm/default.js"), PlayerMaidAnimation.getPlayerArmDefault());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/maid/player/sit/default.js"), PlayerMaidAnimation.getPlayerSitDefault());
    }

    public static IAnimation<Mob> getPlayerArmDefault() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                float[] rotation;
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper armLeft = modelMap.get("armLeft");
                ModelRendererWrapper armRight = modelMap.get("armRight");
                double f1 = 1.0 - Math.pow(1.0 - (double)mob.attackAnim, 4.0);
                double f2 = Math.sin(f1 * Math.PI);
                double f3 = Math.sin((double)mob.attackAnim * Math.PI) * -0.7 * 0.75;
                if (armLeft != null) {
                    if (maid.isSitInJoyBlock()) {
                        armLeft.setRotateAngleX(-1.8f);
                    } else if (PlayerMaidAnimation.isHoldTrolley()) {
                        armLeft.setRotateAngleX(0.5f);
                        armLeft.setRotateAngleY(0.0f);
                        armLeft.setRotateAngleZ(-0.395f);
                    } else if (PlayerMaidAnimation.isHoldVehicle()) {
                        rotation = PlayerMaidAnimation.getLeftHandRotation();
                        armLeft.setRotateAngleX(rotation[0]);
                        armLeft.setRotateAngleY(rotation[1]);
                        armLeft.setRotateAngleZ(rotation[2]);
                    } else {
                        armLeft.setRotateAngleX((float)(-Math.cos((double)limbSwing * 0.67) * 0.7 * (double)limbSwingAmount));
                        armLeft.setRotateAngleY(0.0f);
                        armLeft.setRotateAngleZ((float)(Math.cos((double)ageInTicks * 0.05) * 0.025 - 0.05));
                        if ((double)mob.attackAnim > 0.0 && PlayerMaidAnimation.isSwingLeftHand(mob)) {
                            armLeft.setRotateAngleX((float)((double)armLeft.getRotateAngleX() - (f2 * 1.2 + f3)));
                            armLeft.setRotateAngleZ((float)((double)armLeft.getRotateAngleZ() + Math.sin((double)mob.attackAnim * Math.PI) * -0.4));
                        }
                        if (mob.isUsingItem() && mob.getUsedItemHand() == InteractionHand.OFF_HAND) {
                            armLeft.setRotateAngleX((float)((double)armLeft.getInitRotateAngleX() - 1.3962634015954636));
                            armLeft.setRotateAngleY((float)((double)armLeft.getInitRotateAngleY() + 0.4363323129985824));
                        }
                    }
                }
                if (armRight != null) {
                    if (maid.isSitInJoyBlock()) {
                        armRight.setRotateAngleX(-1.8f);
                    } else if (PlayerMaidAnimation.isHoldVehicle()) {
                        rotation = PlayerMaidAnimation.getRightHandRotation();
                        armRight.setRotateAngleX(rotation[0]);
                        armRight.setRotateAngleY(rotation[1]);
                        armRight.setRotateAngleZ(rotation[2]);
                    } else {
                        armRight.setRotateAngleX((float)(Math.cos((double)limbSwing * 0.67) * 0.7 * (double)limbSwingAmount));
                        armRight.setRotateAngleY(0.0f);
                        armRight.setRotateAngleZ((float)(-Math.cos((double)ageInTicks * 0.05) * 0.025 + 0.05));
                        if ((double)mob.attackAnim > 0.0 && !PlayerMaidAnimation.isSwingLeftHand(mob)) {
                            armRight.setRotateAngleX((float)((double)armRight.getRotateAngleX() - (f2 * 1.2 + f3)));
                            armRight.setRotateAngleZ((float)((double)armRight.getRotateAngleZ() + Math.sin((double)mob.attackAnim * Math.PI) * -0.4));
                        }
                        if (mob.isUsingItem() && mob.getUsedItemHand() == InteractionHand.MAIN_HAND) {
                            armRight.setRotateAngleX((float)((double)armRight.getInitRotateAngleX() - 1.3962634015954636));
                            armRight.setRotateAngleY((float)((double)armRight.getInitRotateAngleY() - 0.3490658503988659));
                        }
                    }
                }
            }
        };
    }

    public static IAnimation<Mob> getPlayerSitDefault() {
        return new IAnimation<Mob>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, Mob mob, HashMap<String, ModelRendererWrapper> modelMap) {
                IMaid maid = IMaid.convert(mob);
                if (maid == null) {
                    return;
                }
                ModelRendererWrapper head = modelMap.get("head");
                ModelRendererWrapper legLeft = modelMap.get("legLeft");
                ModelRendererWrapper legRight = modelMap.get("legRight");
                ModelRendererWrapper armLeft = modelMap.get("armLeft");
                ModelRendererWrapper armRight = modelMap.get("armRight");
                if (head != null) {
                    head.setOffsetY(0.0f);
                }
                if (PlayerMaidAnimation.isPassengerMarisaBroom()) {
                    PlayerMaidAnimation.playerRidingBroomPosture(head, armLeft, armRight, legLeft, legRight);
                } else if (mob.isPassenger()) {
                    PlayerMaidAnimation.playerRidingPosture(legLeft, legRight);
                } else if (maid.isMaidInSittingPose()) {
                    PlayerMaidAnimation.playerSittingPosture(armLeft, armRight, legLeft, legRight);
                }
            }
        };
    }

    private static void playerRidingPosture(ModelRendererWrapper legLeft, ModelRendererWrapper legRight) {
        if (legLeft != null) {
            legLeft.setRotateAngleX(-1.4f);
            legLeft.setRotateAngleY(-0.4f);
        }
        if (legRight != null) {
            legRight.setRotateAngleX(-1.4f);
            legRight.setRotateAngleY(0.4f);
        }
        GlWrapper.translate(0.0, 0.3, 0.0);
    }

    private static void playerSittingPosture(ModelRendererWrapper armLeft, ModelRendererWrapper armRight, ModelRendererWrapper legLeft, ModelRendererWrapper legRight) {
        if (armLeft != null) {
            armLeft.setRotateAngleX(-0.798f);
            armLeft.setRotateAngleZ(0.274f);
        }
        if (armRight != null) {
            armRight.setRotateAngleX(-0.798f);
            armRight.setRotateAngleZ(-0.274f);
        }
        PlayerMaidAnimation.ridingPosture(legLeft, legRight);
    }

    private static void playerRidingBroomPosture(ModelRendererWrapper head, ModelRendererWrapper armLeft, ModelRendererWrapper armRight, ModelRendererWrapper legLeft, ModelRendererWrapper legRight) {
        PlayerMaidAnimation.sittingPosture(armLeft, armRight, legLeft, legRight);
        if (head != null) {
            head.setRotateAngleX((float)((double)head.getRotateAngleX() - 0.5235987755982988));
            head.setOffsetY(0.0625f);
        }
        GlWrapper.rotate(30.0, 1.0, 0.0, 0.0);
        GlWrapper.translate(0.0, -0.45, -0.3);
    }

    private static void ridingPosture(ModelRendererWrapper legLeft, ModelRendererWrapper legRight) {
        if (legLeft != null) {
            legLeft.setRotateAngleX(-1.134f);
            legLeft.setRotateAngleZ(-0.262f);
        }
        if (legRight != null) {
            legRight.setRotateAngleX(-1.134f);
            legRight.setRotateAngleZ(0.262f);
        }
        GlWrapper.translate(0.0, 0.3, 0.0);
    }

    private static void sittingPosture(ModelRendererWrapper armLeft, ModelRendererWrapper armRight, ModelRendererWrapper legLeft, ModelRendererWrapper legRight) {
        if (armLeft != null) {
            armLeft.setRotateAngleX(-0.798f);
            armLeft.setRotateAngleZ(0.274f);
        }
        if (armRight != null) {
            armRight.setRotateAngleX(-0.798f);
            armRight.setRotateAngleZ(-0.274f);
        }
        PlayerMaidAnimation.ridingPosture(legLeft, legRight);
    }

    private static boolean isSwingLeftHand(Mob maid) {
        return maid.swingingArm == InteractionHand.OFF_HAND;
    }

    @Deprecated
    private static boolean isPassengerMarisaBroom() {
        return false;
    }

    @Deprecated
    private static boolean isHoldTrolley() {
        return false;
    }

    @Deprecated
    private static boolean isHoldVehicle() {
        return false;
    }

    @Deprecated
    private static float[] getLeftHandRotation() {
        return FIXED_HAND_ROTATION;
    }

    @Deprecated
    private static float[] getRightHandRotation() {
        return FIXED_HAND_ROTATION;
    }
}

