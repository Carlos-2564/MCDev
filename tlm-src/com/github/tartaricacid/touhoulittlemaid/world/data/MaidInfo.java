/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 */
package com.github.tartaricacid.touhoulittlemaid.world.data;

import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;

public final class MaidInfo {
    private final String dimension;
    private final BlockPos chunkPos;
    private final UUID ownerId;
    private final UUID entityId;
    private final long timestamp;
    private final Component name;

    public MaidInfo(String dimension, BlockPos chunkPos, UUID ownerId, UUID entityId, long timestamp, Component name) {
        this.dimension = dimension;
        this.chunkPos = chunkPos;
        this.ownerId = ownerId;
        this.entityId = entityId;
        this.timestamp = timestamp;
        this.name = name;
    }

    public String getDimension() {
        return this.dimension;
    }

    public BlockPos getChunkPos() {
        return this.chunkPos;
    }

    public UUID getOwnerId() {
        return this.ownerId;
    }

    public UUID getEntityId() {
        return this.entityId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public Component getName() {
        return this.name;
    }
}

