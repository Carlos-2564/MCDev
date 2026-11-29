/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  immersive_melodies.client.MelodyProgress
 *  immersive_melodies.client.MelodyProgressManager
 *  immersive_melodies.client.animation.EntityModelAnimator
 *  net.minecraft.client.Minecraft
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.Item
 */
package com.github.tartaricacid.touhoulittlemaid.compat.immersivemelodies.client;

import com.github.tartaricacid.touhoulittlemaid.client.animation.gecko.molang.CtrlBinding;
import com.github.tartaricacid.touhoulittlemaid.client.entity.GeckoMaidEntity;
import com.github.tartaricacid.touhoulittlemaid.compat.immersivemelodies.client.ImmersiveMelodiesCompat;
import com.github.tartaricacid.touhoulittlemaid.geckolib3.core.AnimatableEntity;
import immersive_melodies.client.MelodyProgress;
import immersive_melodies.client.MelodyProgressManager;
import immersive_melodies.client.animation.EntityModelAnimator;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;

public class ImmersiveMelodiesCompatInner {
    static void addInnerBinding(CtrlBinding binding) {
        binding.livingEntityVar("im_pitch", ctx -> {
            AnimatableEntity<?> patt734$temp = ctx.geoInstance();
            if (patt734$temp instanceof GeckoMaidEntity) {
                GeckoMaidEntity maid = (GeckoMaidEntity)patt734$temp;
                return Float.valueOf(maid.getImmersiveMelodiesData().pitch);
            }
            return Float.valueOf(0.0f);
        });
        binding.livingEntityVar("im_volume", ctx -> {
            AnimatableEntity<?> patt972$temp = ctx.geoInstance();
            if (patt972$temp instanceof GeckoMaidEntity) {
                GeckoMaidEntity maid = (GeckoMaidEntity)patt972$temp;
                return Float.valueOf(maid.getImmersiveMelodiesData().volume);
            }
            return Float.valueOf(0.0f);
        });
        binding.livingEntityVar("im_current", ctx -> {
            AnimatableEntity<?> patt1212$temp = ctx.geoInstance();
            if (patt1212$temp instanceof GeckoMaidEntity) {
                GeckoMaidEntity maid = (GeckoMaidEntity)patt1212$temp;
                return Float.valueOf(maid.getImmersiveMelodiesData().current);
            }
            return Float.valueOf(0.0f);
        });
        binding.livingEntityVar("im_delta", ctx -> {
            AnimatableEntity<?> patt1451$temp = ctx.geoInstance();
            if (patt1451$temp instanceof GeckoMaidEntity) {
                GeckoMaidEntity maid = (GeckoMaidEntity)patt1451$temp;
                return maid.getImmersiveMelodiesData().delta;
            }
            return 0L;
        });
        binding.livingEntityVar("im_time", ctx -> {
            AnimatableEntity<?> patt1687$temp = ctx.geoInstance();
            if (patt1687$temp instanceof GeckoMaidEntity) {
                GeckoMaidEntity maid = (GeckoMaidEntity)patt1687$temp;
                return maid.getImmersiveMelodiesData().time;
            }
            return 0L;
        });
    }

    static void updateMelodyProgress(LivingEntity entity, ImmersiveMelodiesCompat.ImmersiveMelodiesData imData) {
        Item item = EntityModelAnimator.getInstrument((Entity)entity);
        if (item != null) {
            float time = (Minecraft.getInstance().isPaused() ? 0.0f : Minecraft.getInstance().getFrameTime()) + (float)entity.tickCount;
            MelodyProgress progress = MelodyProgressManager.INSTANCE.getProgress((Entity)entity);
            progress.visualTick(time);
            imData.pitch = progress.getCurrentPitch();
            imData.volume = progress.getCurrentVolume();
            imData.current = progress.getCurrent();
            imData.delta = progress.delta();
            imData.time = progress.getTime();
        }
    }
}

