/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.item;

import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityBroom;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public class ItemBroom
extends Item {
    public ItemBroom() {
        super(new Item.Properties().m_41487_(1));
    }

    public InteractionResult m_6225_(UseOnContext context) {
        if (context.m_43719_() != Direction.DOWN) {
            Level world = context.m_43725_();
            BlockPos clickedPos = new BlockPlaceContext(context).m_8083_();
            AABB boundingBox = EntityBroom.TYPE.m_20680_().m_20393_(Vec3.m_82539_((Vec3i)clickedPos));
            if (world.m_45772_(boundingBox) && world.m_45933_(null, boundingBox).isEmpty()) {
                ItemStack stack = context.m_43722_();
                if (world instanceof ServerLevel) {
                    ServerLevel serverWorld = (ServerLevel)world;
                    EntityBroom broom = (EntityBroom)EntityBroom.TYPE.m_262451_(serverWorld, stack.m_41783_(), e -> {
                        if (stack.m_41788_()) {
                            e.m_6593_(stack.m_41611_());
                        }
                    }, context.m_8083_(), MobSpawnType.SPAWN_EGG, true, true);
                    if (broom == null) {
                        return InteractionResult.FAIL;
                    }
                    if (context.m_43723_() != null) {
                        broom.setOwnerUUID(context.m_43723_().m_20148_());
                    }
                    world.m_7967_((Entity)broom);
                    world.m_6263_(null, broom.m_20185_(), broom.m_20186_(), broom.m_20189_(), SoundEvents.f_12642_, SoundSource.BLOCKS, 0.75f, 0.8f);
                }
                stack.m_41774_(1);
                return InteractionResult.m_19078_((boolean)world.f_46443_);
            }
        }
        return InteractionResult.FAIL;
    }

    public void m_7373_(ItemStack stack, @Nullable Level level, List<Component> tooltipComponents, TooltipFlag isAdvanced) {
        tooltipComponents.add((Component)Component.m_237115_((String)"tooltips.touhou_little_maid.broom.desc").m_130940_(ChatFormatting.GRAY));
    }
}

