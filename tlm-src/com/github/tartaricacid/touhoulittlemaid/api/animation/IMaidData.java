/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.api.animation;

import com.github.tartaricacid.touhoulittlemaid.api.animation.IEntityData;

public interface IMaidData
extends IEntityData {
    public String getTask();

    public boolean hasHelmet();

    public String getHelmet();

    public boolean hasChestPlate();

    public String getChestPlate();

    public boolean hasLeggings();

    public String getLeggings();

    public boolean hasBoots();

    public String getBoots();

    public boolean hasItemMainhand();

    public String getItemMainhand();

    public boolean hasItemOffhand();

    public String getItemOffhand();

    public boolean isBegging();

    public boolean isSwingingArms();

    public boolean isRiding();

    public boolean isSitting();

    public boolean hasBackpack();

    public int getBackpackLevel();

    public boolean inWater();

    public boolean inRain();

    public String getAtBiome();

    public boolean isSwingLeftHand();

    public float getSwingProgress();

    public float getHealth();

    public float getMaxHealth();

    public double getArmorValue();

    public boolean onHurt();

    public boolean isSleep();

    public int getFavorability();

    public boolean isOnGround();

    @Deprecated
    public boolean hasSasimono();

    @Deprecated
    public boolean isHoldTrolley();

    @Deprecated
    public boolean isRidingMarisaBroom();

    @Deprecated
    public boolean isHoldVehicle();

    @Deprecated
    public boolean isPortableAudioPlay();

    @Deprecated
    public float[] getLeftHandRotation();

    @Deprecated
    public float[] getRightHandRotation();

    @Deprecated
    public String getAtBiomeTemp();

    @Deprecated
    public boolean isRidingPlayer();
}

