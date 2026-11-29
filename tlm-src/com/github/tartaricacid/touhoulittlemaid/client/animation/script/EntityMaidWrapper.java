/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraftforge.registries.ForgeRegistries
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.script;

import com.github.tartaricacid.touhoulittlemaid.api.animation.IMaidData;
import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.client.animation.script.WorldWrapper;
import com.github.tartaricacid.touhoulittlemaid.util.BiomeCacheUtil;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.registries.ForgeRegistries;

public final class EntityMaidWrapper
implements IMaidData {
    private final WorldWrapper world = new WorldWrapper();
    private final float[] handRotation = new float[]{0.0f, 0.0f, 0.0f};
    private float swingProgress;
    private boolean isRiding;
    private IMaid maid;

    public void setData(IMaid maid, float swingProgress, boolean isRiding) {
        this.maid = maid;
        this.swingProgress = swingProgress;
        this.isRiding = isRiding;
        this.world.setData(maid.asEntity().m_9236_());
    }

    public void clearData() {
        this.maid = null;
        this.world.clearData();
    }

    @Override
    public WorldWrapper getWorld() {
        return this.world;
    }

    @Override
    public String getTask() {
        return this.maid.getTask().getUid().toString();
    }

    @Override
    public boolean hasHelmet() {
        return this.maid.hasHelmet();
    }

    @Override
    public String getHelmet() {
        ResourceLocation res = ForgeRegistries.ITEMS.getKey((Object)this.maid.asEntity().m_6844_(EquipmentSlot.HEAD).m_41720_());
        if (res != null) {
            return res.toString();
        }
        return "";
    }

    @Override
    public boolean hasChestPlate() {
        return this.maid.hasChestPlate();
    }

    @Override
    public String getChestPlate() {
        ResourceLocation res = ForgeRegistries.ITEMS.getKey((Object)this.maid.asEntity().m_6844_(EquipmentSlot.CHEST).m_41720_());
        if (res != null) {
            return res.toString();
        }
        return "";
    }

    @Override
    public boolean hasLeggings() {
        return this.maid.hasLeggings();
    }

    @Override
    public String getLeggings() {
        ResourceLocation res = ForgeRegistries.ITEMS.getKey((Object)this.maid.asEntity().m_6844_(EquipmentSlot.LEGS).m_41720_());
        if (res != null) {
            return res.toString();
        }
        return "";
    }

    @Override
    public boolean hasBoots() {
        return this.maid.hasBoots();
    }

    @Override
    public String getBoots() {
        ResourceLocation res = ForgeRegistries.ITEMS.getKey((Object)this.maid.asEntity().m_6844_(EquipmentSlot.FEET).m_41720_());
        if (res != null) {
            return res.toString();
        }
        return "";
    }

    @Override
    public boolean hasItemMainhand() {
        return this.maid.asEntity().m_21205_().m_41619_();
    }

    @Override
    public String getItemMainhand() {
        ResourceLocation res = ForgeRegistries.ITEMS.getKey((Object)this.maid.asEntity().m_21205_().m_41720_());
        if (res != null) {
            return res.toString();
        }
        return "";
    }

    @Override
    public boolean hasItemOffhand() {
        return this.maid.asEntity().m_21206_().m_41619_();
    }

    @Override
    public String getItemOffhand() {
        ResourceLocation res = ForgeRegistries.ITEMS.getKey((Object)this.maid.asEntity().m_21206_().m_41720_());
        if (res != null) {
            return res.toString();
        }
        return "";
    }

    @Override
    public boolean isBegging() {
        return this.maid.isBegging();
    }

    @Override
    public boolean isSwingingArms() {
        return this.maid.isSwingingArms();
    }

    @Override
    public boolean isRiding() {
        return this.isRiding;
    }

    @Override
    public boolean isSitting() {
        return this.maid.isMaidInSittingPose();
    }

    @Override
    public boolean hasBackpack() {
        return this.maid.hasBackpack();
    }

    @Override
    @Deprecated
    public int getBackpackLevel() {
        return 0;
    }

    @Override
    public boolean inWater() {
        return this.maid.asEntity().m_20069_();
    }

    @Override
    public boolean inRain() {
        return this.maid.asEntity().m_9236_().m_46758_(this.maid.asEntity().m_20183_());
    }

    @Override
    public boolean isSwingLeftHand() {
        return this.maid.asEntity().f_20912_ == InteractionHand.OFF_HAND;
    }

    @Override
    public float getSwingProgress() {
        return this.swingProgress;
    }

    @Override
    public float getHealth() {
        return this.maid.asEntity().m_21223_();
    }

    @Override
    public float getMaxHealth() {
        return this.maid.asEntity().m_21233_();
    }

    @Override
    public double getArmorValue() {
        return this.maid.asEntity().m_21133_(Attributes.f_22284_);
    }

    @Override
    public boolean onHurt() {
        return this.maid.asEntity().f_20916_ > 0;
    }

    @Override
    public boolean isSleep() {
        return this.maid.asEntity().m_5803_();
    }

    @Override
    public int getFavorability() {
        return this.maid.getFavorability();
    }

    @Override
    public long getSeed() {
        return Math.abs(this.maid.asEntity().m_20148_().getLeastSignificantBits());
    }

    @Override
    public String getAtBiome() {
        ResourceLocation res = ForgeRegistries.BIOMES.getKey((Object)BiomeCacheUtil.getCacheBiome((Entity)this.maid.asEntity()));
        if (res != null) {
            return res.m_135815_();
        }
        return "";
    }

    @Override
    public boolean isOnGround() {
        return !this.maid.asEntity().m_20096_();
    }

    @Override
    @Deprecated
    public String getAtBiomeTemp() {
        return this.maid.getAtBiomeTemp();
    }

    @Override
    @Deprecated
    public boolean hasSasimono() {
        return false;
    }

    @Override
    @Deprecated
    public boolean isHoldTrolley() {
        return false;
    }

    @Override
    @Deprecated
    public boolean isRidingMarisaBroom() {
        return false;
    }

    @Override
    public boolean isRidingPlayer() {
        return this.maid.asEntity().m_20202_() instanceof Player;
    }

    @Override
    @Deprecated
    public boolean isHoldVehicle() {
        return false;
    }

    @Override
    @Deprecated
    public boolean isPortableAudioPlay() {
        return false;
    }

    @Override
    @Deprecated
    public float[] getLeftHandRotation() {
        return this.handRotation;
    }

    @Override
    @Deprecated
    public float[] getRightHandRotation() {
        return this.handRotation;
    }

    @Override
    @Deprecated
    public int getDim() {
        return this.maid.getDim();
    }
}

