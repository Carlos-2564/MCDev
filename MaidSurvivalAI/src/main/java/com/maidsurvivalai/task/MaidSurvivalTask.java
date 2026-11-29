package com.maidsurvivalai.task;

import com.github.tartaricacid.touhoulittlemaid.api.task.IAttackTask;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidArriveAtBlockTask;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidMeleeAttack;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidMoveToPredicateBlockTask;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidUseShieldTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.SurvivalConfig;
import com.maidsurvivalai.survival.SurvivalGoal;
import com.maidsurvivalai.survival.SurvivalLogic;
import com.maidsurvivalai.survival.ToolCrafting;
import com.maidsurvivalai.survival.task.MaidSurvivalBowShootTask;
import com.maidsurvivalai.survival.task.MaidSurvivalExtinguishTask;
import com.maidsurvivalai.survival.task.MaidSurvivalArriveTask;
import com.maidsurvivalai.survival.task.MaidSurvivalBuildTask;
import com.maidsurvivalai.survival.task.MaidSurvivalCraftTask;
import com.maidsurvivalai.survival.task.MaidSurvivalDigShaftTask;
import com.maidsurvivalai.survival.task.MaidSurvivalExploreTask;
import com.maidsurvivalai.survival.task.MaidSurvivalHarvest;
import com.maidsurvivalai.survival.task.MaidSurvivalMoveTask;
import com.maidsurvivalai.survival.task.MaidSurvivalRetreatTask;
import com.maidsurvivalai.survival.task.MaidSurvivalStrategyTask;
import com.github.tartaricacid.touhoulittlemaid.api.task.IRangedAttackTask;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidAttackStrafingTask;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidCrossbowAttack;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidExtinguishingTask;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidRangedWalkToTarget;
import com.github.tartaricacid.touhoulittlemaid.entity.task.TaskBowAttack;
import com.github.tartaricacid.touhoulittlemaid.entity.task.TaskManager;
import com.mojang.datafixers.util.Pair;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.behavior.BehaviorControl;
import net.minecraft.world.entity.ai.behavior.SetWalkTargetFromAttackTargetIfTargetOutOfReach;
import net.minecraft.world.entity.ai.behavior.StartAttacking;
import net.minecraft.world.entity.ai.behavior.StopAttackingIfTargetInvalid;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.Tags;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * The "autonomous survival" work task. Instead of implementing its own path
 * finding it composes the behaviours that Touhou Little Maid already ships and
 * only adds the survival specific decision layer.
 */
public class MaidSurvivalTask implements IRangedAttackTask {

    public static final ResourceLocation UID = new ResourceLocation("maidsurvivalai", "survival");

    @Override
    public ResourceLocation getUid() {
        return UID;
    }

    @Override
    public ItemStack getIcon() {
        return Items.IRON_AXE.getDefaultInstance();
    }

    @Override
    public SoundEvent getAmbientSound(EntityMaid maid) {
        return null;
    }

    @Override
    public boolean isWeapon(EntityMaid maid, ItemStack stack) {
        return SurvivalLogic.hasWeapon(stack);
    }

    @Override
    public String getMaidActionSummary() {
        // Shown inside the task_id description of TLM's switch_work_task tool, so this
        // text is also what steers the language model towards keeping this task.
        return "Autonomous survival: mines ores, chops trees, farms and explores on her own, crafting missing tools. "
                + "Keep this task for mining or gathering orders and use set_survival_goal to choose her focus.";
    }

    @Override
    public void performRangedAttack(EntityMaid shooter, LivingEntity target, float distanceFactor) {
        if (shooter.getMainHandItem().getItem() instanceof CrossbowItem) {
            // The crossbow behaviour charges the weapon itself and only calls back here once
            // the bolt is ready.
            shooter.performCrossbowAttack(shooter, 1.6F);
            return;
        }
        // Reuse the stock bow maths of Touhou Little Maid (arrow damage, Infinity, pickup).
        TaskManager.findTask(TaskBowAttack.UID)
                .filter(task -> task instanceof IRangedAttackTask)
                .map(task -> (IRangedAttackTask) task)
                .ifPresent(task -> task.performRangedAttack(shooter, target, distanceFactor));
    }

