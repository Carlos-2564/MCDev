/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.ChatFormatting
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Vec3i
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.schedule.Activity
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.Level
 */
package com.github.tartaricacid.touhoulittlemaid.item;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitSounds;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.schedule.Activity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class ItemKappaCompass
extends Item {
    public ItemKappaCompass() {
        super(new Item.Properties().stacksTo(1));
    }

    public static void addPoint(Activity activity, BlockPos pos, ItemStack compass) {
        CompoundTag tag = compass.getOrCreateTagElement("KappaCompassData");
        tag.put(activity.getName(), (Tag)NbtUtils.writeBlockPos((BlockPos)pos));
    }

    public static void addDimension(ResourceLocation dimension, ItemStack compass) {
        CompoundTag tag = compass.getOrCreateTagElement("KappaCompassData");
        tag.putString("Dimension", dimension.toString());
    }

    @Nullable
    public static BlockPos getPoint(Activity activity, ItemStack compass) {
        CompoundTag tag = compass.getTagElement("KappaCompassData");
        if (tag != null) {
            String name = activity.getName();
            if (tag.contains(name, 10)) {
                return NbtUtils.readBlockPos((CompoundTag)tag.getCompound(name));
            }
            name = Activity.IDLE.getName();
            if (tag.contains(name, 10)) {
                return NbtUtils.readBlockPos((CompoundTag)tag.getCompound(name));
            }
            name = Activity.WORK.getName();
            if (tag.contains(name, 10)) {
                return NbtUtils.readBlockPos((CompoundTag)tag.getCompound(name));
            }
        }
        return null;
    }

    @Nullable
    public static ResourceLocation getDimension(ItemStack compass) {
        CompoundTag tag = compass.getTagElement("KappaCompassData");
        if (tag != null) {
            return new ResourceLocation(tag.getString("Dimension"));
        }
        return null;
    }

    public static int getRecordCount(ItemStack compass) {
        CompoundTag tag = compass.getTagElement("KappaCompassData");
        int count = 0;
        if (tag != null) {
            if (tag.contains(Activity.WORK.getName(), 10)) {
                ++count;
            }
            if (tag.contains(Activity.IDLE.getName(), 10)) {
                ++count;
            }
            if (tag.contains(Activity.REST.getName(), 10)) {
                ++count;
            }
        }
        return count;
    }

    public static boolean hasKappaCompassData(ItemStack compass) {
        return compass.getTagElement("KappaCompassData") != null;
    }

    public InteractionResult interactLivingEntity(ItemStack compass, Player player, LivingEntity livingEntity, InteractionHand hand) {
        if (livingEntity instanceof EntityMaid) {
            EntityMaid maid = (EntityMaid)livingEntity;
            if (!maid.level.isClientSide) {
                if (player.isDiscrete()) {
                    maid.getSchedulePos().clear(maid);
                    player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.maid_clear"));
                    player.level.playSound(null, player.blockPosition(), (SoundEvent)InitSounds.COMPASS_POINT.get(), SoundSource.PLAYERS, 0.8f, 1.5f);
                    return InteractionResult.SUCCESS;
                }
                CompoundTag tag = compass.getTagElement("KappaCompassData");
                ResourceLocation dimension = ItemKappaCompass.getDimension(compass);
                if (tag != null || dimension != null) {
                    if (!maid.level.dimension().location().equals((Object)dimension)) {
                        player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.maid_dimension_check"));
                        return InteractionResult.CONSUME;
                    }
                    maid.getSchedulePos().setDimension(dimension);
                    BlockPos point = ItemKappaCompass.getPoint(Activity.WORK, compass);
                    if (point != null) {
                        maid.getSchedulePos().setWorkPos(point);
                    }
                    if ((point = ItemKappaCompass.getPoint(Activity.IDLE, compass)) != null) {
                        maid.getSchedulePos().setIdlePos(point);
                    }
                    if ((point = ItemKappaCompass.getPoint(Activity.REST, compass)) != null) {
                        maid.getSchedulePos().setSleepPos(point);
                    }
                    maid.getSchedulePos().setConfigured(true);
                    maid.getSchedulePos().restrictTo(maid);
                    player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.maid_write"));
                    player.level.playSound(null, player.blockPosition(), (SoundEvent)InitSounds.COMPASS_POINT.get(), SoundSource.PLAYERS, 0.8f, 1.5f);
                    return InteractionResult.SUCCESS;
                }
                player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.no_data"));
                return InteractionResult.CONSUME;
            }
        }
        return super.interactLivingEntity(compass, player, livingEntity, hand);
    }

    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        ItemStack compass = context.getItemInHand();
        BlockPos clickedPos = context.getClickedPos();
        if (player == null || context.getLevel().isClientSide) {
            return super.useOn(context);
        }
        if (player.isDiscrete()) {
            compass.removeTagKey("KappaCompassData");
            player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.clear"));
        } else {
            ResourceLocation dimension = ItemKappaCompass.getDimension(compass);
            int recordCount = ItemKappaCompass.getRecordCount(compass);
            if (recordCount >= 3) {
                player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.full"));
            } else if (recordCount == 2) {
                BlockPos idlePos = ItemKappaCompass.getPoint(Activity.IDLE, compass);
                if (idlePos != null && idlePos.distSqr((Vec3i)clickedPos) > 4096.0) {
                    player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.far_away"));
                    return super.useOn(context);
                }
                if (dimension != null && !player.level.dimension().location().equals((Object)dimension)) {
                    player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.diff_dimension"));
                    return super.useOn(context);
                }
                ItemKappaCompass.addPoint(Activity.REST, clickedPos, compass);
                player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.sleep", (Object[])new Object[]{clickedPos.getX(), clickedPos.getY(), clickedPos.getZ()}));
            } else if (recordCount == 1) {
                BlockPos workPos = ItemKappaCompass.getPoint(Activity.WORK, compass);
                if (workPos != null && workPos.distSqr((Vec3i)clickedPos) > 4096.0) {
                    player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.far_away"));
                    return super.useOn(context);
                }
                if (dimension != null && !player.level.dimension().location().equals((Object)dimension)) {
                    player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.diff_dimension"));
                    return super.useOn(context);
                }
                ItemKappaCompass.addPoint(Activity.IDLE, clickedPos, compass);
                player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.idle", (Object[])new Object[]{clickedPos.getX(), clickedPos.getY(), clickedPos.getZ()}));
            } else {
                ItemKappaCompass.addPoint(Activity.WORK, clickedPos, compass);
                player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.work", (Object[])new Object[]{clickedPos.getX(), clickedPos.getY(), clickedPos.getZ()}));
            }
            ItemKappaCompass.addDimension(player.level.dimension().location(), compass);
        }
        player.level.playSound(null, player.blockPosition(), (SoundEvent)InitSounds.COMPASS_POINT.get(), SoundSource.PLAYERS, 0.8f, 1.5f);
        return InteractionResult.SUCCESS;
    }

    public void appendHoverText(ItemStack stack, @Nullable Level pLevel, List<Component> components, TooltipFlag pIsAdvanced) {
        if (ItemKappaCompass.hasKappaCompassData(stack)) {
            ResourceLocation dimension = ItemKappaCompass.getDimension(stack);
            BlockPos workPos = ItemKappaCompass.getPoint(Activity.WORK, stack);
            BlockPos idlePos = ItemKappaCompass.getPoint(Activity.IDLE, stack);
            BlockPos sleepPos = ItemKappaCompass.getPoint(Activity.REST, stack);
            if (dimension != null) {
                components.add((Component)Component.translatable((String)"tooltips.touhou_little_maid.fox_scroll.dimension", (Object[])new Object[]{dimension.toString()}).withStyle(ChatFormatting.GOLD));
            }
            if (workPos != null) {
                components.add((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.work", (Object[])new Object[]{workPos.getX(), workPos.getY(), workPos.getZ()}).withStyle(ChatFormatting.RED));
            }
            if (idlePos != null) {
                components.add((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.idle", (Object[])new Object[]{idlePos.getX(), idlePos.getY(), idlePos.getZ()}).withStyle(ChatFormatting.GREEN));
            }
            if (sleepPos != null) {
                components.add((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.sleep", (Object[])new Object[]{sleepPos.getX(), sleepPos.getY(), sleepPos.getZ()}).withStyle(ChatFormatting.BLUE));
            }
            components.add((Component)Component.empty());
        }
        components.add((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.usage.set_pos"));
        components.add((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.usage.clear_pos"));
        components.add((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.usage.write_pos_to_maid"));
        components.add((Component)Component.translatable((String)"message.touhou_little_maid.kappa_compass.usage.clear_maid_pos"));
    }
}

