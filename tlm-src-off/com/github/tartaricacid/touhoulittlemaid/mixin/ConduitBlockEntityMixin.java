/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.ConduitBlockEntity
 *  net.minecraft.world.phys.AABB
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.github.tartaricacid.touhoulittlemaid.mixin;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.ConduitBlockEntity;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ConduitBlockEntity.class})
public class ConduitBlockEntityMixin {
    @Inject(method={"applyEffects(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Ljava/util/List;)V"}, at={@At(value="HEAD")})
    private static void touhouLittleMaid$ApplyEffects(Level level, BlockPos pos, List<BlockPos> positions, CallbackInfo ci) {
        int distance = positions.size() / 7 * 16;
        AABB aabb = new AABB(pos).inflate((double)distance).expandTowards(0.0, (double)level.getHeight(), 0.0);
        List list = level.getEntitiesOfClass(EntityMaid.class, aabb);
        for (EntityMaid maid : list) {
            if (!pos.closerThan((Vec3i)maid.blockPosition(), (double)distance) || !maid.isInWaterOrRain()) continue;
            maid.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 260, 0, true, true));
        }
    }
}

