/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.player.Player
 */
package com.github.tartaricacid.touhoulittlemaid.api.entity;

import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityBroom;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.mixin.accessor.LivingEntityAccessor;
import net.minecraft.world.entity.player.Player;

public interface IBroomControl {
    public static boolean keyJump(Player player) {
        if (player instanceof LivingEntityAccessor) {
            LivingEntityAccessor accessor = (LivingEntityAccessor)player;
            return accessor.tlmIsJumping();
        }
        return false;
    }

    public int getPriority();

    public boolean inControl(Player var1, EntityMaid var2);

    public void travel(Player var1, EntityMaid var2);

    public void tickRot(Player var1, EntityMaid var2);

    public static interface Factory {
        public IBroomControl create(EntityBroom var1);
    }
}

