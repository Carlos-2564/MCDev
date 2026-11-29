package com.maidsurvivalai.survival.task;

import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.task.MaidCheckRateTask;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.ImmutableMap;
import com.maidsurvivalai.SurvivalConfig;
import com.maidsurvivalai.survival.SurvivalLogic;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemHandlerHelper;

/**
 * Puts the maiden out with a water bucket she carries: the fire is cleared and the
 * bucket turns into an empty bucket, so it costs a real resource instead of being free
 * damage immunity.
 *
 * <p>Touhou Little Maid own extinguisher item is handled by its stock
 * {@code MaidExtinguishingTask}, which also covers the owner and nearby pets.</p>
 */
public class MaidSurvivalExtinguishTask extends MaidCheckRateTask {

    public MaidSurvivalExtinguishTask() {
        super(ImmutableMap.of());
        this.setMaxCheckRate(10);
    }

    @Override
    protected boolean checkExtraStartConditions(ServerLevel level, EntityMaid maid) {
        return super.checkExtraStartConditions(level, maid)
                && SurvivalConfig.ENABLED.get()
                && SurvivalConfig.EXTINGUISH_WITH_BUCKET.get()
                && maid.isOnFire()
                && findWaterBucket(maid) >= 0;
    }

    @Override
    protected void start(ServerLevel level, EntityMaid maid, long gameTime) {
        int slot = findWaterBucket(maid);
        if (slot < 0) {
            return;
        }
        IItemHandlerModifiable inventory = (IItemHandlerModifiable) maid.getAvailableInv(true);
        ItemStack bucket = inventory.getStackInSlot(slot);
        boolean single = bucket.getCount() <= 1;
        inventory.extractItem(slot, 1, false);
        maid.extinguishFire();
        ItemStack empty = new ItemStack(Items.BUCKET);
        if (single) {
            // Write the empty bucket back into the freed slot so the inventory does not
            // shuffle around while she is fighting for her life.
            inventory.setStackInSlot(slot, empty);
        } else {
            ItemStack leftover = ItemHandlerHelper.insertItemStacked(maid.getAvailableInv(false), empty, false);
            if (!leftover.isEmpty()) {
                level.addFreshEntity(new ItemEntity(level, maid.getX(), maid.getY() + 0.4D, maid.getZ(), leftover));
            }
        }
        maid.swing(InteractionHand.MAIN_HAND);
        SurvivalLogic.log(maid, "put herself out with a water bucket");
    }

    private static int findWaterBucket(EntityMaid maid) {
        IItemHandlerModifiable inventory = (IItemHandlerModifiable) maid.getAvailableInv(true);
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            if (inventory.getStackInSlot(slot).is(Items.WATER_BUCKET)) {
                return slot;
            }
        }
        return -1;
    }
}