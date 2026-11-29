/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.Explosion
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.RenderShape
 *  net.minecraft.world.level.block.SoundType
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.StateDefinition$Builder
 *  net.minecraft.world.level.block.state.properties.EnumProperty
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.material.MapColor
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 *  net.minecraft.world.phys.shapes.CollisionContext
 *  net.minecraft.world.phys.shapes.VoxelShape
 *  org.apache.commons.lang3.StringUtils
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.block;

import com.github.tartaricacid.touhoulittlemaid.api.block.IBoardGameBlock;
import com.github.tartaricacid.touhoulittlemaid.api.game.chess.Position;
import com.github.tartaricacid.touhoulittlemaid.block.BlockJoy;
import com.github.tartaricacid.touhoulittlemaid.block.properties.GomokuPart;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.MaidConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.favorability.Type;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntitySit;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.init.InitSounds;
import com.github.tartaricacid.touhoulittlemaid.init.InitTrigger;
import com.github.tartaricacid.touhoulittlemaid.item.ItemBoardState;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.WChessToClientMessage;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityJoy;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityWChess;
import com.github.tartaricacid.touhoulittlemaid.util.WChessUtil;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;

public class BlockWChess
extends BlockJoy
implements IBoardGameBlock {
    public static final EnumProperty<GomokuPart> PART = EnumProperty.create((String)"part", GomokuPart.class);
    public static final VoxelShape AABB = Block.box((double)0.0, (double)0.0, (double)0.0, (double)16.0, (double)2.0, (double)16.0);

    public BlockWChess() {
        super(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).sound(SoundType.WOOD).strength(2.0f, 3.0f).forceSolidOn().noOcclusion());
        this.registerDefaultState((BlockState)((BlockState)((BlockState)this.stateDefinition.any()).setValue(PART, (Comparable)((Object)GomokuPart.CENTER))).setValue((Property)FACING, (Comparable)Direction.NORTH));
    }

    private static void handleWChessRemove(Level world, BlockPos pos, BlockState state) {
        if (!world.isClientSide) {
            GomokuPart part = (GomokuPart)((Object)state.getValue(PART));
            BlockPos centerPos = pos.subtract(new Vec3i(part.getPosX(), 0, part.getPosY()));
            BlockEntity te = world.getBlockEntity(centerPos);
            BlockWChess.popResource((Level)world, (BlockPos)centerPos, (ItemStack)((Item)InitItems.WCHESS.get()).getDefaultInstance());
            if (te instanceof TileEntityWChess) {
                for (int i = -1; i < 2; ++i) {
                    for (int j = -1; j < 2; ++j) {
                        world.setBlockAndUpdate(centerPos.offset(i, 0, j), Blocks.AIR.defaultBlockState());
                    }
                }
            }
        }
    }

    public static void maidMove(ServerPlayer player, Level level, BlockPos pos, int move, boolean maidLost, boolean playerLost) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity instanceof TileEntityWChess) {
            EntitySit sit;
            ServerLevel serverLevel;
            Entity entity;
            TileEntityWChess chess = (TileEntityWChess)blockEntity;
            if (chess.isPlayerTurn()) {
                return;
            }
            Position chessData = chess.getChessData();
            UUID sitId = chess.getSitId();
            if (maidLost && WChessUtil.isMaid(chessData) && chessData.isMate()) {
                EntityMaid maid;
                EntitySit sit2;
                ServerLevel serverLevel2;
                Entity entity2;
                chess.setCheckmate(true);
                chess.refresh();
                if (level instanceof ServerLevel && (entity2 = (serverLevel2 = (ServerLevel)level).getEntity(sitId)) instanceof EntitySit && (entity2 = (sit2 = (EntitySit)entity2).getFirstPassenger()) instanceof EntityMaid && (maid = (EntityMaid)entity2).isOwnedBy((LivingEntity)player)) {
                    maid.getFavorabilityManager().apply(Type.WCHESS_WIN);
                    maid.getGameRecordManager().markStatue(false);
                    InitTrigger.MAID_EVENT.trigger(player, "win_wchess");
                }
                return;
            }
            if (chessData.makeMove(move)) {
                byte pcSrc = chessData.squares[Position.SRC(move)];
                if (chessData.captured() || Position.PIECE_TYPE(pcSrc) == 5) {
                    chessData.setIrrev();
                }
            }
            chess.setSelectChessPoint(Position.DST(move));
            chess.setCheckmate(playerLost);
            if (!playerLost) {
                if (WChessUtil.reachMoveLimit(chessData)) {
                    chess.setMoveNumberLimit(true);
                } else if (WChessUtil.isRepeat(chessData)) {
                    chess.setRepeat(true);
                }
            }
            if (level instanceof ServerLevel && (entity = (serverLevel = (ServerLevel)level).getEntity(sitId)) instanceof EntitySit && (entity = (sit = (EntitySit)entity).getFirstPassenger()) instanceof EntityMaid) {
                EntityMaid maid = (EntityMaid)entity;
                maid.swing(InteractionHand.MAIN_HAND);
                if (playerLost) {
                    maid.getGameRecordManager().markStatue(true);
                }
            }
            level.playSound(null, pos, (SoundEvent)InitSounds.GOMOKU.get(), SoundSource.BLOCKS, 1.0f, 0.8f + level.random.nextFloat() * 0.4f);
            chess.refresh();
        }
    }

    @Override
    public void startMaidSit(EntityMaid maid, BlockState state, Level worldIn, BlockPos pos) {
        if (worldIn instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)worldIn;
            BlockEntity blockEntity = worldIn.getBlockEntity(pos);
            if (blockEntity instanceof TileEntityJoy) {
                TileEntityJoy joy = (TileEntityJoy)blockEntity;
                Entity oldSitEntity = serverLevel.getEntity(joy.getSitId());
                if (oldSitEntity != null && oldSitEntity.isAlive()) {
                    return;
                }
                Direction face = ((Direction)state.getValue((Property)FACING)).getOpposite();
                Vec3 position = new Vec3(0.5 + (double)(face.getStepX() * 2), 0.1, 0.5 + (double)(face.getStepZ() * 2));
                EntitySit newSitEntity = new EntitySit(worldIn, Vec3.atLowerCornerWithOffset((Vec3i)pos, (double)position.x, (double)position.y, (double)position.z), this.getTypeName(), pos);
                newSitEntity.setYRot(face.getOpposite().toYRot() + (float)this.sitYRot());
                worldIn.addFreshEntity((Entity)newSitEntity);
                joy.setSitId(newSitEntity.getUUID());
                joy.setChanged();
                maid.startRiding(newSitEntity);
            }
        }
    }

    public void playerWillDestroy(Level world, BlockPos pos, BlockState state, Player player) {
        BlockWChess.handleWChessRemove(world, pos, state);
        super.playerWillDestroy(world, pos, state, player);
    }

    public void onBlockExploded(BlockState state, Level world, BlockPos pos, Explosion explosion) {
        BlockWChess.handleWChessRemove(world, pos, state);
        super.onBlockExploded(state, world, pos, explosion);
    }

    @Override
    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockPos centerPos = context.getClickedPos();
        for (int i = -1; i < 2; ++i) {
            for (int j = -1; j < 2; ++j) {
                BlockPos searchPos = centerPos.offset(i, 0, j);
                if (context.getLevel().getBlockState(searchPos).canBeReplaced(context)) continue;
                return null;
            }
        }
        return (BlockState)this.defaultBlockState().setValue((Property)FACING, (Comparable)context.getHorizontalDirection().getOpposite());
    }

    public void setPlacedBy(Level worldIn, BlockPos pos, BlockState state, @javax.annotation.Nullable LivingEntity placer, ItemStack stack) {
        super.setPlacedBy(worldIn, pos, state, placer, stack);
        if (worldIn.isClientSide) {
            return;
        }
        for (int i = -1; i < 2; ++i) {
            for (int j = -1; j < 2; ++j) {
                BlockPos searchPos = pos.offset(i, 0, j);
                GomokuPart part = GomokuPart.getPartByPos(i, j);
                if (part == null || part.isCenter()) continue;
                worldIn.setBlock(searchPos, (BlockState)state.setValue(PART, (Comparable)((Object)part)), 3);
            }
        }
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (level instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)level;
            if (hand == InteractionHand.MAIN_HAND) {
                Entity entity;
                GomokuPart part = (GomokuPart)((Object)state.getValue(PART));
                BlockPos centerPos = pos.subtract(new Vec3i(part.getPosX(), 0, part.getPosY()));
                BlockEntity te = level.getBlockEntity(centerPos);
                if (!(te instanceof TileEntityWChess)) {
                    return InteractionResult.FAIL;
                }
                TileEntityWChess chess = (TileEntityWChess)te;
                if (!chess.isPlayerTurn() && !chess.isCheckmate()) {
                    return InteractionResult.FAIL;
                }
                ItemStack heldItem = player.getMainHandItem();
                if (heldItem.is((Item)InitItems.WCHESS_BOARD_STATE.get())) {
                    String[] boardState = ItemBoardState.getState(heldItem);
                    if (boardState == null) {
                        return InteractionResult.PASS;
                    }
                    String data = boardState[0];
                    if (StringUtils.isEmpty((CharSequence)data)) {
                        return InteractionResult.PASS;
                    }
                    chess.setEndgame(data);
                    level.playSound(null, pos, (SoundEvent)InitSounds.GOMOKU_RESET.get(), SoundSource.BLOCKS, 1.0f, 1.0f);
                    return InteractionResult.SUCCESS;
                }
                if (!heldItem.isEmpty()) {
                    return InteractionResult.PASS;
                }
                Direction facing = (Direction)state.getValue((Property)FACING);
                Vec3 clickPos = hit.getLocation().subtract((double)pos.getX(), (double)pos.getY(), (double)pos.getZ()).add((double)part.getPosX() - 0.5, 0.0, (double)part.getPosY() - 0.5).yRot(facing.toYRot() * ((float)Math.PI / 180));
                boolean clickResetArea = WChessUtil.isClickResetArea(clickPos);
                if (clickResetArea) {
                    Entity entity2;
                    level.playSound(null, centerPos, (SoundEvent)InitSounds.GOMOKU_RESET.get(), SoundSource.BLOCKS, 1.0f, 1.0f);
                    chess.reset();
                    chess.refresh();
                    Entity sitEntity = serverLevel.getEntity(chess.getSitId());
                    if (sitEntity != null && sitEntity.isAlive() && (entity2 = sitEntity.getFirstPassenger()) instanceof EntityMaid) {
                        EntityMaid maid = (EntityMaid)entity2;
                        maid.getGameRecordManager().resetStatue();
                    }
                    return InteractionResult.SUCCESS;
                }
                Entity sitEntity = serverLevel.getEntity(chess.getSitId());
                if (sitEntity == null || !sitEntity.isAlive() || !((entity = sitEntity.getFirstPassenger()) instanceof EntityMaid)) {
                    player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.gomoku.no_maid"));
                    return InteractionResult.FAIL;
                }
                EntityMaid maid = (EntityMaid)entity;
                if (((Boolean)MaidConfig.MAID_GOMOKU_OWNER_LIMIT.get()).booleanValue() && !maid.isOwnedBy((LivingEntity)player)) {
                    player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.gomoku.not_owner"));
                    return InteractionResult.FAIL;
                }
                int nowClick = WChessUtil.getClickPosition(clickPos);
                if (nowClick < 0 || !Position.IN_BOARD(nowClick)) {
                    return InteractionResult.PASS;
                }
                if (chess.isCheckmate() && chess.isPlayerTurn()) {
                    return InteractionResult.FAIL;
                }
                if (chess.isMoveNumberLimit() || chess.isRepeat()) {
                    return InteractionResult.FAIL;
                }
                Position chessData = chess.getChessData();
                byte[] squares = chessData.squares;
                int preClick = chess.getSelectChessPoint();
                if (preClick < 0 || squares.length <= preClick) {
                    preClick = 0;
                }
                byte prePiece = squares[preClick];
                byte nowPiece = squares[nowClick];
                if (prePiece <= 0 || WChessUtil.isBlack(prePiece)) {
                    if (WChessUtil.isWhite(nowPiece)) {
                        chess.setSelectChessPoint(nowClick);
                        chess.refresh();
                        level.playSound(null, pos, (SoundEvent)InitSounds.GOMOKU.get(), SoundSource.BLOCKS, 1.0f, 0.8f + level.random.nextFloat() * 0.4f);
                    }
                    return InteractionResult.SUCCESS;
                }
                if (WChessUtil.isWhite(prePiece) && WChessUtil.isWhite(nowPiece)) {
                    chess.setSelectChessPoint(nowClick);
                    chess.refresh();
                    level.playSound(null, pos, (SoundEvent)InitSounds.GOMOKU.get(), SoundSource.BLOCKS, 1.0f, 0.8f + level.random.nextFloat() * 0.4f);
                    return InteractionResult.SUCCESS;
                }
                int move = Position.MOVE(preClick, nowClick);
                if (!chessData.legalMove(move)) {
                    return InteractionResult.FAIL;
                }
                boolean notChecked = chessData.makeMove(move);
                if (notChecked) {
                    byte pcSrc = chessData.squares[Position.SRC(move)];
                    if (chessData.captured() || Position.PIECE_TYPE(pcSrc) == 5) {
                        chessData.setIrrev();
                    }
                    chess.addChessCounter();
                    chess.setSelectChessPoint(nowClick);
                    chess.refresh();
                    level.playSound(null, pos, (SoundEvent)InitSounds.GOMOKU.get(), SoundSource.BLOCKS, 1.0f, 0.8f + level.random.nextFloat() * 0.4f);
                    NetworkHandler.sendToClientPlayer(new WChessToClientMessage(centerPos, chessData.toFen()), player);
                    return InteractionResult.SUCCESS;
                }
                player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.cchess.check"));
                level.playSound(null, pos, (SoundEvent)SoundEvents.NOTE_BLOCK_BELL.get(), SoundSource.BLOCKS, 1.0f, 0.8f + level.random.nextFloat() * 0.4f);
                return InteractionResult.FAIL;
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    protected Vec3 sitPosition() {
        return Vec3.ZERO;
    }

    @Override
    protected String getTypeName() {
        return Type.GOMOKU.getTypeName();
    }

    @Override
    protected int sitYRot() {
        return 0;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(new Property[]{PART, FACING});
    }

    @Nullable
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        if (((GomokuPart)((Object)state.getValue(PART))).isCenter()) {
            return new TileEntityWChess(pos, state);
        }
        return null;
    }

    @Override
    public RenderShape getRenderShape(BlockState state) {
        return RenderShape.ENTITYBLOCK_ANIMATED;
    }

    public VoxelShape getShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return AABB;
    }
}

