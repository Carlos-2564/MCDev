package com.maidsurvivalai.survival.task;

import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidCheckRateTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.ImmutableMap;
import com.maidsurvivalai.SurvivalConfig;
import com.maidsurvivalai.survival.HouseBlueprint;
import com.maidsurvivalai.survival.SurvivalData;
import com.maidsurvivalai.survival.SurvivalGoal;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.maidsurvivalai.survival.SurvivalState;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.items.IItemHandlerModifiable;

import javax.annotation.Nullable;

/**
 * Raises {@link HouseBlueprint} one block per check, only while the player holds the
 * {@code build} order.
 *
 * <p>It never runs during the automatic rotation: the entry condition requires
 * {@link SurvivalState#isForced()} on top of {@code goal == BUILD}, exactly like shaft
 * mining. Building also takes precedence over the gathering behaviours only because it
 * sits at priority 11, above stone gathering and below mining.</p>
 */
public class MaidSurvivalBuildTask extends MaidCheckRateTask {

    /** How far from the next block she may stand before walking over. */
    private static final double REACH_SQR = 25.0D;
    /**
     * A stored site further away than this is considered abandoned: the player moved base (or she
     * was teleported away by following) and a hut on the other side of the map is useless.
     */
    private static final double SITE_ABANDON_SQR = 64.0D * 64.0D;

    public MaidSurvivalBuildTask() {
        super(ImmutableMap.of());
        this.setMaxCheckRate(10);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, EntityMaid maid) {
        return super.checkExtraStartConditions(level, maid)
                && SurvivalConfig.ENABLED.get()
                && SurvivalConfig.BUILD_HOUSES.get()
                && SurvivalLogic.goalIs(maid, SurvivalGoal.BUILD)
                && SurvivalLogic.state(maid).isForced()
                && !SurvivalLogic.shouldRetreat(maid)
                && findMaterial(maid) >= 0;
    }

    @Override
    protected void start(ServerLevel level, EntityMaid maid, long gameTime) {
        SurvivalState state = SurvivalLogic.state(maid);
        BlockPos anchor = state.getBuildSite();
        if (anchor != null && maid.distanceToSqr(Vec3.atCenterOf(anchor)) > SITE_ABANDON_SQR) {
            SurvivalLogic.log(maid, "the old building site at " + anchor.toShortString()
                    + " is too far away now, looking for a new one");
            state.clearBuildSite();
            anchor = null;
        }
        if (anchor == null) {
            anchor = HouseBlueprint.findSite(level, maid);
            if (anchor == null) {
                SurvivalLogic.log(maid, "could not find a flat 5x5 spot to build on");
                return;
            }
            state.setBuildSite(anchor);
            SurvivalData.sync(maid, state);
            SurvivalLogic.log(maid, "picked a building site at " + anchor.toShortString());
        }

        BlockPos target = HouseBlueprint.nextMissing(level, anchor);
        if (target == null) {
            SurvivalLogic.log(maid, "the house at " + anchor.toShortString() + " is finished");
            // The order is done: hand her back to the automatic rotation instead of leaving her
            // standing next to the finished hut forever.
            SurvivalLogic.resetBuildSite(maid);
            state.setForced(false);
            state.setGoal(SurvivalGoal.IDLE);
            state.setStartedAt(0L);
            SurvivalData.sync(maid, state);
            maid.getBrain().eraseMemory(net.minecraft.world.entity.ai.memory.MemoryModuleType.WALK_TARGET);
            return;
        }
        if (maid.distanceToSqr(Vec3.atCenterOf(target)) > REACH_SQR) {
            walkToStandSpot(level, maid, anchor, target);
            return;
        }

        if (target.equals(maid.blockPosition()) || target.equals(maid.blockPosition().above())) {
            // Never wall herself in: step out of the doorway first, then continue.
            BlockPos outside = anchor.offset(0, 0, -(HouseBlueprint.HALF + 2));
            BehaviorUtils.setWalkAndLookTargetMemories(maid, outside, 0.6F, 1);
            return;
        }

        int slot = findMaterial(maid);
        if (slot < 0 || !maid.canPlaceBlock(target)) {
            return;
        }
        IItemHandlerModifiable inventory = (IItemHandlerModifiable) maid.getAvailableInv(true);
        ItemStack material = inventory.getStackInSlot(slot).copyWithCount(1);
        // Touhou Little Maid places with a null player, so the stack is not consumed by the
        // placement itself; take the block out of her inventory by hand afterwards.
        if (maid.placeItemBlock(target, material)) {
            inventory.extractItem(slot, 1, false);
            maid.swing(InteractionHand.MAIN_HAND);
            SurvivalLogic.log(maid, "placed " + material.getHoverName().getString()
                    + " at " + target.toShortString());
        }
    }

