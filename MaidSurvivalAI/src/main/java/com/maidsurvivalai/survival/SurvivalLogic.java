package com.maidsurvivalai.survival;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.entity.task.TaskManager;
import com.github.tartaricacid.touhoulittlemaid.util.ItemsUtil;
import com.github.tartaricacid.touhoulittlemaid.util.TaskEquipUtil;
import com.maidsurvivalai.task.MaidSurvivalTask;
import com.maidsurvivalai.MaidSurvivalAI;
import com.maidsurvivalai.SurvivalConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.NearestVisibleLivingEntities;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;

import net.minecraftforge.items.IItemHandlerModifiable;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

/**
 * Stateless decision helpers shared by the survival brain tasks, the AI tools and
 * the AI context providers.
 */
public final class SurvivalLogic {

    /** Cached "is there empty farmland around her" probe, keyed by maid id. */
    private static final Map<UUID, long[]> FIELD_CACHE = new HashMap<>();

    public static final double THREAT_RADIUS = 12.0D;

    /** Radius used to keep the owner "close" while she digs a staircase shaft. */
    public static final int MINING_LEASH = 48;

    /** Surface level of the staircase shaft she is currently digging, keyed by maid id. */
    private static final Map<UUID, Integer> SHAFT_TOPS = new HashMap<>();

    public static SurvivalState state(EntityMaid maid) {
        return SurvivalData.get(maid);
    }

    public static SurvivalGoal goal(EntityMaid maid) {
        return SurvivalData.get(maid).getGoal();
    }

    /**
     * True when the brain is enabled and the maiden currently works on the given goal.
     */
    public static boolean goalIs(EntityMaid maid, SurvivalGoal goal) {
        return SurvivalConfig.ENABLED.get() && goal(maid) == goal;
    }

    public static boolean hasWeapon(ItemStack stack) {
        return !stack.isEmpty()
                && stack.getAttributeModifiers(EquipmentSlot.MAINHAND).containsKey(Attributes.ATTACK_DAMAGE);
    }

    public static boolean isAxe(ItemStack stack) {
        return stack.getItem() instanceof AxeItem;
    }

    public static boolean isPickaxe(ItemStack stack) {
        return stack.getItem() instanceof PickaxeItem;
    }

    public static boolean isHoe(ItemStack stack) {
        return stack.getItem() instanceof HoeItem;
    }

    /**
     * Makes sure the given tool family is in the main hand, pulling it out of the
     * backpack when needed.
     */
    public static boolean ensureTool(EntityMaid maid, Predicate<ItemStack> predicate) {
        if (predicate.test(maid.getMainHandItem())) {
            return true;
        }
        return TaskEquipUtil.tryEquipFromBackpack(maid, predicate);
    }

    public static boolean ensureAxe(EntityMaid maid) {
        return ensureTool(maid, SurvivalLogic::isAxe);
    }

    public static boolean ensurePickaxe(EntityMaid maid) {
        return ensureTool(maid, SurvivalLogic::isPickaxe);
    }

    public static boolean ensureHoe(EntityMaid maid) {
        return ensureTool(maid, SurvivalLogic::isHoe);
    }

    public static boolean ensureWeapon(EntityMaid maid) {
        return ensureTool(maid, SurvivalLogic::hasWeapon);
    }

    public static boolean hasCropSeed(EntityMaid maid) {
        for (int slot = 0; slot < maid.getAvailableInv(true).getSlots(); slot++) {
            ItemStack stack = maid.getAvailableInv(true).getStackInSlot(slot);
            if (!stack.isEmpty() && stack.getItem() instanceof net.minecraft.world.item.BlockItem blockItem
                    && blockItem.getBlock() instanceof CropBlock) {
                return true;
            }
        }
        return false;
    }

