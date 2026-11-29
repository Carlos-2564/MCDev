/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  javax.annotation.Nullable
 *  net.minecraft.core.Direction
 */
package com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.pojo.FaceItem;
import com.google.gson.annotations.SerializedName;
import javax.annotation.Nullable;
import net.minecraft.core.Direction;

public class FaceUVsItem {
    @SerializedName(value="down")
    private FaceItem down;
    @SerializedName(value="east")
    private FaceItem east;
    @SerializedName(value="north")
    private FaceItem north;
    @SerializedName(value="south")
    private FaceItem south;
    @SerializedName(value="up")
    private FaceItem up;
    @SerializedName(value="west")
    private FaceItem west;

    public FaceUVsItem(FaceItem down, FaceItem east, FaceItem north, FaceItem south, FaceItem up, FaceItem west) {
        this.down = down;
        this.east = east;
        this.north = north;
        this.south = south;
        this.up = up;
        this.west = west;
    }

    @Nullable
    public FaceItem getFace(Direction direction) {
        return switch (direction) {
            case Direction.EAST -> this.west;
            case Direction.WEST -> this.east;
            case Direction.NORTH -> this.north;
            case Direction.SOUTH -> this.south;
            case Direction.UP -> this.down;
            default -> this.up;
        };
    }
}

