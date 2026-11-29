/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.world.level.block.FenceGateBlock
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package com.github.tartaricacid.touhoulittlemaid.mixin.accessor;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.FenceGateBlock;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={FenceGateBlock.class})
public interface FenceGateBlockAccessor {
    @Final
    @Accessor(value="openSound", remap=false)
    public SoundEvent tlmOpenSound();

    @Final
    @Accessor(value="closeSound", remap=false)
    public SoundEvent tlmCloseSound();
}