    /**
     * Targets a spot the maiden can sow: empty farmland, or bare soil a hoe can turn into
     * farmland. Ripe crops are deliberately not a farming target any more - collecting them
     * is the separate {@code harvest} order, so the two behaviours never overlap.
     */
    public static boolean isFarmTarget(EntityMaid maid, BlockPos pos) {
        if (!(maid.level() instanceof ServerLevel level)) {
            return false;
        }
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof CropBlock) {
            return false;
        }
        BlockState above = level.getBlockState(pos.above());
        // Water is replaceable too, so a flooded field would otherwise look plantable and
        // she would swim into the pond to sow. Never treat a liquid as an empty crop slot.
        boolean freeAbove = above.canBeReplaced() && !above.liquid();
        if (state.getBlock() instanceof FarmBlock) {
            return freeAbove && hasCropSeed(maid);
        }
        // Bare soil: a hoe can turn it into farmland and the seed can go right in. Turning new
        // ground is an explicit-order action, mirroring shaft mining: during the automatic
        // rotation she only reuses farmland that already exists.
        boolean seedOrPreparation = hasCropSeed(maid) || canTillWithoutSeeds(maid);
        if (mayTill(maid) && canTill(state) && isHoe(maid.getMainHandItem()) && seedOrPreparation) {
            return freeAbove;
        }
        return false;
    }

    /**
     * Blocks whose loot table can roll wheat seeds: short grass, tall grass, ferns.
     * The maiden cuts these when her farming goal ran out of seeds.
     */
    public static boolean isSeedGrass(BlockState state) {
        return state.is(net.minecraft.world.level.block.Blocks.GRASS)
                || state.is(net.minecraft.world.level.block.Blocks.TALL_GRASS)
                || state.is(net.minecraft.world.level.block.Blocks.FERN)
                || state.is(net.minecraft.world.level.block.Blocks.LARGE_FERN);
    }

    /**
     * True when she is allowed to turn dirt or grass into new farmland.
     *
     * <p>{@code farm} reached through the automatic goal rotation only sows on farmland that
     * already exists; opening new ground needs an explicit order (the AI tool
     * {@code set_survival_goal} with {@code goal=farm}, or {@code /msai goal farm}), which sets
     * the forced flag. {@code tillOnlyWhenOrdered = false} restores the old behaviour.</p>
     */
    public static boolean mayTill(EntityMaid maid) {
        return !SurvivalConfig.TILL_ONLY_WHEN_ORDERED.get() || state(maid).isForced();
    }

    /**
     * True when she may turn bare soil into farmland even though she carries no seeds.
     *
     * <p>Only for an explicit {@code farm} order, and only while there is no empty farmland
     * around her: the point is to prepare <b>one</b> patch, then go and cut grass for seeds.
     * Without that stop condition she would keep hoeing and turn the whole work area into an
     * empty field.</p>
     */
    public static boolean canTillWithoutSeeds(EntityMaid maid) {
        if (!SurvivalConfig.TILL_WITHOUT_SEEDS.get() || !state(maid).isForced()
                || !goalIs(maid, SurvivalGoal.FARM)) {
            return false;
        }
        return !hasEmptyFarmlandNear(maid);
    }

    /**
     * Cached look-around for farmland that is still empty, so the per-candidate target test
     * does not rescan blocks for every position the search visits.
     */
    private static boolean hasEmptyFarmlandNear(EntityMaid maid) {
        long gameTime = maid.level().getGameTime();
        long[] cached = FIELD_CACHE.get(maid.getUUID());
        if (cached != null && gameTime - cached[0] < 60L) {
            return cached[1] != 0L;
        }
        boolean found = false;
        BlockPos center = maid.blockPosition();
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-6, -2, -6), center.offset(6, 2, 6))) {
            if (!(maid.level().getBlockState(pos).getBlock() instanceof FarmBlock)) {
                continue;
            }
            BlockState above = maid.level().getBlockState(pos.above());
            if (above.canBeReplaced() && !above.liquid()) {
                found = true;
                break;
            }
        }
        FIELD_CACHE.put(maid.getUUID(), new long[]{gameTime, found ? 1L : 0L});
        return found;
    }
    /**
     * Blocks a vanilla hoe can turn into farmland.
     */
    public static boolean canTill(BlockState state) {
        return state.is(net.minecraft.world.level.block.Blocks.DIRT)
                || state.is(net.minecraft.world.level.block.Blocks.GRASS_BLOCK)
                || state.is(net.minecraft.world.level.block.Blocks.COARSE_DIRT)
                || state.is(net.minecraft.world.level.block.Blocks.ROOTED_DIRT);
    }

    /**
     * Closest monster the maiden is allowed to attack.
     */
    public static Optional<Monster> nearestMonster(EntityMaid maid, double radius) {
        if (!(maid.level() instanceof ServerLevel level)) {
            return Optional.empty();
        }
        List<Monster> monsters = level.getEntitiesOfClass(Monster.class,
                maid.getBoundingBox().inflate(radius),
                monster -> monster.isAlive() && maid.canAttack(monster));
        return monsters.stream().min(Comparator.comparingDouble(maid::distanceToSqr));
    }

    /**
     * Cheap threat check based on the sensor memory instead of a fresh entity
     * query, so it can be called from per tick behaviour predicates.
     */
    public static boolean hasThreat(EntityMaid maid, double radius) {
        Optional<NearestVisibleLivingEntities> visible = maid.getBrain().getMemory(MemoryModuleType.NEAREST_VISIBLE_LIVING_ENTITIES);
        if (visible.isEmpty()) {
            return false;
        }
        double radiusSqr = radius * radius;
        return visible.get()
                .findClosest(entity -> entity instanceof Monster
                        && entity.distanceToSqr(maid) <= radiusSqr
                        && maid.canAttack(entity))
                .isPresent();
    }
    // ------------------------------------------------------------- ranged combat

    /**
     * True when she carries something the given projectile weapon can shoot.
     */
    public static boolean hasAmmo(EntityMaid maid, ProjectileWeaponItem weapon) {
        if (weapon instanceof CrossbowItem
                && maid.getOffhandItem().getItem() instanceof FireworkRocketItem) {
            return true;
        }
        return ItemsUtil.findStackSlot(maid.getAvailableInv(true), weapon.getAllSupportedProjectiles()) >= 0;
    }

    /**
     * Entry condition of the ranged attack behaviours (bow / crossbow).
     */
    public static boolean canRangedFight(EntityMaid maid) {
        if (!SurvivalConfig.ENABLED.get() || !SurvivalConfig.FIGHT_HOSTILES.get()
                || !SurvivalConfig.RANGED_WEAPONS.get()) {
            return false;
        }
        if (shouldRetreat(maid)) {
            return false;
        }
        ItemStack mainHand = maid.getMainHandItem();
        if (!(mainHand.getItem() instanceof ProjectileWeaponItem weapon)) {
            return false;
        }
        return hasAmmo(maid, weapon) && hasThreat(maid, THREAT_RADIUS + 8.0D);
    }

    // ------------------------------------------------------------------ torches

    public static boolean hasTorch(EntityMaid maid) {
        return ItemsUtil.findStackSlot(maid.getAvailableInv(true), stack -> stack.is(Items.TORCH)) >= 0;
    }

    /**
     * Puts a torch on the wall next to the given standing position when it is dark there.
     *
     * <p>Used by the shaft digger: the normal torch search of Touhou Little Maid walks to a
     * dark spot first, which does not work deep underground because that search is limited to
     * the maid's restriction area and to eight blocks around her owner.</p>
     *
     * @return true when a torch was consumed and placed
     */
    public static boolean tryPlaceTorch(EntityMaid maid, ServerLevel level, BlockPos feet) {
        if (!SurvivalConfig.PLACE_TORCHES.get() || !hasTorch(maid)) {
            return false;
        }
        if (level.getMaxLocalRawBrightness(feet) >= 9) {
            return false;
        }
        IItemHandlerModifiable inventory = (IItemHandlerModifiable) maid.getAvailableInv(true);
        for (Direction side : Direction.Plane.HORIZONTAL) {
            BlockPos wall = feet.relative(side);
            BlockPos torchPos = wall.above();
            if (!level.getBlockState(wall).isFaceSturdy(level, wall, Direction.UP)) {
                continue;
            }
            BlockState free = level.getBlockState(torchPos);
            if (!free.canBeReplaced() || free.liquid()) {
                continue;
            }
            BlockState torch = Blocks.TORCH.defaultBlockState();
            if (!Blocks.TORCH.canSurvive(torch, level, torchPos)) {
                continue;
            }
            for (int slot = 0; slot < inventory.getSlots(); slot++) {
                if (!inventory.getStackInSlot(slot).is(Items.TORCH)) {
                    continue;
                }
                inventory.extractItem(slot, 1, false);
                level.setBlock(torchPos, torch, 11);
                level.playSound(null, torchPos,
                        torch.getSoundType(level, torchPos, maid).getPlaceSound(),
                        net.minecraft.sounds.SoundSource.BLOCKS, 0.6F, 1.0F);
                maid.swing(InteractionHand.MAIN_HAND);
                log(maid, "placed a torch at " + torchPos.toShortString());
                return true;
            }
        }
        return false;
    }
    public static int healthPercent(EntityMaid maid) {
        return (int) Math.round(maid.getHealth() * 100.0D / Math.max(1.0D, maid.getMaxHealth()));
    }

    public static boolean lowHealth(EntityMaid maid) {
        return healthPercent(maid) <= SurvivalConfig.RETREAT_HEALTH_PERCENT.get();
    }

    /**
     * The maiden flees when she is hurt and something dangerous is around.
     */
    public static boolean shouldRetreat(EntityMaid maid) {
        if (!SurvivalConfig.ENABLED.get()) {
            return false;
        }
        if (!lowHealth(maid)) {
            return false;
        }
        return maid.getLastHurtByMob() != null || hasThreat(maid, THREAT_RADIUS);
    }

    /**
     * Entry condition of the melee attack behaviours.
     */

    /**
     * Target finder used by both the melee and the ranged attack behaviours. It adds the
     * {@link CombatTracker} ignore list on top of the stock selection, so a target she just
     * gave up on is not picked again on the very next tick.
     */
    public static Optional<? extends LivingEntity> findAttackTarget(EntityMaid maid) {
        return CombatTracker.findTarget(maid);
    }

    public static boolean canFight(EntityMaid maid) {
        if (!SurvivalConfig.ENABLED.get() || !SurvivalConfig.FIGHT_HOSTILES.get()) {
            return false;
        }
        if (shouldRetreat(maid)) {
            return false;
        }
        return hasWeapon(maid.getMainHandItem()) && hasThreat(maid, THREAT_RADIUS + 4.0D);
    }

    /**
     * Targets empty farmland only. This is the {@code sow} order: plant the seeds, but never
     * turn a dirt or grass block into new farmland.
     */
    public static boolean isSowTarget(EntityMaid maid, BlockPos pos) {
        if (!(maid.level() instanceof ServerLevel level)) {
            return false;
        }
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof FarmBlock)) {
            return false;
        }
        BlockState above = level.getBlockState(pos.above());
        return above.canBeReplaced() && !above.liquid() && hasCropSeed(maid);
    }

    /**
     * True when the position holds a fully grown crop. This is the only kind of block the
     * harvest order looks for: no tilling, no sowing, no seeds spent.
     */
    public static boolean isHarvestTarget(EntityMaid maid, BlockPos pos) {
        if (!(maid.level() instanceof ServerLevel level)) {
            return false;
        }
        BlockState state = level.getBlockState(pos);
        return state.getBlock() instanceof CropBlock crop && crop.isMaxAge(state);
    }

    public static boolean isGoalAllowed(EntityMaid maid, SurvivalGoal goal) {
        return switch (goal) {
            case WOOD -> SurvivalConfig.CHOP_TREES.get();
            case ORE -> SurvivalConfig.MINE_ORES.get();
            case FARM -> SurvivalConfig.FARM_CROPS.get();
            case SOW -> SurvivalConfig.FARM_CROPS.get();
            case HARVEST -> SurvivalConfig.FARM_CROPS.get();
            case BUILD -> SurvivalConfig.BUILD_HOUSES.get();
            case EXPLORE -> SurvivalConfig.EXPLORE.get();
            case GATHER -> SurvivalConfig.AUTO_CRAFT_TOOLS.get();
            case IDLE -> true;
        };
    }

    /**
     * True while the maiden is on a provisioning detour to build a missing tool.
     */
    public static boolean isGathering(EntityMaid maid) {
        return goalIs(maid, SurvivalGoal.GATHER);
    }

    /**
     * The goal the maiden is really working on: while gathering it is the goal that
     * was interrupted, otherwise the current goal.
     */
    public static SurvivalGoal effectiveGoal(EntityMaid maid) {
        SurvivalState state = SurvivalData.get(maid);
        return state.getGoal() == SurvivalGoal.GATHER ? state.getPendingGoal() : state.getGoal();
    }

    /**
     * Next enabled goal in the fixed rotation order.
     */
    public static SurvivalGoal pickNextGoal(EntityMaid maid, SurvivalGoal current) {
        SurvivalGoal[] order = {SurvivalGoal.WOOD, SurvivalGoal.ORE, SurvivalGoal.FARM, SurvivalGoal.EXPLORE};
        int start = 0;
        for (int i = 0; i < order.length; i++) {
            if (order[i] == current) {
                start = i;
                break;
            }
        }
        for (int step = 1; step <= order.length; step++) {
            SurvivalGoal candidate = order[(start + step) % order.length];
            if (isGoalAllowed(maid, candidate)) {
                return candidate;
            }
        }
        return SurvivalGoal.IDLE;
    }

    /**
     * Re-attaches the autonomous survival work task. Used when the language model (or
     * the player) switched the maid to another work task such as idle, which would
     * silently disable every survival behaviour.
     */
    public static boolean ensureSurvivalTask(EntityMaid maid) {
        if (maid.getTask() != null && MaidSurvivalTask.UID.equals(maid.getTask().getUid())) {
            return true;
        }
        return TaskManager.findTask(MaidSurvivalTask.UID).map(task -> {
            maid.setTask(task);
            log(maid, "work task restored to " + MaidSurvivalTask.UID);
            return true;
        }).orElse(false);
    }

    public static String currentTaskId(EntityMaid maid) {
        return maid.getTask() == null ? "none" : maid.getTask().getUid().toString();
    }
    public static void log(EntityMaid maid, String message) {
        if (SurvivalConfig.DEBUG_LOG.get()) {
            MaidSurvivalAI.LOGGER.info("[MaidSurvivalAI] {} ({}): {}",
                    maid.getName().getString(), maid.getUUID(), message);
        }
    }

    public static String describeGoal(EntityMaid maid) {
        SurvivalState state = SurvivalData.get(maid);
        return "%s (%s)".formatted(state.getGoal().getSerializedName(),
                state.isForced() ? "manually set" : "automatic rotation");
    }

    public static String describeStatus(EntityMaid maid) {
        StringBuilder builder = new StringBuilder();
        builder.append("current goal: ").append(describeGoal(maid));
        builder.append("; health: ").append((int) maid.getHealth()).append('/').append((int) maid.getMaxHealth())
                .append(" (").append(healthPercent(maid)).append("%)");
        builder.append("; hunger: ").append(maid.getHunger());
        builder.append("; main hand: ").append(maid.getMainHandItem().getHoverName().getString());
        builder.append("; has weapon: ").append(hasWeapon(maid.getMainHandItem()));
        builder.append("; has crop seeds: ").append(hasCropSeed(maid));
        SurvivalState statusState = SurvivalData.peek(maid);
        builder.append("; home mode: ").append(maid.isHomeModeEnable());
        builder.append("; home mode lifted for a shaft: ")
                .append(statusState != null && statusState.isHomeModeSuspended());
        builder.append("; nearby monsters: ").append(nearestMonster(maid, THREAT_RADIUS).isPresent());
        builder.append("; ignored targets: ").append(CombatTracker.ignoredCount(maid));
        builder.append("; tilling: ").append(mayTill(maid) ? "allowed" : "explicit order only");
        builder.append("; tool plan: ").append(toolPlan(maid));
        builder.append("; shaft mining: ").append(shaftMining(maid));
        builder.append("; build site: ").append(describeBuildSite(maid, statusState));
        builder.append("; backpack: ").append(InventoryCleanup.usagePercent(maid)).append("% full, ")
                .append(InventoryCleanup.freeSlots(maid)).append(" free slot(s)");
        builder.append("; task lock: ").append(isTaskLocked(maid));
        builder.append("; position: ").append(maid.blockPosition().toShortString());
        return builder.toString();
    }

    /**
     * True when the owner ordered mining and shaft digging is allowed, i.e. the
     * maiden may dig her own staircase down to look for ores.
     */
    public static boolean shaftMining(EntityMaid maid) {
        SurvivalState state = SurvivalData.get(maid);
        return SurvivalConfig.ENABLED.get() && SurvivalConfig.MINE_ORES.get() && SurvivalConfig.MINE_SHAFTS.get()
                && state.isForced() && state.getGoal() == SurvivalGoal.ORE;
    }

    /**
     * True when AI driven task switching is refused for this maid: the feature is enabled in the
     * config and the player did not unlock her. Manual switching through the GUI is never blocked.
     */
    /**
     * True when the player ordered the build goal and the hut feature is enabled.
     */
    public static boolean houseBuilding(EntityMaid maid) {
        SurvivalState state = SurvivalData.get(maid);
        return SurvivalConfig.ENABLED.get() && SurvivalConfig.BUILD_HOUSES.get()
                && state.isForced() && state.getGoal() == SurvivalGoal.BUILD;
    }

    /**
     * Human readable progress of the current hut, e.g. {@code 5x5 hut at 12, 64, -3 (23 blocks left)}.
     */
    public static String describeBuildSite(EntityMaid maid, SurvivalState state) {
        if (state == null || state.getBuildSite() == null) {
            return "none";
        }
        BlockPos site = state.getBuildSite();
        if (!(maid.level() instanceof ServerLevel level)) {
            return site.toShortString();
        }
        return "%s (%d blocks left)".formatted(site.toShortString(), HouseBlueprint.remaining(level, site));
    }

    /**
     * Forgets the chosen building site so the next build order picks a fresh spot.
     */
    public static void resetBuildSite(EntityMaid maid) {
        SurvivalState state = SurvivalData.peek(maid);
        if (state == null || state.getBuildSite() == null) {
            return;
        }
        state.clearBuildSite();
        SurvivalData.sync(maid, state);
        log(maid, "forgot the previous building site");
    }


    public static boolean isTaskLocked(EntityMaid maid) {
        return SurvivalConfig.TASK_LOCK.get() && SurvivalData.get(maid).isLocked();
    }

    /**
     * Toggles the AI task lock of one maid and syncs it to the client.
     */
    public static void setTaskLocked(EntityMaid maid, boolean locked) {
        SurvivalState state = SurvivalData.get(maid);
        state.setLocked(locked);
        SurvivalData.sync(maid, state);
        log(maid, "AI task lock " + (locked ? "enabled" : "disabled"));
    }

    /**
     * Lifts the Touhou Little Maid home mode restriction while a staircase shaft is dug.
     *
     * <p>Home mode keeps the maiden inside a sphere around her schedule point and
     * {@code SchedulePos#tick} teleports her back every 40 ticks once she is more than
     * radius + 4 blocks away. A shaft deeper than that sphere would therefore end in a
     * surprise teleport home, so the restriction is lifted while she digs and restored
     * later by {@link #restoreHomeMode}.</p>
     */
    /**
     * Remembers the surface level where the current staircase shaft started.
     *
     * <p>While she is below that level the normal ore search stays disabled, so the shaft is
     * actually finished instead of pulling her back up to the surface every few steps.</p>
     */
    public static void markShaftTop(EntityMaid maid) {
        SHAFT_TOPS.putIfAbsent(maid.getUUID(), maid.blockPosition().getY());
    }

    /**
     * True when she already dug below the surface level of her current shaft.
     */
    public static boolean belowShaftTop(EntityMaid maid) {
        Integer top = SHAFT_TOPS.get(maid.getUUID());
        return top != null && maid.blockPosition().getY() < top;
    }

    /**
     * Forgets the shaft surface level, i.e. the next mining order starts a fresh shaft.
     */
    public static void clearShaftTop(EntityMaid maid) {
        SHAFT_TOPS.remove(maid.getUUID());
    }

    /**
     * Keeps the follow behaviour from walking her back out of a shaft.
     *
     * <p>Home mode has to be lifted so {@code SchedulePos} does not teleport her home, but with
     * home mode off {@code MaidFollowOwnerTask} takes over and walks her back to the owner as
     * soon as she is more than {@code getRestrictRadius() - 2} blocks away. A wide restriction
     * radius keeps the owner "close enough" for that check while she stays in the shaft.</p>
     */
    public static void applyMiningLeash(EntityMaid maid) {
        if (maid.isHomeModeEnable()) {
            return;
        }
        if ((int) maid.getRestrictRadius() == MINING_LEASH) {
            return;
        }
        maid.restrictTo(maid.blockPosition(), MINING_LEASH);
    }

    public static void suspendHomeMode(EntityMaid maid) {
        SurvivalState state = SurvivalData.peek(maid);
        if (state == null || state.isHomeModeSuspended() || !maid.isHomeModeEnable()) {
            return;
        }
        long gameTime = maid.level().getGameTime();
        maid.setHomeModeEnable(false);
        state.setHomeModeSuspendedAt(gameTime > 0L ? gameTime : 1L);
        SurvivalData.sync(maid, state);
        log(maid, "lifted the home mode restriction for the mining shaft");
    }

    /**
     * Restores the normal work radius after a shaft, so the wide mining leash does not leak
     * into following the owner around.
     */
    public static void relaxMiningLeash(EntityMaid maid) {
        if (maid.isHomeModeEnable()) {
            return;
        }
        int range = SurvivalConfig.WORK_RANGE.get();
        if (range <= 0) {
            range = 12;
        }
        if ((int) maid.getRestrictRadius() != range) {
            maid.restrictTo(maid.blockPosition(), range);
        }
    }

    /**
     * Restores a lifted home mode restriction, but only when the mining order is over so that
     * the restoration never interrupts a shaft.
     */
    public static void restoreHomeMode(EntityMaid maid) {
        if (!shaftMining(maid)) {
            clearShaftTop(maid);
            relaxMiningLeash(maid);
        }
        SurvivalState state = SurvivalData.peek(maid);
        if (state == null || !state.isHomeModeSuspended()) {
            return;
        }
        if (maid.isHomeModeEnable()) {
            state.setHomeModeSuspendedAt(0L);
            SurvivalData.sync(maid, state);
            return;
        }
        if (shaftMining(maid)) {
            // Keep it lifted for the whole mining order. Restoring it as soon as she is back
            // inside the sphere made SchedulePos walk her home every 40 ticks, so she only
            // managed one step (two blocks) before climbing out again and starting elsewhere.
            return;
        }
        forceRestoreHomeMode(maid);
    }

    /**
     * Restores the home mode restriction unconditionally. Used by explicit player resets and by
     * the tick guard when she is no longer on the survival task.
     */
    public static void forceRestoreHomeMode(EntityMaid maid) {
        clearShaftTop(maid);
        SurvivalState state = SurvivalData.peek(maid);
        if (state == null || !state.isHomeModeSuspended()) {
            return;
        }
        state.setHomeModeSuspendedAt(0L);
        SurvivalData.sync(maid, state);
        maid.setHomeModeEnable(true);
        log(maid, "restored the home mode restriction");
    }
    /**
     * Short description of the self provisioning state, shown by the AI status tool.
     */
    public static String toolPlan(EntityMaid maid) {
        String plan = ToolCrafting.describe(maid);
        if (isGathering(maid)) {
            return plan + " (gathering materials for it)";
        }
        return plan;
    }

    private SurvivalLogic() {
    }
}
