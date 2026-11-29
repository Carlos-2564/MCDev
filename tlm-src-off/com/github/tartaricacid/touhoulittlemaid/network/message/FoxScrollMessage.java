/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.gui.screens.Screen
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraft.network.chat.Component
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.network.NetworkEvent$Context
 */
package com.github.tartaricacid.touhoulittlemaid.network.message;

import com.github.tartaricacid.touhoulittlemaid.client.gui.item.FoxScrollScreen;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.network.NetworkEvent;

public class FoxScrollMessage {
    private final Map<String, List<FoxScrollData>> data;

    public FoxScrollMessage(Map<String, List<FoxScrollData>> data) {
        this.data = data;
    }

    public static void encode(FoxScrollMessage message, FriendlyByteBuf buf) {
        buf.writeVarInt(message.data.size());
        message.data.forEach((dim, scrollData) -> {
            buf.writeVarInt(scrollData.size());
            buf.writeUtf(dim);
            scrollData.forEach(data -> FoxScrollData.encode(data, buf));
        });
    }

    public static FoxScrollMessage decode(FriendlyByteBuf buf) {
        HashMap data = Maps.newHashMap();
        int dimLength = buf.readVarInt();
        for (int i = 0; i < dimLength; ++i) {
            ArrayList scrollData = Lists.newArrayList();
            int dataLength = buf.readVarInt();
            String dim = buf.readUtf();
            for (int j = 0; j < dataLength; ++j) {
                scrollData.add(FoxScrollData.decode(buf));
            }
            data.put(dim, scrollData);
        }
        return new FoxScrollMessage(data);
    }

    public static void handle(FoxScrollMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        if (context.getDirection().getReceptionSide().isClient()) {
            context.enqueueWork(() -> FoxScrollMessage.onHandle(message));
        }
        context.setPacketHandled(true);
    }

    @OnlyIn(value=Dist.CLIENT)
    private static void onHandle(FoxScrollMessage message) {
        Minecraft.getInstance().setScreen((Screen)new FoxScrollScreen(message.data));
    }

    public static class FoxScrollData {
        private final BlockPos pos;
        private final Component name;
        private final long timestamp;

        public FoxScrollData(BlockPos pos, Component name, long timestamp) {
            this.pos = pos;
            this.name = name;
            this.timestamp = timestamp;
        }

        public static void encode(FoxScrollData data, FriendlyByteBuf buf) {
            buf.writeBlockPos(data.pos);
            buf.writeComponent(data.name);
            buf.writeLong(data.timestamp);
        }

        public static FoxScrollData decode(FriendlyByteBuf buf) {
            return new FoxScrollData(buf.readBlockPos(), buf.readComponent(), buf.readLong());
        }

        public BlockPos getPos() {
            return this.pos;
        }

        public Component getName() {
            return this.name;
        }

        public long getTimestamp() {
            return this.timestamp;
        }
    }
}

