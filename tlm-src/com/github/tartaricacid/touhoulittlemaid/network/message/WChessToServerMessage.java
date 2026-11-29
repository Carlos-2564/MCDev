/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.level.Level
 *  net.minecraftforge.network.NetworkEvent$Context
 */
package com.github.tartaricacid.touhoulittlemaid.network.message;

import com.github.tartaricacid.touhoulittlemaid.block.BlockWChess;
import java.util.function.Supplier;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import net.minecraftforge.network.NetworkEvent;

public class WChessToServerMessage {
    private final BlockPos pos;
    private final int move;
    private final boolean maidLost;
    private final boolean playerLost;

    public WChessToServerMessage(BlockPos pos, int move, boolean maidLost, boolean playerLost) {
        this.pos = pos;
        this.move = move;
        this.maidLost = maidLost;
        this.playerLost = playerLost;
    }

    public static void encode(WChessToServerMessage message, FriendlyByteBuf buf) {
        buf.m_130064_(message.pos);
        buf.m_130130_(message.move);
        buf.writeBoolean(message.maidLost);
        buf.writeBoolean(message.playerLost);
    }

    public static WChessToServerMessage decode(FriendlyByteBuf buf) {
        return new WChessToServerMessage(buf.m_130135_(), buf.m_130242_(), buf.readBoolean(), buf.readBoolean());
    }

    public static void handle(WChessToServerMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isServer()) {
            context.enqueueWork(() -> {
                ServerPlayer sender = context.getSender();
                if (sender == null) {
                    return;
                }
                Level level = sender.f_19853_;
                if (!level.m_46749_(message.pos)) {
                    return;
                }
                BlockWChess.maidMove(sender, level, message.pos, message.move, message.maidLost, message.playerLost);
            });
        }
        context.setPacketHandled(true);
    }
}

