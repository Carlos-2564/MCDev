/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.ChatFormatting
 *  net.minecraft.Util
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.eventbus.api.Event
 */
package com.github.tartaricacid.touhoulittlemaid.item;

import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidAndItemTransformEvent;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.item.AbstractStoreMaidItem;
import com.github.tartaricacid.touhoulittlemaid.util.PlaceHelper;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;

public class ItemPhoto
extends AbstractStoreMaidItem {
    public ItemPhoto() {
        super(new Item.Properties().m_41487_(1));
    }

    public InteractionResult m_6225_(UseOnContext context) {
        Object t;
        Direction facing = context.m_43719_();
        Level worldIn = context.m_43725_();
        BlockPos pos = context.m_8083_();
        Player player = context.m_43723_();
        ItemStack photo = context.m_43722_();
        Vec3 clickLocation = context.m_43720_();
        if (player == null) {
            return super.m_6225_(context);
        }
        if (facing != Direction.UP || PlaceHelper.notSuitableForPlaceMaid(worldIn, pos)) {
            if (worldIn.f_46443_) {
                player.m_213846_((Component)Component.m_237115_((String)"message.touhou_little_maid.photo.not_suitable_for_place_maid"));
            }
            return InteractionResult.FAIL;
        }
        if (!ItemPhoto.hasMaidData(photo)) {
            if (worldIn.f_46443_) {
                player.m_213846_((Component)Component.m_237115_((String)"message.touhou_little_maid.photo.have_no_nbt_data"));
            }
            return InteractionResult.FAIL;
        }
        CompoundTag maidData = ItemPhoto.getMaidData(photo);
        Optional entityOptional = Util.m_137521_(EntityType.m_20637_((CompoundTag)maidData).map(type -> type.m_20615_(worldIn)), entity -> {
            if (entity instanceof EntityMaid) {
                EntityMaid maid = (EntityMaid)entity;
                MaidAndItemTransformEvent.ToMaid event = new MaidAndItemTransformEvent.ToMaid(maid, photo, maidData);
                MinecraftForge.EVENT_BUS.post((Event)event);
            }
            entity.m_20258_(maidData);
        }, () -> TouhouLittleMaid.LOGGER.warn("Skipping Entity with id {}", (Object)maidData.m_128461_("id")));
        if (entityOptional.isPresent() && (t = entityOptional.get()) instanceof EntityMaid) {
            EntityMaid maid = (EntityMaid)t;
            maid.m_6034_(clickLocation.f_82479_, clickLocation.f_82480_, clickLocation.f_82481_);
            if (!worldIn.f_46443_) {
                worldIn.m_7967_((Entity)maid);
            }
            maid.spawnExplosionParticle();
            photo.m_41774_(1);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;
    }

    public boolean m_142095_() {
        return false;
    }

    public void m_7373_(ItemStack stack, @Nullable Level worldIn, List<Component> tooltip, TooltipFlag flagIn) {
        if (!ItemPhoto.hasMaidData(stack)) {
            tooltip.add((Component)Component.m_237115_((String)"tooltips.touhou_little_maid.photo.no_data.desc").m_130940_(ChatFormatting.DARK_RED));
        }
    }
}

