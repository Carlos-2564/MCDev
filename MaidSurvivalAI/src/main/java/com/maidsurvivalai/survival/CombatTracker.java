package com.maidsurvivalai.survival;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.SurvivalConfig;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.item.ProjectileWeaponItem;

import javax.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Watches the current attack target and drops it when the fight cannot progress.
 *
 * <p>Without this the attack behaviours keep their target forever: {@code StartAttacking}
 * only ever replaces the memory with a new valid target, and the stock stop condition
 * only fires when the target dies, turns invalid or the maiden stops being able to fight.
 * A zombie outside the work area, a skeleton behind a wall she cannot path around or a
 * target that keeps its distance therefore kept her busy until the goal rotated.</p>
 *
 * <p>Rules, all measured in ticks and all configurable:</p>
 * <ul>
 *     <li>the target left the home/work area -&gt; drop it;</li>
 *     <li>no line of sight for {@code combatGiveUpTicks} -&gt; drop it (melee and ranged);</li>
 *     <li>melee only: she is still farther than three blocks and did not get closer for
 *     {@code combatGiveUpTicks} -&gt; drop it;</li>
 *     <li>the target is beyond {@code THREAT_RADIUS + 8} blocks -&gt; drop it.</li>
 * </ul>
 *
 * <p>Dropped targets go on a per maiden ignore list for {@code combatIgnoreTicks}, otherwise
 * the very next {@code StartAttacking} tick would pick the same mob again and the loop
 * would never end.</p>
 */
public final class CombatTracker {

    /** Squared melee distance below which standing still is normal fighting, not a stall. */
    private static final double MELEE_REACH_SQR = 9.0D;
    /** Minimum squared improvement that counts as "she got closer". */
    private static final double PROGRESS_EPSILON = 0.05D;
    private static final int MAX_IGNORED_ENTRIES = 64;

    private static final Map<UUID, Track> TRACKS = new HashMap<>();

    public static Optional<? extends LivingEntity> findTarget(EntityMaid maid) {
        return com.github.tartaricacid.touhoulittlemaid.api.task.IAttackTask
                .findFirstValidAttackTarget(maid)
                .filter(target -> !isIgnored(maid, target));
    }

    public static boolean isIgnored(EntityMaid maid, @Nullable LivingEntity target) {
        if (target == null) {
            return false;
        }
        Track track = TRACKS.get(maid.getUUID());
        if (track == null || track.ignored.isEmpty()) {
            return false;
        }
        long now = maid.level().getGameTime();
        Long until = track.ignored.get(target.getUUID());
        if (until == null) {
            return false;
        }
        if (until <= now) {
            track.ignored.remove(target.getUUID());
            return false;
        }
        return true;
    }

    public static int ignoredCount(EntityMaid maid) {
        Track track = TRACKS.get(maid.getUUID());
        if (track == null) {
            return 0;
        }
        long now = maid.level().getGameTime();
        track.ignored.entrySet().removeIf(entry -> entry.getValue() <= now);
        return track.ignored.size();
    }

    public static void forget(EntityMaid maid) {
        TRACKS.remove(maid.getUUID());
    }

    /**
     * Called once per tick for maids running the survival task.
     */
    public static void tick(EntityMaid maid) {
        if (!SurvivalConfig.ENABLED.get()) {
            forget(maid);
            return;
        }
        Optional<LivingEntity> targetMemory = maid.getBrain().getMemory(MemoryModuleType.ATTACK_TARGET);
        Track track = TRACKS.computeIfAbsent(maid.getUUID(), key -> new Track());
        if (targetMemory.isEmpty()) {
            track.reset();
            return;
        }
        LivingEntity target = targetMemory.get();
        long now = maid.level().getGameTime();

        if (!target.isAlive()) {
            giveUp(maid, track, target, now, "target is already dead");
            return;
        }
        if (!target.getUUID().equals(track.targetId)) {
            track.start(target);
        }
        if (isIgnored(maid, target)) {
            giveUp(maid, track, target, now, "target is on the ignore list");
            return;
        }
        if (!maid.isWithinRestriction(target.blockPosition())) {
            giveUp(maid, track, target, now, "target left the work area");
            return;
        }

        double distanceSqr = maid.distanceToSqr(target);
        double farLimit = SurvivalLogic.THREAT_RADIUS + 8.0D;
        if (distanceSqr > farLimit * farLimit) {
            giveUp(maid, track, target, now, "target fled out of range");
            return;
        }

        if (maid.canSee(target)) {
            track.noSightTicks = 0;
        } else {
            track.noSightTicks++;
        }
        if (distanceSqr < track.bestDistanceSqr - PROGRESS_EPSILON) {
            track.bestDistanceSqr = distanceSqr;
            track.stallTicks = 0;
        } else {
            track.stallTicks++;
        }

        int limit = SurvivalConfig.COMBAT_GIVE_UP_TICKS.get();
        if (track.noSightTicks >= limit) {
            giveUp(maid, track, target, now,
                    "could not see the target for " + track.noSightTicks + " ticks");
            return;
        }
        boolean ranged = maid.getMainHandItem().getItem() instanceof ProjectileWeaponItem;
        if (!ranged && track.stallTicks >= limit && distanceSqr > MELEE_REACH_SQR) {
            giveUp(maid, track, target, now,
                    "could not get closer for " + track.stallTicks + " ticks");
        }
    }

    private static void giveUp(EntityMaid maid, Track track, LivingEntity target, long now, String reason) {
        maid.getBrain().eraseMemory(MemoryModuleType.ATTACK_TARGET);
        maid.getBrain().eraseMemory(MemoryModuleType.ATTACK_COOLING_DOWN);
        maid.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
        track.ignored.put(target.getUUID(), now + SurvivalConfig.COMBAT_IGNORE_TICKS.get());
        if (track.ignored.size() > MAX_IGNORED_ENTRIES) {
            Iterator<Map.Entry<UUID, Long>> iterator = track.ignored.entrySet().iterator();
            if (iterator.hasNext()) {
                iterator.next();
                iterator.remove();
            }
        }
        track.reset();
        SurvivalLogic.log(maid, "gave up on " + target.getName().getString() + ": " + reason);
    }

    private static final class Track {
        private UUID targetId;
        private double bestDistanceSqr = Double.MAX_VALUE;
        private int stallTicks;
        private int noSightTicks;
        private final Map<UUID, Long> ignored = new HashMap<>();

        private void start(LivingEntity target) {
            this.targetId = target.getUUID();
            this.bestDistanceSqr = Double.MAX_VALUE;
            this.stallTicks = 0;
            this.noSightTicks = 0;
        }

        private void reset() {
            this.targetId = null;
            this.bestDistanceSqr = Double.MAX_VALUE;
            this.stallTicks = 0;
            this.noSightTicks = 0;
        }
    }

    private CombatTracker() {
    }
}