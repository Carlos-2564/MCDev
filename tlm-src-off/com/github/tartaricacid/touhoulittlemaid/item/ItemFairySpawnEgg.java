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

    public Optional<Mob> spawnOffspringFromSpawnEgg(Player player, Mob parentMob, EntityType<? extends Mob> type, ServerLevel level, Vec3 pos, ItemStack stack) {
        if (!this.spawnsEntity(stack.getTag(), type)) {
            return Optional.empty();
        }
        if (!(parentMob instanceof EntityFairy)) {
            return Optional.empty();
        }
        EntityFairy fairy = (EntityFairy)EntityFairy.TYPE.create((Level)level);
        if (fairy == null) {
            return Optional.empty();
        }
        fairy.finalizeSpawn((ServerLevelAccessor)level, level.getCurrentDifficultyAt(fairy.blockPosition()), MobSpawnType.SPAWN_EGG, null, null);
        fairy.setBaby(true);
        if (!fairy.isBaby()) {
            return Optional.empty();
        }
        fairy.moveTo(pos.x(), pos.y(), pos.z(), 0.0f, 0.0f);
        level.addFreshEntityWithPassengers((Entity)fairy);
        if (stack.hasCustomHoverName()) {
            fairy.setCustomName(stack.getHoverName());
        }
        if (!player.isCreative()) {
            stack.shrink(1);
        }
        return Optional.of(fairy);
    }
}

