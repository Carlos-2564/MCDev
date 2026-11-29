/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  einstein.jmc.block.cake.BaseCakeBlock
 *  einstein.jmc.block.cake.BaseThreeTieredCakeBlock
 *  einstein.jmc.block.cake.candle.BaseThreeTieredCandleCakeBlock
 *  einstein.jmc.data.SerializableMobEffectInstance
 *  einstein.jmc.data.effects.CakeEffects
 *  einstein.jmc.init.ModBlocks
 *  einstein.jmc.init.ModCommonConfigs
 *  einstein.jmc.registration.family.CakeFamily
 *  einstein.jmc.util.CakeUtil
 *  einstein.jmc.util.Util
 *  net.minecraft.core.BlockPos
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.DoubleBlockHalf
 *  net.minecraft.world.level.block.state.properties.EnumProperty
 *  net.minecraft.world.level.block.state.properties.IntegerProperty
 *  net.minecraft.world.level.block.state.properties.Property
 */
package com.github.tartaricacid.touhoulittlemaid.compat.jmc;

import com.github.tartaricacid.touhoulittlemaid.api.block.IMaidEdibleBlock;
import com.github.tartaricacid.touhoulittlemaid.datagen.tag.TagBlock;
import com.github.tartaricacid.touhoulittlemaid.datagen.tag.TagItem;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import einstein.jmc.block.cake.BaseCakeBlock;
import einstein.jmc.block.cake.BaseThreeTieredCakeBlock;
import einstein.jmc.block.cake.candle.BaseThreeTieredCandleCakeBlock;
import einstein.jmc.data.SerializableMobEffectInstance;
import einstein.jmc.data.effects.CakeEffects;
import einstein.jmc.init.ModBlocks;
import einstein.jmc.init.ModCommonConfigs;
import einstein.jmc.registration.family.CakeFamily;
import einstein.jmc.util.CakeUtil;
import einstein.jmc.util.Util;
import java.util.Objects;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;

public class JmcEdible
implements IMaidEdibleBlock {
    private static final TagKey<Block> BLOCK_JMC_CAKES = TagBlock.createTagKey(new ResourceLocation("jmc", "cakes"));
    private static final TagKey<Item> ITEM_JMC_CAKES = TagItem.createTagKey(new ResourceLocation("jmc", "cakes"));

    @Override
    public boolean shouldMoveTo(EntityMaid maid, BlockPos pos, BlockState state) {
        if (state.is(BLOCK_JMC_CAKES)) {
            return IMaidEdibleBlock.belowIsSnackStand(maid, pos);
        }
        return false;
    }

    @Override
    public int getFavorabilityPoints(EntityMaid maid, BlockPos pos, BlockState state) {
        return 1;
    }

    @Override
    public boolean consume(EntityMaid maid, BlockPos pos, BlockState state) {
        Block block = state.getBlock();
        if (!(block instanceof BaseCakeBlock)) {
            return false;
        }
        BaseCakeBlock baseCake = (BaseCakeBlock)block;
        if (!baseCake.hasBites()) {
            maid.hurt(maid.damageSources().generic(), 2.0f);
            maid.playSound(SoundEvents.GENERIC_EAT);
            return false;
        }
        Level level = maid.level;
        EnumProperty half = BaseThreeTieredCandleCakeBlock.HALF;
        if (baseCake instanceof BaseThreeTieredCakeBlock) {
            BlockPos above;
            BlockState aboveState;
            BaseThreeTieredCakeBlock threeTieredCake = (BaseThreeTieredCakeBlock)baseCake;
            if (state.getValue((Property)half) == DoubleBlockHalf.LOWER && (aboveState = level.getBlockState(above = pos.above())).is((Block)threeTieredCake) && aboveState.getValue((Property)half) == DoubleBlockHalf.UPPER) {
                IntegerProperty property = threeTieredCake.getBites();
                if ((Integer)aboveState.getValue((Property)property) >= 4) {
                    aboveState = (BlockState)aboveState.setValue((Property)property, (Comparable)Integer.valueOf(threeTieredCake.getSlices()));
                }
                this.eatCake(maid, above, aboveState, baseCake);
                return true;
            }
        }
        this.eatCake(maid, pos, state, baseCake);
        return true;
    }

    private void eatCake(EntityMaid maid, BlockPos pos, BlockState state, BaseCakeBlock baseCake) {
        Level level = maid.level;
        ItemStack stack = baseCake.getCloneItemStack((BlockGetter)level, pos, state);
        int maxBites = baseCake.getSlices();
        IntegerProperty bitesProperty = Objects.requireNonNull(baseCake.getBites());
        int bites = (Integer)state.getValue((Property)bitesProperty);
        if (CakeUtil.inFamily((BlockState)state, (CakeFamily)ModBlocks.FIREY_CAKE_FAMILY)) {
            maid.setSecondsOnFire((Integer)ModCommonConfigs.FIREY_CAKE_ON_FIRE_DUR.get());
        } else if (CakeUtil.inFamily((BlockState)state, (CakeFamily)ModBlocks.ICE_CAKE_FAMILY)) {
            maid.clearFire();
        } else if (CakeUtil.inFamily((BlockState)state, (CakeFamily)ModBlocks.CHORUS_CAKE_FAMILY)) {
            maid.playSound(SoundEvents.ENDERMAN_TELEPORT);
            Util.teleportRandomly((LivingEntity)maid, (double)((Double)ModCommonConfigs.CHORUS_CAKE_TELEPORT_RADIUS.get()));
            maid.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0f, 1.0f);
        } else if (CakeUtil.inFamily((BlockState)state, (CakeFamily)ModBlocks.ENDER_CAKE_FAMILY)) {
            Util.teleportRandomly((LivingEntity)maid, (double)((Double)ModCommonConfigs.ENDER_CAKE_TELEPORT_RADIUS.get()));
            maid.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0f, 1.0f);
        }
        CakeEffects effects = baseCake.justMoreCakes$getCakeEffects();
        if (effects != null) {
            for (SerializableMobEffectInstance effectInstance : effects.mobEffects()) {
                Util.applyEffectFromInstance((SerializableMobEffectInstance)effectInstance, (LivingEntity)maid);
            }
        }
        if (bites < maxBites) {
            int currentBites = Math.min(bites + 1, maxBites);
            level.setBlock(pos, (BlockState)state.setValue((Property)bitesProperty, (Comparable)Integer.valueOf(currentBites)), 3);
        } else {
            level.removeBlock(pos, false);
        }
        maid.spawnItemParticles(stack, 8);
        maid.playSound(SoundEvents.GENERIC_EAT);
    }

    @Override
    public boolean canPlaceAsFood(EntityMaid maid, ItemStack stack, int slotIndex) {
        return stack.is(ITEM_JMC_CAKES);
    }
}

