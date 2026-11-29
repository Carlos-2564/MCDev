/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  javax.annotation.Nullable
 *  net.minecraft.Util
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.DyeColor
 *  net.minecraft.world.item.DyeItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.EntityBlock
 *  net.minecraft.world.level.block.HorizontalDirectionalBlock
 *  net.minecraft.world.level.block.RenderShape
 *  net.minecraft.world.level.block.SoundType
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition$Builder
 *  net.minecraft.world.level.block.state.properties.BedPart
 *  net.minecraft.world.level.block.state.properties.BlockStateProperties
 *  net.minecraft.world.level.block.state.properties.BooleanProperty
 *  net.minecraft.world.level.block.state.properties.EnumProperty
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.material.PushReaction
 *  net.minecraft.world.level.pathfinder.PathComputationType
 *  net.minecraft.world.level.storage.loot.LootParams$Builder
 *  net.minecraft.world.level.storage.loot.parameters.LootContextParams
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.HitResult
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 */
package com.github.tartaricacid.touhoulittlemaid.block;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.item.ItemMaidBed;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityMaidBed;
import com.google.common.collect.Lists;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.Util;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.DyeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

public class BlockMaidBed
extends HorizontalDirectionalBlock
implements EntityBlock {
    public static final List<DyeColor> AVAILABLE_COLOR = (List)Util.m_137469_((Object)Lists.newArrayList(), list -> {
        list.add(DyeColor.WHITE);
        list.add(DyeColor.BLACK);
        list.add(DyeColor.YELLOW);
        list.add(DyeColor.BLUE);
        list.add(DyeColor.GREEN);
        list.add(DyeColor.PURPLE);
        list.add(DyeColor.PINK);
    });
    public static final EnumProperty<BedPart> PART = BlockStateProperties.f_61391_;
    public static final BooleanProperty OCCUPIED = BlockStateProperties.f_61445_;
    protected static final VoxelShape BASE = Block.m_49796_((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)9.0, (double)16.0);

    public BlockMaidBed() {
        super(BlockBehaviour.Properties.m_284310_().m_60918_(SoundType.f_56736_).m_60918_(SoundType.f_56736_).m_60978_(0.2f).m_60955_());
        this.m_49959_((BlockState)((BlockState)((BlockState)this.f_49792_.m_61090_()).m_61124_(PART, (Comparable)BedPart.FOOT)).m_61124_((Property)OCCUPIED, (Comparable)Boolean.valueOf(false)));
    }

    public VoxelShape m_5940_(BlockState state, BlockGetter worldIn, BlockPos pos, CollisionContext context) {
        return BASE;
    }

    public InteractionResult m_6227_(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        ItemStack itemStack = player.m_21120_(hand);
        Item item = itemStack.m_41720_();
        if (!(item instanceof DyeItem)) {
            return InteractionResult.PASS;
        }
        DyeItem dyeItem = (DyeItem)item;
        DyeColor dyeColor = dyeItem.m_41089_();
        if (!AVAILABLE_COLOR.contains(dyeColor)) {
            return InteractionResult.PASS;
        }
        BlockPos headPos = state.m_61143_(PART) == BedPart.HEAD ? pos : pos.m_121945_((Direction)state.m_61143_((Property)f_54117_));
        BlockEntity blockEntity = level.m_7702_(headPos);
        if (!(blockEntity instanceof TileEntityMaidBed)) {
            return InteractionResult.PASS;
        }
        TileEntityMaidBed bed = (TileEntityMaidBed)blockEntity;
        if (bed.getColor() == dyeColor) {
            return InteractionResult.PASS;
        }
        bed.setColor(dyeColor);
        if (!player.m_7500_()) {
            itemStack.m_41774_(1);
        }
        return InteractionResult.SUCCESS;
    }

    public BlockState m_7417_(BlockState stateIn, Direction facing, BlockState facingState, LevelAccessor worldIn, BlockPos currentPos, BlockPos facingPos) {
        if (facing == this.getNeighbourDirection((BedPart)stateIn.m_61143_(PART), (Direction)stateIn.m_61143_((Property)f_54117_))) {
            return facingState.m_60713_((Block)this) && facingState.m_61143_(PART) != stateIn.m_61143_(PART) ? (BlockState)stateIn.m_61124_((Property)OCCUPIED, (Comparable)((Boolean)facingState.m_61143_((Property)OCCUPIED))) : Blocks.f_50016_.m_49966_();
        }
        return super.m_7417_(stateIn, facing, facingState, worldIn, currentPos, facingPos);
    }

    public void m_5707_(Level worldIn, BlockPos pos, BlockState state, Player player) {
        BlockPos blockpos;
        BlockState blockstate;
        BedPart bedpart;
        if (!worldIn.f_46443_ && player.m_7500_() && (bedpart = (BedPart)state.m_61143_(PART)) == BedPart.FOOT && (blockstate = worldIn.m_8055_(blockpos = pos.m_121945_(this.getNeighbourDirection(bedpart, (Direction)state.m_61143_((Property)f_54117_))))).m_60734_() == this && blockstate.m_61143_(PART) == BedPart.HEAD) {
            worldIn.m_7731_(blockpos, Blocks.f_50016_.m_49966_(), 35);
            worldIn.m_5898_(player, 2001, blockpos, Block.m_49956_((BlockState)blockstate));
        }
        super.m_5707_(worldIn, pos, state, player);
    }

    protected void m_7926_(StateDefinition.Builder<Block, BlockState> builder) {
        builder.m_61104_(new Property[]{f_54117_, PART, OCCUPIED});
    }

    @Nullable
    public BlockState m_5573_(BlockPlaceContext context) {
        Direction direction = context.m_8125_();
        BlockPos relativePos = context.m_8083_().m_121945_(direction);
        return context.m_43725_().m_8055_(relativePos).m_60629_(context) ? (BlockState)this.m_49966_().m_61124_((Property)f_54117_, (Comparable)direction) : null;
    }

    public void m_6402_(Level worldIn, BlockPos pos, BlockState state, @Nullable LivingEntity placer, ItemStack stack) {
        super.m_6402_(worldIn, pos, state, placer, stack);
        if (!worldIn.f_46443_) {
            BlockPos headPos = pos.m_121945_((Direction)state.m_61143_((Property)f_54117_));
            worldIn.m_7731_(headPos, (BlockState)state.m_61124_(PART, (Comparable)BedPart.HEAD), 3);
            worldIn.m_6289_(pos, Blocks.f_50016_);
            state.m_60701_((LevelAccessor)worldIn, pos, 3);
            BlockEntity blockEntity = worldIn.m_7702_(headPos);
            if (blockEntity instanceof TileEntityMaidBed) {
                TileEntityMaidBed bed = (TileEntityMaidBed)blockEntity;
                bed.setColor(ItemMaidBed.getColor(stack));
            }
        }
    }

    public void m_142072_(Level worldIn, BlockState blockState, BlockPos pos, Entity entityIn, float fallDistance) {
        super.m_142072_(worldIn, blockState, pos, entityIn, fallDistance * 0.5f);
    }

    public void m_5548_(BlockGetter worldIn, Entity entity) {
        if (entity.m_20162_()) {
            super.m_5548_(worldIn, entity);
        } else {
            Vec3 movement = entity.m_20184_();
            if (movement.f_82480_ < 0.0) {
                double modulus = entity instanceof LivingEntity ? 1.0 : 0.8;
                entity.m_20334_(movement.f_82479_, -movement.f_82480_ * (double)0.66f * modulus, movement.f_82481_);
            }
        }
    }

    public PushReaction getPistonPushReaction(BlockState state) {
        return PushReaction.DESTROY;
    }

    @OnlyIn(value=Dist.CLIENT)
    public long m_7799_(BlockState state, BlockPos pos) {
        BlockPos blockpos = pos.m_5484_((Direction)state.m_61143_((Property)f_54117_), state.m_61143_(PART) == BedPart.HEAD ? 0 : 1);
        return Mth.m_14130_((int)blockpos.m_123341_(), (int)pos.m_123342_(), (int)blockpos.m_123343_());
    }

    public boolean m_7357_(BlockState state, BlockGetter worldIn, BlockPos pos, PathComputationType type) {
        return false;
    }

    public boolean isBed(BlockState state, BlockGetter world, BlockPos pos, @Nullable Entity entity) {
        if (entity instanceof EntityMaid) {
            return true;
        }
        return super.isBed(state, world, pos, entity);
    }

    private Direction getNeighbourDirection(BedPart part, Direction direction) {
        return part == BedPart.FOOT ? direction : direction.m_122424_();
    }

    @Nullable
    public BlockEntity m_142194_(BlockPos pPos, BlockState pState) {
        if (pState.m_61143_(PART) == BedPart.HEAD) {
            return new TileEntityMaidBed(pPos, pState);
        }
        return null;
    }

    public RenderShape m_7514_(BlockState pState) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    public List<ItemStack> m_49635_(BlockState state, LootParams.Builder params) {
        List stacks = super.m_49635_(state, params);
        BlockEntity parameter = (BlockEntity)params.m_287159_(LootContextParams.f_81462_);
        if (parameter instanceof TileEntityMaidBed) {
            TileEntityMaidBed bed = (TileEntityMaidBed)parameter;
            stacks.forEach(stack -> {
                if (stack.m_41720_() instanceof ItemMaidBed) {
                    ItemMaidBed.setColor(bed.getColor(), stack);
                }
            });
        }
        return stacks;
    }

    public ItemStack getCloneItemStack(BlockState state, HitResult target, BlockGetter level, BlockPos pos, Player player) {
        BlockPos headPos;
        BlockEntity headEntity;
        ItemStack stack = super.m_7397_(level, pos, state);
        BlockEntity blockEntity = level.m_7702_(pos);
        if (blockEntity instanceof TileEntityMaidBed) {
            TileEntityMaidBed bed = (TileEntityMaidBed)blockEntity;
            ItemMaidBed.setColor(bed.getColor(), stack);
        } else if (state.m_61143_(PART) == BedPart.FOOT && (headEntity = level.m_7702_(headPos = pos.m_121945_((Direction)state.m_61143_((Property)f_54117_)))) instanceof TileEntityMaidBed) {
            TileEntityMaidBed bed = (TileEntityMaidBed)headEntity;
            ItemMaidBed.setColor(bed.getColor(), stack);
        }
        return stack;
    }
}

