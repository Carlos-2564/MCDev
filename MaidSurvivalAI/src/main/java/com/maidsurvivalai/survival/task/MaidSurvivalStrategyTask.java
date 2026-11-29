package com.maidsurvivalai.survival.task;

import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidCheckRateTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.maidsurvivalai.SurvivalConfig;
import com.maidsurvivalai.survival.SurvivalData;
import com.maidsurvivalai.survival.SurvivalGoal;
import com.maidsurvivalai.survival.InventoryCleanup;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.maidsurvivalai.survival.SurvivalState;
import com.google.common.collect.ImmutableMap;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;

/**
 * Rotates the survival goal every {@code goalDurationTicks} and keeps the tool
 * needed by the current goal in the maiden main hand.
 */
public class MaidSurvivalStrategyTask extends MaidCheckRateTask {

    public MaidSurvivalStrategyTask() {
        super(ImmutableMap.of());
        this.setMaxCheckRate(40);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, EntityMaid maid) {
        if (!super.checkExtraStartConditions(level, maid)) {
            return false;
        }
        return SurvivalConfig.ENABLED.get();
    }

    @Override
    protected void start(ServerLevel level, EntityMaid maid, long gameTime) {
        // A mining order may have lifted the home mode restriction; put it back as soon as
        // the order is over so she returns to her normal work area.
        SurvivalLogic.restoreHomeMode(maid);
        SurvivalState state = SurvivalData.get(maid);
        long duration = SurvivalConfig.GOAL_DURATION_TICKS.get();
        boolean uninitialized = state.getStartedAt() <= 0L;
        // A provisioning detour is not a goal of its own: it ends when the tool
        // exists or when MaidSurvivalCraftTask gives up.
        boolean gathering = state.getGoal() == SurvivalGoal.GATHER;
        boolean expired = !state.isForced() && !gathering && gameTime - state.getStartedAt() >= duration;

        if (uninitialized || expired || !SurvivalLogic.isGoalAllowed(maid, state.getGoal())) {
            SurvivalGoal next = SurvivalLogic.pickNextGoal(maid, state.getGoal());
            state.setGoal(next);
            state.setForced(false);
            state.setStartedAt(gameTime);
            SurvivalData.set(maid, state);
            SurvivalLogic.log(maid, "goal -> " + next.getSerializedName());
            maid.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
            maid.getBrain().eraseMemory(InitEntities.TARGET_POS.get());
        }

        // Backpack hygiene: without it every new ore, crop or crafted tool would be
        // dropped on the ground once the inventory is full.
        if (InventoryCleanup.shouldClean(maid)) {
            InventoryCleanup.tryFree(maid, level);
        }

        if (SurvivalLogic.hasThreat(maid, SurvivalLogic.THREAT_RADIUS)) {
            SurvivalLogic.ensureWeapon(maid);
        }

        switch (SurvivalLogic.effectiveGoal(maid)) {
            case WOOD -> SurvivalLogic.ensureAxe(maid);
            case ORE -> SurvivalLogic.ensurePickaxe(maid);
            case FARM -> SurvivalLogic.ensureHoe(maid);
            default -> {
            }
        }
    }

    @Override
    protected boolean canStillUse(ServerLevel level, EntityMaid maid, long gameTime) {
        return false;
    }
}