/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.atsuishio.superbwarfare.item.gun.GunItem
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.Pose
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.apache.commons.lang3.StringUtils
 *  org.jetbrains.annotations.NotNull
 */
package com.github.tartaricacid.touhoulittlemaid.compat.gun.swarfare.client;

import com.atsuishio.superbwarfare.item.gun.GunItem;
import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.condition.ConditionManager;
import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.condition.ConditionTAC;
import com.github.tartaricacid.touhoulittlemaid.client.entity.GeckoMaidEntity;
import com.github.tartaricacid.touhoulittlemaid.compat.gun.swarfare.SWarfareCompat;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.PlayState;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.builder.AnimationBuilder;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.builder.ILoopType;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.event.predicate.AnimationEvent;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.file.AnimationFile;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.resource.GeckoLibCache;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;

@OnlyIn(value=Dist.CLIENT)
public class GunGeckoAnimation {
    public static PlayState playGrenadeAnimation(AnimationEvent<GeckoMaidEntity<?>> event, InteractionHand hand) {
        if (hand == InteractionHand.MAIN_HAND) {
            return GunGeckoAnimation.playLoopAnimation(event, "tac:mainhand:grenade");
        }
        return GunGeckoAnimation.playLoopAnimation(event, "tac:offhand:grenade");
    }

    public static PlayState playGunMainAnimation(AnimationEvent<GeckoMaidEntity<?>> event, String animationName, ILoopType loopType) {
        String tacName = "tac:" + animationName;
        GeckoMaidEntity<?> animatable = event.getAnimatableEntity();
        ResourceLocation animation = animatable.getAnimationFileLocation();
        AnimationFile animationFile = GeckoLibCache.getInstance().getAnimations().get(animation);
        if (!GunGeckoAnimation.isMaidCarrying(animatable.getMaid()) && animationFile.animations().containsKey(tacName)) {
            return GunGeckoAnimation.playAnimation(event, tacName, loopType);
        }
        return GunGeckoAnimation.playAnimation(event, animationName, loopType);
    }

    public static PlayState playGunHoldAnimation(AnimationEvent<GeckoMaidEntity<?>> event, ItemStack heldItem) {
        IMaid maid = event.getAnimatableEntity().getMaid();
        if (maid == null) {
            return PlayState.STOP;
        }
        if (GunGeckoAnimation.isMaidCarrying(maid)) {
            return PlayState.STOP;
        }
        Mob entity = maid.asEntity();
        if (!(heldItem.m_41720_() instanceof GunItem)) {
            return null;
        }
        if (!entity.m_6069_() && entity.m_20089_() == Pose.SWIMMING) {
            if ((double)Math.abs(event.getLimbSwingAmount()) > 0.05) {
                return GunGeckoAnimation.getGunTypeAnimation(event, heldItem, "tac:climb:");
            }
            return GunGeckoAnimation.getGunTypeAnimation(event, heldItem, "tac:climbing:");
        }
        boolean isAim = false;
        if (entity instanceof EntityMaid) {
            long time;
            EntityMaid maidEntity = (EntityMaid)entity;
            isAim = maidEntity.isAiming();
            if (maidEntity.animationId == 3) {
                time = System.currentTimeMillis() - maidEntity.animationRecordTime;
                if (time < 2500L) {
                    if (maidEntity.shouldReset) {
                        maidEntity.shouldReset = false;
                        event.getController().shouldResetTick = true;
                        event.getController().adjustTick(0.0);
                    }
                    return GunGeckoAnimation.getGunTypeAnimation(event, heldItem, "tac:reload:");
                }
                maidEntity.animationId = 0;
                maidEntity.animationRecordTime = -1L;
            }
            if (maidEntity.animationId == 4) {
                time = System.currentTimeMillis() - maidEntity.animationRecordTime;
                if (time < 100L) {
                    if (maidEntity.shouldReset) {
                        maidEntity.shouldReset = false;
                        event.getController().shouldResetTick = true;
                        event.getController().adjustTick(0.0);
                    }
                    if (isAim) {
                        return GunGeckoAnimation.getGunTypeAnimation(event, heldItem, "tac:aim:fire:");
                    }
                    return GunGeckoAnimation.getGunTypeAnimation(event, heldItem, "tac:hold:fire:");
                }
                maidEntity.animationId = 0;
                maidEntity.animationRecordTime = -1L;
            }
        }
        if (entity.m_20096_() && entity.m_20142_()) {
            return GunGeckoAnimation.getGunTypeAnimation(event, heldItem, "tac:run:");
        }
        if (isAim) {
            return GunGeckoAnimation.getGunTypeAnimation(event, heldItem, "tac:aim:");
        }
        return GunGeckoAnimation.getGunTypeAnimation(event, heldItem, "tac:hold:");
    }

    @NotNull
    private static PlayState getGunTypeAnimation(AnimationEvent<GeckoMaidEntity<?>> event, ItemStack gun, String prefix) {
        ResourceLocation modelId = event.getAnimatableEntity().getAnimationFileLocation();
        IMaid maid = event.getAnimatableEntity().getMaid();
        if (maid == null) {
            return PlayState.STOP;
        }
        Mob entity = maid.asEntity();
        ConditionTAC condition = ConditionManager.getTAC(modelId);
        if (condition != null) {
            ItemStack stack = entity.m_21205_();
            String name = condition.doTest(stack, prefix);
            if (StringUtils.isNoneBlank((CharSequence[])new CharSequence[]{name})) {
                return GunGeckoAnimation.playAnimation(event, name, ILoopType.EDefaultLoopTypes.LOOP);
            }
        }
        if (gun.m_204117_(SWarfareCompat.PISTOL)) {
            return GunGeckoAnimation.playLoopAnimation(event, prefix + "pistol");
        }
        if (gun.m_204117_(SWarfareCompat.RPG)) {
            return GunGeckoAnimation.playLoopAnimation(event, prefix + "rpg");
        }
        return GunGeckoAnimation.playLoopAnimation(event, prefix + "rifle");
    }

    @NotNull
    private static PlayState playLoopAnimation(AnimationEvent<?> event, String animationName) {
        return GunGeckoAnimation.playAnimation(event, animationName, ILoopType.EDefaultLoopTypes.LOOP);
    }

    @NotNull
    private static PlayState playAnimation(AnimationEvent<?> event, String animationName, ILoopType loopType) {
        event.getController().setAnimation(new AnimationBuilder().addAnimation(animationName, loopType));
        return PlayState.CONTINUE;
    }

    private static boolean isMaidCarrying(IMaid maid) {
        Mob entity = maid.asEntity();
        return entity.m_20202_() instanceof Player;
    }
}

