/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.phys.Vec3
 */
package com.github.tartaricacid.touhoulittlemaid.util;

import com.github.tartaricacid.touhoulittlemaid.api.game.xqwlight.Position;
import net.minecraft.world.phys.Vec3;

public final class CChessUtil {
    public static final String INIT = "rnbakabnr/9/1c5c1/p1p1p1p1p/9/9/P1P1P1P1P/1C5C1/9/RNBAKABNR";

    public static boolean isClickResetArea(Vec3 clickPos) {
        double x = clickPos.f_82479_;
        double z = clickPos.f_82481_;
        if (1.199 < x && x < 1.431) {
            return 0.464 < z && z < 1.061 || -1.061 < z && z < -0.464;
        }
        return false;
    }

    public static int getClickPosition(Vec3 clickPos) {
        double x = (clickPos.f_82479_ + 1.365) / 0.304;
        double z = (clickPos.f_82481_ + 1.37) / 0.304;
        int xRound = (int)Math.round(x);
        int zRound = (int)Math.round(z);
        double xAbs = Math.abs((double)xRound - x);
        double zAbs = Math.abs((double)zRound - z);
        if (xAbs < 0.3 && zAbs < 0.3 && (xRound += 3) <= 11 && (zRound += 3) <= 12) {
            return Position.COORD_XY(xRound, zRound);
        }
        return -1;
    }

    public static byte piecesIndex(int x, int y, byte[] data) {
        return data[Position.COORD_XY(x, y)];
    }

    public static boolean isRed(byte piecesIndex) {
        return (piecesIndex & 8) == 8;
    }

    public static boolean isBlack(byte piecesIndex) {
        return (piecesIndex & 0x10) == 16;
    }

    public static boolean isPlayer(Position position) {
        return position.sdPlayer == 0;
    }

    public static boolean isMaid(Position position) {
        return position.sdPlayer == 1;
    }

    public static boolean reachMoveLimit(Position position) {
        return position.moveNum > 60;
    }

    public static boolean isRepeat(Position position) {
        return position.repStatus(3) > 0;
    }
}

