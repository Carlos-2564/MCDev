package com.maidsurvivalai.survival;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

/**
 * Geometry of the hut the build order raises.
 *
 * <p>Deliberately boring: a 5x5 footprint, three blocks of wall, a flat plank roof, one
 * two-high doorway in the middle of the front wall. Anything fancier (windows, a pitched
 * roof, stairs) would need a material palette and a lot more state, and the point of this
 * order is that she can finish it from a normal survival inventory.</p>
 *
 * <p><b>The world is the progress bar.</b> {@link #nextMissing} rescans the blueprint and
 * returns the first block that is still air, so there is no counter to keep in sync, no
 * "half built" state to recover after a restart, and a partially built hut simply continues
 * when she comes back with more blocks.</p>
 */
public final class HouseBlueprint {

    /** Footprint is (2 * HALF + 1) blocks square. */
    public static final int HALF = 2;
    /** Solid wall layers, from the anchor upwards. */
    public static final int WALL_HEIGHT = 3;
    /** Roof sits on top of the walls. */
    public static final int TOTAL_HEIGHT = WALL_HEIGHT + 1;
    /** How far from her the site search looks. */
    public static final int SITE_RADIUS = 8;

    /**
     * First blueprint block that still needs a placed block, or {@code null} when the hut is
     * complete. Ordered bottom-up so the walls exist before the roof goes on.
     */
    @Nullable
    public static BlockPos nextMissing(ServerLevel level, BlockPos anchor) {
        for (int y = 0; y < TOTAL_HEIGHT; y++) {
            for (int dz = -HALF; dz <= HALF; dz++) {
                for (int dx = -HALF; dx <= HALF; dx++) {
                    if (!isShell(dx, dz, y)) {
                        continue;
                    }
                    BlockPos pos = anchor.offset(dx, y, dz);
                    BlockState state = level.getBlockState(pos);
                    if (state.canBeReplaced() && !state.liquid()) {
                        return pos;
                    }
                }
            }
        }
        return null;
    }

    /**
     * True for the positions that receive a building block: the four walls, the roof, and
     * the interior is left empty. The doorway is two blocks high and one wide.
     */
    public static boolean isShell(int dx, int dz, int y) {
        if (y < 0 || y >= TOTAL_HEIGHT) {
            return false;
        }
        if (y == WALL_HEIGHT) {
            // Flat roof over the whole footprint.
            return true;
        }
        boolean onEdge = Math.abs(dx) == HALF || Math.abs(dz) == HALF;
        if (!onEdge) {
            return false;
        }
        // Doorway: middle of the front wall, two blocks high.
        return !(dz == -HALF && dx == 0 && y <= 1);
    }

    /**
     * Number of blocks a finished hut needs, used for the "how far along is it" status line.
     */
    public static int blockCount() {
        int count = 0;
        for (int y = 0; y < TOTAL_HEIGHT; y++) {
            for (int dz = -HALF; dz <= HALF; dz++) {
                for (int dx = -HALF; dx <= HALF; dx++) {
                    if (isShell(dx, dz, y)) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Counts the shell positions that are still empty, so the status line can report progress.
     */
    public static int remaining(ServerLevel level, BlockPos anchor) {
        int count = 0;
        for (int y = 0; y < TOTAL_HEIGHT; y++) {
            for (int dz = -HALF; dz <= HALF; dz++) {
                for (int dx = -HALF; dx <= HALF; dx++) {
                    if (!isShell(dx, dz, y)) {
                        continue;
                    }
                    BlockState state = level.getBlockState(anchor.offset(dx, y, dz));
                    if (state.canBeReplaced() || state.liquid()) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    /**
     * Picks a flat spot close to the maiden: every footprint column needs solid ground
     * directly below the anchor, and the four layers above it must be free of anything but
     * replaceable blocks. Returns {@code null} when nothing suitable is near.
     */
    @Nullable
    public static BlockPos findSite(ServerLevel level, EntityMaid maid) {
        BlockPos origin = maid.blockPosition();
        BlockPos best = null;
        double bestDistance = Double.MAX_VALUE;
        for (int dx = -SITE_RADIUS; dx <= SITE_RADIUS; dx++) {
            for (int dz = -SITE_RADIUS; dz <= SITE_RADIUS; dz++) {
                if (Math.max(Math.abs(dx), Math.abs(dz)) < HALF + 1) {
                    // Overlap with the block she stands on makes placing awkward.
                    continue;
                }
                BlockPos anchor = origin.offset(dx, 0, dz);
                if (!maid.isWithinRestriction(anchor) || !isFlatSite(level, anchor)) {
                    continue;
                }
                double distance = maid.distanceToSqr(anchor.getX() + 0.5D, anchor.getY(), anchor.getZ() + 0.5D);
                if (distance < bestDistance) {
                    bestDistance = distance;
                    best = anchor.immutable();
                }
            }
        }
        return best;
    }

    /**
     * Checks the whole footprint: solid non-liquid ground under every column and free space
     * for the walls and the roof.
     */
    public static boolean isFlatSite(ServerLevel level, BlockPos anchor) {
        for (int dx = -HALF; dx <= HALF; dx++) {
            for (int dz = -HALF; dz <= HALF; dz++) {
                BlockPos ground = anchor.offset(dx, -1, dz);
                BlockState groundState = level.getBlockState(ground);
                if (groundState.liquid() || !groundState.isFaceSturdy(level, ground, Direction.UP)) {
                    return false;
                }
                for (int y = 0; y < TOTAL_HEIGHT; y++) {
                    BlockPos pos = anchor.offset(dx, y, dz);
                    BlockState state = level.getBlockState(pos);
                    if (state.liquid() || !state.canBeReplaced()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private HouseBlueprint() {
    }
}