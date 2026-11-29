package com.maidsurvivalai.survival.task;

import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidMoveToPredicateBlockTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import net.minecraft.core.BlockPos;

import javax.annotation.Nullable;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

/**
 * {@link MaidMoveToPredicateBlockTask} with a bounded horizontal search area.
 *
 * <p>The stock search uses {@code maid.getRestrictRadius()} as its horizontal range. That is
 * fine for the Touhou Little Maid default of twelve blocks, but this mod raises the work range
 * so the maiden covers more ground, and a search over that whole area would be needlessly
 * expensive: the spiral visits every column once per attempt.</p>
 *
 * <p>Capping the search keeps the cost of one attempt predictable while she can still walk to
 * a target she already picked up.</p>
 */
public class MaidSurvivalMoveTask extends MaidMoveToPredicateBlockTask {

    private static final int MAX_HORIZONTAL_SEARCH = 16;

    public MaidSurvivalMoveTask(float movementSpeed, int verticalSearchRange,
                                @Nullable Predicate<EntityMaid> searchCondition,
                                @Nullable BiPredicate<EntityMaid, BlockPos> blockPredicate) {
        super(movementSpeed, verticalSearchRange, searchCondition, blockPredicate);
    }

    @Override
    protected int getHorizontalSearchRange(EntityMaid maid) {
        return Math.min(super.getHorizontalSearchRange(maid), MAX_HORIZONTAL_SEARCH);
    }
}