    /**
     * Walks to a spot she can actually stand on next to the block she wants to place.
     *
     * <p>Walking straight at the blueprint block is a trap for the upper wall layers: the cell
     * below it is already a finished wall, so the path goes nowhere and she would stand around
     * with a WALK_TARGET she can never reach. A neighbouring floor cell does the job because
     * placing is not limited to melee reach.</p>
     */
    private static void walkToStandSpot(ServerLevel level, EntityMaid maid, BlockPos anchor, BlockPos target) {
        BlockPos best = null;
        double bestDistance = Double.MAX_VALUE;
        for (int dy : new int[]{0, -1, -2}) {
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                BlockPos feet = target.relative(direction).offset(0, dy, 0);
                if (feet.equals(maid.blockPosition())) {
                    return;
                }
                BlockState feetState = level.getBlockState(feet);
                BlockState belowState = level.getBlockState(feet.below());
                if (!feetState.canBeReplaced() || feetState.liquid()) {
                    continue;
                }
                if (!level.getBlockState(feet.above()).canBeReplaced()) {
                    continue;
                }
                if (!belowState.isFaceSturdy(level, feet.below(), Direction.UP)) {
                    continue;
                }
                if (!maid.canPathReach(feet)) {
                    continue;
                }
                double distance = maid.distanceToSqr(Vec3.atCenterOf(feet));
                if (distance < bestDistance) {
                    bestDistance = distance;
                    best = feet;
                }
            }
        }
        if (best == null) {
            best = anchor.offset(0, 0, -(HouseBlueprint.HALF + 2));
        }
        BehaviorUtils.setWalkAndLookTargetMemories(maid, best, 0.6F, 1);
    }

    @Override
    protected boolean canStillUse(ServerLevel level, EntityMaid maid, long gameTime) {
        // One block per check: the hut grows at a readable pace and the build never hogs the
        // priority slot for more than a tick or two.
        return false;
    }

    /**
     * Slot of a block she can build with: planks first, then cobblestone, then logs. Mixed
     * palettes are allowed on purpose - the hut simply uses whatever is in the front slot.
     */
    private static int findMaterial(EntityMaid maid) {
        IItemHandlerModifiable inventory = (IItemHandlerModifiable) maid.getAvailableInv(true);
        for (int pass = 0; pass < 3; pass++) {
            for (int slot = 0; slot < inventory.getSlots(); slot++) {
                ItemStack stack = inventory.getStackInSlot(slot);
                if (!stack.isEmpty() && isBuildMaterial(stack, pass)) {
                    return slot;
                }
            }
        }
        return -1;
    }

    private static boolean isBuildMaterial(ItemStack stack, int pass) {
        return switch (pass) {
            case 0 -> stack.is(ItemTags.PLANKS);
            case 1 -> stack.is(Items.COBBLESTONE) || stack.is(Items.STONE)
                    || stack.is(Items.STONE_BRICKS) || stack.is(Items.COBBLED_DEEPSLATE)
                    || stack.is(Items.DEEPSLATE_BRICKS);
            default -> stack.is(ItemTags.LOGS);
        };
    }

    /**
     * True when she carries at least one block this order can use.
     */
    public static boolean hasMaterials(EntityMaid maid) {
        return findMaterial(maid) >= 0;
    }
}