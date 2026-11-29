/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Util
 *  net.minecraft.world.entity.player.Player
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.github.tartaricacid.touhoulittlemaid.mixin;

import com.github.tartaricacid.touhoulittlemaid.api.mixin.IPlayerMixin;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityBroom;
import net.minecraft.Util;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Player.class})
public class PlayerMixin
implements IPlayerMixin {
    @Unique
    private long removeVehicleTimestamp = -1L;

    @Inject(method={"removeVehicle()V"}, at={@At(value="HEAD")})
    private void tlmRemoveVehicle(CallbackInfo ci) {
        this.removeVehicleTimestamp = Util.getMillis();
    }

    @Override
    public boolean tlmInRemoveVehicleCooldown() {
        return Util.getMillis() - this.removeVehicleTimestamp < 3000L;
    }

    @Inject(method={"wantsToStopRiding()Z"}, at={@At(value="HEAD")}, cancellable=true)
    private void tlmWantsToStopRiding(CallbackInfoReturnable<Boolean> cir) {
        Player player = (Player)this;
        if (player.isShiftKeyDown() && player.getVehicle() instanceof EntityBroom) {
            cir.setReturnValue((Object)false);
        }
    }
}

