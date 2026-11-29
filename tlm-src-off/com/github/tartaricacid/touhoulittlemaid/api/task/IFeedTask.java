/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.ItemStack
 */
package com.github.tartaricacid.touhoulittlemaid.api.task;

import com.github.tartaricacid.touhoulittlemaid.api.task.IMaidTask;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public interface IFeedTask
extends IMaidTask {
    public boolean isFood(ItemStack var1, Player var2);

    public Priority getPriority(ItemStack var1, Player var2);

    public ItemStack feed(ItemStack var1, Player var2);

    public static enum Priority {
        LOWEST,
        LOW,
        HIGH,
        NONE;

    }
}

