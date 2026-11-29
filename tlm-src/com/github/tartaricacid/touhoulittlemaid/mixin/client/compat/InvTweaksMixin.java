/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  invtweaks.events.ClientEvents
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraftforge.client.event.ScreenEvent$Init$Post
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package com.github.tartaricacid.touhoulittlemaid.mixin.client.compat;

import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.AbstractMaidContainerGui;
import invtweaks.events.ClientEvents;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.client.event.ScreenEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={ClientEvents.class})
public class InvTweaksMixin {
    @Inject(method={"onScreenEventInit"}, at={@At(value="HEAD")}, remap=false, cancellable=true)
    private static void onScreenEventInit(ScreenEvent.Init.Post event, CallbackInfo ci) {
        Screen screen = event.getScreen();
        if (screen instanceof AbstractMaidContainerGui) {
            ci.cancel();
        }
    }
}

