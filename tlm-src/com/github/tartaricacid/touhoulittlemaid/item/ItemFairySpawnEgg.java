/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.ServerLevelAccessor
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.common.ForgeSpawnEggItem
 */
package com.github.tartaricacid.touhoulittlemaid.item;

import com.github.tartaricacid.touhoulittlemaid.entity.monster.EntityFairy;
import java.util.Optional;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeSpawnEggItem;

public class ItemFairySpawnEgg
extends ForgeSpawnEggItem {
    public ItemFairySpawnEgg() {
        super(() -> EntityFairy.TYPE, 0xFFFFFF, 0xFFFFFF, new Item.Properties());
    }

    public Optional<Mob> m_43215_(Player player, Mob parentMob, EntityType<? extends Mob> type, ServerLevel level, Vec3 pos, ItemStack stack) {
        if (!this.m_43230_(stack.m_41783_(), type)) {
            return Optional.empty();
        }
        if (!(parentMob instanceof EntityFairy)) {
            return Optional.empty();
        }
        EntityFairy fairy = (EntityFairy)EntityFairy.TYPE.m_20615_((Level)level);
        if (fairy == null) {
            return Optional.empty();
        }
        fairy.m_6518_((ServerLevelAccessor)level, level.m_6436_(fairy.m_20183_()), MobSpawnType.SPAWN_EGG, null, null);
        fairy.m_6863_(true);
        if (!fairy.m_6162_()) {
            return Optional.empty();
        }
        fairy.m_7678_(pos.m_7096_(), pos.m_7098_(), pos.m_7094_(), 0.0f, 0.0f);
        level.m_47205_((Entity)fairy);
        if (stack.m_41788_()) {
            fairy.m_6593_(stack.m_41786_());
        }
        if (!player.m_7500_()) {
            stack.m_41774_(1);
        }
        return Optional.of(fairy);
    }
}

