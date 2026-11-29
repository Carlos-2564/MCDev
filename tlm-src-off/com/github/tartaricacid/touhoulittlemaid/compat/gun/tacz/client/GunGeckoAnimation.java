/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.tacz.guns.api.TimelessAPI
 *  com.tacz.guns.api.entity.IGunOperator
 *  com.tacz.guns.api.item.GunTabType
 *  com.tacz.guns.api.item.IGun
 *  com.tacz.guns.resource.index.CommonGunIndex
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.Pose
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  org.apache.commons.lang3.StringUtils
 *  org.jetbrains.annotations.NotNull
 */
package com.github.tartaricacid.touhoulittlemaid.compat.gun.tacz.client;

import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.condition.ConditionManager;
import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.condition.ConditionTAC;
import com.github.tartaricacid.touhoulittlemaid.client.entity.GeckoMaidEntity;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.PlayState;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.builder.AnimationBuilder;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.builder.ILoopType;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.event.predicate.AnimationEvent;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.file.AnimationFile;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.resource.GeckoLibCache;
import com.tacz.guns.api.TimelessAPI;
import com.tacz.guns.api.entity.IGunOperator;
import com.tacz.guns.api.item.GunTabType;
import com.tacz.guns.api.item.IGun;
import com.tacz.guns.resource.index.CommonGunIndex;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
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
        IGun gun = IGun.getIGunOrNull((ItemStack)heldItem);
        if (gun == null) {
            return PlayState.STOP;
        }
        Optional indexOptional = TimelessAPI.getCommonGunIndex((ResourceLocation)gun.getGunId(heldItem));
        if (indexOptional.isEmpty()) {
            return PlayState.STOP;
        }
        CommonGunIndex gunIndex = (CommonGunIndex)indexOptional.get();
        String weaponType = gunIndex.getType();
        IMaid maid = event.getAnimatableEntity().getMaid();
        if (maid == null) {
            return PlayState.STOP;
        }
        if (GunGeckoAnimation.isMaidCarrying(maid)) {
            return PlayState.STOP;
        }
        Mob entity = maid.asEntity();
        IGunOperator operator = IGunOperator.fromLivingEntity((LivingEntity)entity);
        long fireTick = operator.getSynShootCoolDown();
        if (!entity.isSwimming() && entity.getPose() == Pose.SWIMMING) {
            if ((double)Math.abs(event.getLimbSwingAmount()) > 0.05) {
                return GunGeckoAnimation.getGunTypeAnimation(event, weaponType, "tac:climb:");
            }
            if (fireTick > 0L) {
                return GunGeckoAnimation.getGunTypeAnimation(event, weaponType, "tac:climbing:fire:");
            }
            return GunGeckoAnimation.getGunTypeAnimation(event, weaponType, "tac:climbing:");
        }
        float reloadProgress = operator.getSynReloadState().getCountDown();
        if (reloadProgress > 0.0f) {
            if (reloadProgress == 1.0f) {
                event.getController().shouldResetTick = true;
                event.getController().adjustTick(0.0);
            }
            return GunGeckoAnimation.getGunTypeAnimation(event, weaponType, "tac:reload:");
        }
        float aimProgress = operator.getSynAimingProgress();
        if (aimProgress > 0.0f) {
            if (fireTick > 0L) {
                return GunGeckoAnimation.getGunTypeAnimation(event, weaponType, "tac:aim:fire:");
            }
            return GunGeckoAnimation.getGunTypeAnimation(event, weaponType, "tac:aim:");
        }
        if (entity.onGround() && entity.isSprinting()) {
            return GunGeckoAnimation.getGunTypeAnimation(event, weaponType, "tac:run:");
        }
        if (fireTick > 0L) {
            return GunGeckoAnimation.getGunTypeAnimation(event, weaponType, "tac:hold:fire:");
        }
        return GunGeckoAnimation.getGunTypeAnimation(event, weaponType, "tac:hold:");
    }

    @NotNull
    private static PlayState getGunTypeAnimation(AnimationEvent<GeckoMaidEntity<?>> event, String weaponType, String prefix) {
        ResourceLocation modelId = event.getAnimatableEntity().getAnimationFileLocation();
        IMaid maid = event.getAnimatableEntity().getMaid();
        if (maid == null) {
            return PlayState.STOP;
        }
        Mob entity = maid.asEntity();
        ConditionTAC conditionTAC = ConditionManager.getTAC(modelId);
        if (conditionTAC != null) {
            ItemStack stack = entity.getMainHandItem();
            String name = conditionTAC.doTest(stack, prefix);
            if (StringUtils.isNoneBlank((CharSequence[])new CharSequence[]{name})) {
                return GunGeckoAnimation.playAnimation(event, name, ILoopType.EDefaultLoopTypes.LOOP);
            }
        }
        if (GunGeckoAnimation.isType(weaponType, GunTabType.PISTOL)) {
            return GunGeckoAnimation.playLoopAnimation(event, prefix + "pistol");
        }
        if (GunGeckoAnimation.isType(weaponType, GunTabType.RPG)) {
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

    private static boolean isType(String type, GunTabType tabType) {
        return type.equals(tabType.name().toLowerCase(Locale.ENGLISH));
    }

    private static boolean isMaidCarrying(IMaid maid) {
        Mob entity = maid.asEntity();
        return entity.getVehicle() instanceof Player;
    }
}

