package com.maidsurvivalai.survival;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;

import javax.annotation.Nullable;

/**
 * Mutable survival state of one maid. Stored through a Touhou Little Maid
 * TaskDataKey, so it is saved with the world and synced to the client.
 *
 * <p>{@code pendingGoal} and {@code pendingTool} describe the work that was
 * interrupted by a provisioning detour ({@link SurvivalGoal#GATHER}).</p>
 *
 * <p>{@code locked} keeps the language model from switching the maid away from
 * the survival task; the player can always switch her by hand.</p>
 *
 * <p>{@code homeModeSuspendedAt} is the game time at which the Touhou Little Maid
 * home mode restriction was lifted so that a staircase shaft could go deeper than
 * the work area. Zero means "not suspended".</p>
 */
public final class SurvivalState {

    /** Sentinel for "no building site chosen yet". */
    private static final int NO_SITE = Integer.MIN_VALUE;

    public static final Codec<SurvivalState> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            SurvivalGoal.CODEC.optionalFieldOf("goal", SurvivalGoal.IDLE).forGetter(SurvivalState::getGoal),
            Codec.BOOL.optionalFieldOf("forced", false).forGetter(SurvivalState::isForced),
            Codec.LONG.optionalFieldOf("started_at", 0L).forGetter(SurvivalState::getStartedAt),
            SurvivalGoal.CODEC.optionalFieldOf("pending_goal", SurvivalGoal.IDLE)
                    .forGetter(SurvivalState::getPendingGoal),
            Codec.STRING.optionalFieldOf("pending_tool", "").forGetter(SurvivalState::getPendingTool),
            Codec.BOOL.optionalFieldOf("locked", true).forGetter(SurvivalState::isLocked),
            Codec.LONG.optionalFieldOf("home_mode_suspended_at", 0L)
                    .forGetter(SurvivalState::getHomeModeSuspendedAt),
            Codec.INT.optionalFieldOf("build_x", NO_SITE).forGetter(SurvivalState::getBuildX),
            Codec.INT.optionalFieldOf("build_y", 0).forGetter(SurvivalState::getBuildY),
            Codec.INT.optionalFieldOf("build_z", 0).forGetter(SurvivalState::getBuildZ)
    ).apply(instance, (goal, forced, startedAt, pendingGoal, pendingTool, locked, suspended,
                       buildX, buildY, buildZ) -> {
        SurvivalState state = new SurvivalState(goal, forced, startedAt, pendingGoal, pendingTool, locked, suspended);
        state.buildX = buildX;
        state.buildY = buildY;
        state.buildZ = buildZ;
        return state;
    }));

    private SurvivalGoal goal;
    private boolean forced;
    private long startedAt;
    private SurvivalGoal pendingGoal;
    private String pendingTool;
    private boolean locked;
    private long homeModeSuspendedAt;
    private int buildX = NO_SITE;
    private int buildY;
    private int buildZ;

    public SurvivalState() {
        this(SurvivalGoal.IDLE, false, 0L, SurvivalGoal.IDLE, "", true, 0L);
    }

    public SurvivalState(SurvivalGoal goal, boolean forced, long startedAt) {
        this(goal, forced, startedAt, SurvivalGoal.IDLE, "", true, 0L);
    }

    public SurvivalState(SurvivalGoal goal, boolean forced, long startedAt,
                         SurvivalGoal pendingGoal, String pendingTool) {
        this(goal, forced, startedAt, pendingGoal, pendingTool, true, 0L);
    }

    public SurvivalState(SurvivalGoal goal, boolean forced, long startedAt,
                         SurvivalGoal pendingGoal, String pendingTool, boolean locked) {
        this(goal, forced, startedAt, pendingGoal, pendingTool, locked, 0L);
    }

    public SurvivalState(SurvivalGoal goal, boolean forced, long startedAt,
                         SurvivalGoal pendingGoal, String pendingTool, boolean locked,
                         long homeModeSuspendedAt) {
        this.goal = goal == null ? SurvivalGoal.IDLE : goal;
        this.forced = forced;
        this.startedAt = startedAt;
        this.pendingGoal = pendingGoal == null ? SurvivalGoal.IDLE : pendingGoal;
        this.pendingTool = pendingTool == null ? "" : pendingTool;
        this.locked = locked;
        this.homeModeSuspendedAt = Math.max(0L, homeModeSuspendedAt);
    }

    public SurvivalGoal getGoal() {
        return this.goal;
    }

    public void setGoal(SurvivalGoal goal) {
        this.goal = goal == null ? SurvivalGoal.IDLE : goal;
    }

    public boolean isForced() {
        return this.forced;
    }

    public void setForced(boolean forced) {
        this.forced = forced;
    }

    public long getStartedAt() {
        return this.startedAt;
    }

    public void setStartedAt(long startedAt) {
        this.startedAt = startedAt;
    }

    public SurvivalGoal getPendingGoal() {
        return this.pendingGoal;
    }

    public void setPendingGoal(SurvivalGoal pendingGoal) {
        this.pendingGoal = pendingGoal == null ? SurvivalGoal.IDLE : pendingGoal;
    }

    public String getPendingTool() {
        return this.pendingTool;
    }

    public void setPendingTool(String pendingTool) {
        this.pendingTool = pendingTool == null ? "" : pendingTool;
    }

    public boolean isLocked() {
        return this.locked;
    }

    public void setLocked(boolean locked) {
        this.locked = locked;
    }

    /**
     * True while the Touhou Little Maid home mode restriction is lifted for a mining shaft.
     */
    public boolean isHomeModeSuspended() {
        return this.homeModeSuspendedAt > 0L;
    }

    public long getHomeModeSuspendedAt() {
        return this.homeModeSuspendedAt;
    }

    /**
     * Marks the suspension; pass {@code 0} to clear it.
     */
    public void setHomeModeSuspendedAt(long gameTime) {
        this.homeModeSuspendedAt = Math.max(0L, gameTime);
    }

    public int getBuildX() {
        return this.buildX;
    }

    public int getBuildY() {
        return this.buildY;
    }

    public int getBuildZ() {
        return this.buildZ;
    }

    /**
     * Anchor of the hut being built: the block she stands on inside the footprint, or
     * {@code null} when no site has been picked yet.
     */
    @Nullable
    public BlockPos getBuildSite() {
        return this.buildX == NO_SITE ? null : new BlockPos(this.buildX, this.buildY, this.buildZ);
    }

    public void setBuildSite(@Nullable BlockPos pos) {
        if (pos == null) {
            this.buildX = NO_SITE;
            this.buildY = 0;
            this.buildZ = 0;
            return;
        }
        this.buildX = pos.getX();
        this.buildY = pos.getY();
        this.buildZ = pos.getZ();
    }

    public void clearBuildSite() {
        setBuildSite(null);
    }
}