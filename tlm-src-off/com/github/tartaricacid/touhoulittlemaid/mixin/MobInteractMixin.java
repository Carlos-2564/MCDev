/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.NonNullList
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package com.github.tartaricacid.touhoulittlemaid.mixin;

import com.github.tartaricacid.touhoulittlemaid.compat.immersivemelodies.server.ImmersiveMelodiesServerCompat;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.core.NonNullList;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value={Mob.class}, priority=999)
public class MobInteractMixin {
    @Shadow
    @Final
    private NonNullList<ItemStack> handItems;

    @Inject(method={"interact"}, at={@At(value="HEAD")}, cancellable=true)
    private void touhouLittleMaid$RightClick(Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResult> cir) {
        MobInteractMixin mobInteractMixin = this;
        if (!(mobInteractMixin instanceof EntityMaid)) {
            return;
        }
        EntityMaid maid = (EntityMaid)((Object)mobInteractMixin);
        if (hand != InteractionHand.MAIN_HAND) {
            return;
        }
        if (!maid.isOwnedBy((LivingEntity)player)) {
            return;
        }
        for (ItemStack handItem : this.handItems) {
            if (!ImmersiveMelodiesServerCompat.isInstrumentItem(handItem)) continue;
            InteractionResult result = maid.mobInteract(player, hand);
            if (result.consumesAction()) {
                cir.setReturnValue((Object)result);
            }
            return;
        }
    }
}

