/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.inner;

import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.IAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.InnerAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.script.ModelRendererWrapper;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityChair;
import java.util.HashMap;
import net.minecraft.resources.ResourceLocation;

public final class ChairBaseAnimation {
    public static void init() {
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/chair/passenger/hidden.js"), ChairBaseAnimation.getPassengerHidden());
        InnerAnimation.INNER_ANIMATION.put(new ResourceLocation("touhou_little_maid:animation/chair/passenger/rotation.js"), ChairBaseAnimation.getPassengerRotation());
    }

    public static IAnimation<EntityChair> getPassengerHidden() {
        return new IAnimation<EntityChair>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, EntityChair chair, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper passengerHidden = modelMap.get("passengerHidden");
                ModelRendererWrapper passengerShow = modelMap.get("passengerShow");
                if (passengerHidden != null) {
                    passengerHidden.setHidden(chair.hasPassenger());
                }
                if (passengerShow != null) {
                    passengerShow.setHidden(!chair.hasPassenger());
                }
            }
        };
    }

    public static IAnimation<EntityChair> getPassengerRotation() {
        return new IAnimation<EntityChair>(){

            @Override
            public void setRotationAngles(float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch, float scaleFactor, EntityChair chair, HashMap<String, ModelRendererWrapper> modelMap) {
                ModelRendererWrapper passengerRotationYaw = modelMap.get("passengerRotationYaw");
                ModelRendererWrapper passengerRotationPitch = modelMap.get("passengerRotationPitch");
                if (passengerRotationYaw != null) {
                    passengerRotationYaw.setRotateAngleY((chair.getPassengerYaw() - chair.getYaw()) * ((float)Math.PI / 180));
                }
                if (passengerRotationPitch != null) {
                    passengerRotationPitch.setRotateAngleX(chair.getPassengerPitch() * ((float)Math.PI / 180));
                }
            }
        };
    }
}

