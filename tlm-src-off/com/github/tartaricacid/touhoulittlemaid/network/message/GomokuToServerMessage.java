/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraftforge.network.NetworkEvent$Context
 */
package com.github.tartaricacid.touhoulittlemaid.network.message;

import com.github.tartaricacid.touhoulittlemaid.api.game.gomoku.Point;
import com.github.tartaricacid.touhoulittlemaid.api.game.gomoku.Statue;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.MaidGomokuAI;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntitySit;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitSounds;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityGomoku;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.network.NetworkEvent;

public class GomokuToServerMessage {
    private final BlockPos pos;
    private final Point point;

    public GomokuToServerMessage(BlockPos pos, Point point) {
        this.pos = pos;
        this.point = point;
    }

    public static void encode(GomokuToServerMessage message, FriendlyByteBuf buf) {
        buf.writeBlockPos(message.pos);
        buf.writeVarInt(message.point.x);
        buf.writeVarInt(message.point.y);
        buf.writeVarInt(message.point.type);
    }

    public static GomokuToServerMessage decode(FriendlyByteBuf buf) {
        BlockPos blockPos = buf.readBlockPos();
        Point pointIn = new Point(buf.readVarInt(), buf.readVarInt(), buf.readVarInt());
        return new GomokuToServerMessage(blockPos, pointIn);
    }

    public static void handle(GomokuToServerMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isServer()) {
            context.enqueueWork(() -> {
                ServerPlayer sender = context.getSender();
                if (sender == null) {
                    return;
                }
                Level level = sender.level;
                if (!level.isLoaded(message.pos)) {
                    return;
                }
                BlockEntity patt2341$temp = level.getBlockEntity(message.pos);
                if (patt2341$temp instanceof TileEntityGomoku) {
                    EntitySit sit;
                    Entity patt3035$temp;
                    ServerLevel serverLevel;
                    Entity patt2983$temp;
                    TileEntityGomoku gomoku = (TileEntityGomoku)patt2341$temp;
                    Statue statue = gomoku.getStatue();
                    if (statue != Statue.IN_PROGRESS || gomoku.isPlayerTurn() || gomoku.getChessCounter() <= 0) {
                        return;
                    }
                    Point aiPoint = message.point;
                    gomoku.setChessData(aiPoint.x, aiPoint.y, aiPoint.type);
                    gomoku.setStatue(MaidGomokuAI.getStatue(gomoku.getChessData(), aiPoint));
                    statue = gomoku.getStatue();
                    if (level instanceof ServerLevel && (patt2983$temp = (serverLevel = (ServerLevel)level).getEntity(gomoku.getSitId())) instanceof EntitySit && (patt3035$temp = (sit = (EntitySit)patt2983$temp).getFirstPassenger()) instanceof EntityMaid) {
                        EntityMaid maid = (EntityMaid)patt3035$temp;
                        maid.swing(InteractionHand.MAIN_HAND);
                        if (statue == Statue.WIN) {
                            maid.getGameRecordManager().markStatue(true);
                        }
                    }
                    level.playSound(null, message.pos, (SoundEvent)InitSounds.GOMOKU.get(), SoundSource.BLOCKS, 1.0f, 0.8f + level.random.nextFloat() * 0.4f);
                    if (statue == Statue.IN_PROGRESS) {
                        gomoku.setPlayerTurn(true);
                    }
                    gomoku.refresh();
                }
            });
        }
        context.setPacketHandled(true);
    }
}