    @Override
    public boolean canSee(EntityMaid maid, LivingEntity target) {
        ItemStack mainHand = maid.getMainHandItem();
        if (mainHand.getItem() instanceof ProjectileWeaponItem weapon) {
            double range = Math.max(8.0D, weapon.getDefaultProjectileRange());
            return maid.distanceTo(target) <= range && BehaviorUtils.canSee(maid, target);
        }
        return BehaviorUtils.canSee(maid, target);
    }


    @Override
    public List<Pair<Integer, BehaviorControl<? super EntityMaid>>> createBrainTasks(EntityMaid maid) {
        List<Pair<Integer, BehaviorControl<? super EntityMaid>>> behaviors = new ArrayList<>();

        // Survival has the highest priority: a hurt maiden runs before she fights.
        behaviors.add(Pair.of(3, new MaidSurvivalRetreatTask()));

        // Fire fighting: Touhou Little Maid extinguisher item when she holds one, plus a
        // water bucket fallback so she does not keep burning after a lava dip.
        behaviors.add(Pair.of(4, new MaidExtinguishingTask(0.7F)));
        behaviors.add(Pair.of(4, new MaidSurvivalExtinguishTask()));

        // Ranged combat. A bow or a crossbow has no attack damage attribute, so the melee
        // gate below never fires for them and both behaviour sets can coexist.
        behaviors.add(Pair.of(4, StartAttacking.create(SurvivalLogic::canRangedFight,
                SurvivalLogic::findAttackTarget)));
        behaviors.add(Pair.of(4, StopAttackingIfTargetInvalid.create(target -> !SurvivalLogic.canRangedFight(maid))));
        behaviors.add(Pair.of(4, MaidRangedWalkToTarget.create(0.6F)));
        behaviors.add(Pair.of(4, new MaidAttackStrafingTask()));
        behaviors.add(Pair.of(4, new MaidSurvivalBowShootTask()));
        behaviors.add(Pair.of(4, new MaidCrossbowAttack()));

        Predicate<EntityMaid> canFight = SurvivalLogic::canFight;
        Function<EntityMaid, Optional<? extends LivingEntity>> findTarget = SurvivalLogic::findAttackTarget;
        behaviors.add(Pair.of(5, StartAttacking.create(canFight, findTarget)));
        behaviors.add(Pair.of(5, StopAttackingIfTargetInvalid.create(target -> !SurvivalLogic.canFight(maid))));
        behaviors.add(Pair.of(5, SetWalkTargetFromAttackTargetIfTargetOutOfReach.create(0.6F)));
        behaviors.add(Pair.of(5, MaidMeleeAttack.create(20)));
        behaviors.add(Pair.of(5, new MaidUseShieldTask()));

        behaviors.add(Pair.of(6, new MaidSurvivalStrategyTask()));
        // Self provisioning runs below combat and goal selection, but above gathering.
        behaviors.add(Pair.of(7, new MaidSurvivalCraftTask()));

        // Chopping wood: either as the current goal, or to supply a missing tool.
        Predicate<EntityMaid> canChop = m -> (SurvivalLogic.goalIs(m, SurvivalGoal.WOOD) && SurvivalLogic.ensureAxe(m))
                || (SurvivalLogic.isGathering(m) && ToolCrafting.needsWood(m))
                || (SurvivalLogic.goalIs(m, SurvivalGoal.BUILD) && SurvivalConfig.BUILD_GATHERS_MATERIALS.get()
                && SurvivalConfig.CHOP_TREES.get() && !MaidSurvivalBuildTask.hasMaterials(m));
        BiPredicate<EntityMaid, BlockPos> isLog = (m, pos) -> m.level().getBlockState(pos).is(BlockTags.LOGS)
                && m.canDestroyBlock(pos);
        behaviors.add(Pair.of(8, new MaidSurvivalMoveTask(0.65F, 3, canChop, isLog)));
        // One arrival behaviour for every goal: it dispatches on the targeted block. Multiple
        // stock arrival behaviours would clear each other's TARGET_POS (see MaidSurvivalArriveTask).
        behaviors.add(Pair.of(9, new MaidSurvivalArriveTask(2.0D)));

        // Mining ores.
        Predicate<EntityMaid> canMine = m -> SurvivalLogic.goalIs(m, SurvivalGoal.ORE) && SurvivalLogic.ensurePickaxe(m)
                && !SurvivalLogic.belowShaftTop(m);
        BiPredicate<EntityMaid, BlockPos> isOre = (m, pos) -> {
            BlockState state = m.level().getBlockState(pos);
            // Skip ores the current pickaxe cannot harvest, otherwise the vein is
            // destroyed without any drop.
            return state.is(Tags.Blocks.ORES)
                    && m.canDestroyBlock(pos)
                    && m.getMainHandItem().isCorrectToolForDrops(state);
        };
        behaviors.add(Pair.of(10, new MaidSurvivalMoveTask(0.6F, 2, canMine, isOre)));


        // Mining plain stone, only when a missing tool needs cobblestone.
        Predicate<EntityMaid> canGatherStone = m -> (SurvivalLogic.isGathering(m)
                && ToolCrafting.needsStone(m) && SurvivalLogic.ensurePickaxe(m))
                || (SurvivalLogic.goalIs(m, SurvivalGoal.BUILD) && SurvivalConfig.BUILD_GATHERS_MATERIALS.get()
                && SurvivalConfig.MINE_ORES.get() && !MaidSurvivalBuildTask.hasMaterials(m)
                && SurvivalLogic.ensurePickaxe(m));
        BiPredicate<EntityMaid, BlockPos> isStone = (m, pos) -> {
            BlockState state = m.level().getBlockState(pos);
            return (state.is(Blocks.STONE) || state.is(Blocks.DEEPSLATE)) && m.canDestroyBlock(pos);
        };
        // Raising a hut, only while the player holds the build order.
        behaviors.add(Pair.of(11, new MaidSurvivalBuildTask()));

        behaviors.add(Pair.of(12, new MaidSurvivalMoveTask(0.6F, 2, canGatherStone, isStone)));


        // Farming.
        // Harvest order: ripe crops only, and only when the player asked for it.
        Predicate<EntityMaid> canHarvestReady = m -> SurvivalLogic.goalIs(m, SurvivalGoal.HARVEST);
        behaviors.add(Pair.of(13, new MaidSurvivalMoveTask(0.6F, 2, canHarvestReady,
                SurvivalLogic::isHarvestTarget)));
        // farm opens new ground and sows; sow only plants on farmland that already exists.
        Predicate<EntityMaid> canFarm = m -> (SurvivalLogic.goalIs(m, SurvivalGoal.FARM)
                && (SurvivalLogic.hasCropSeed(m) || SurvivalLogic.isHoe(m.getMainHandItem())))
                || (SurvivalLogic.goalIs(m, SurvivalGoal.SOW) && SurvivalLogic.hasCropSeed(m));
        BiPredicate<EntityMaid, BlockPos> isPlantTarget = (m, pos) -> SurvivalLogic.goalIs(m, SurvivalGoal.SOW)
                ? SurvivalLogic.isSowTarget(m, pos)
                : SurvivalLogic.isFarmTarget(m, pos);
        behaviors.add(Pair.of(14, new MaidSurvivalMoveTask(0.6F, 2, canFarm, isPlantTarget)));

        // Out of seeds: cut grass and ferns to find wheat seeds again.
        Predicate<EntityMaid> needsSeeds = m -> SurvivalConfig.FARM_CROPS.get()
                && SurvivalConfig.GATHER_SEEDS.get()
                && (SurvivalLogic.goalIs(m, SurvivalGoal.FARM) || SurvivalLogic.goalIs(m, SurvivalGoal.SOW))
                && !SurvivalLogic.hasCropSeed(m);
        BiPredicate<EntityMaid, BlockPos> isSeedGrass = (m, pos) -> m.canDestroyBlock(pos)
                && SurvivalLogic.isSeedGrass(m.level().getBlockState(pos));
        behaviors.add(Pair.of(15, new MaidSurvivalMoveTask(0.6F, 2, needsSeeds, isSeedGrass)));

        // Exploring.
        behaviors.add(Pair.of(16, new MaidSurvivalExploreTask()));

        // Digging a staircase shaft, only while the owner explicitly ordered mining.
        behaviors.add(Pair.of(17, new MaidSurvivalDigShaftTask()));

        SurvivalLogic.log(maid, "brain tasks built: " + behaviors.size());
        return behaviors;
    }
}
