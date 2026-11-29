package com.maidsurvivalai.survival;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.SurvivalConfig;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.wrapper.PlayerMainInvWrapper;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Predicate;

/**
 * Backpack housekeeping.
 *
 * <p>A survival maiden fills her inventory with cobblestone, dirt, gravel and seeds long
 * before she owns enough ores. Without this helper everything collected afterwards is
 * popped out on the ground and despawns - including freshly crafted tools and harvested
 * crops. This class drops cheap junk stacks until a few slots are free again.</p>
 *
 * <p>Only stacks on the junk list are touched. Tools, weapons, food, ores, logs, planks
 * and seeds are never thrown away. Junk is handed to the owner when he is close enough,
 * and only dropped on the ground when there is no owner to take it.</p>
 */
public final class InventoryCleanup {

    /** Free slots the maiden should have before she starts collecting again. */
    private static final int MIN_FREE_SLOTS = 3;

    /** How far away the owner may be and still receive junk. */
    private static final double OWNER_REACH = 24.0D;

    private static final Predicate<ItemStack> JUNK = stack -> stack.is(Items.COBBLESTONE)
            || stack.is(Items.COBBLED_DEEPSLATE)
            || stack.is(Items.DEEPSLATE)
            || stack.is(Items.GRAVEL)
            || stack.is(Items.DIRT)
            || stack.is(Items.COARSE_DIRT)
            || stack.is(Items.ROOTED_DIRT)
            || stack.is(Items.SAND)
            || stack.is(Items.RED_SAND)
            || stack.is(Items.ANDESITE)
            || stack.is(Items.DIORITE)
            || stack.is(Items.GRANITE)
            || stack.is(Items.TUFF)
            || stack.is(Items.CALCITE)
            || stack.is(Items.NETHERRACK)
            || stack.is(Items.BASALT)
            || stack.is(Items.BLACKSTONE)
            || stack.is(Items.CLAY)
            || stack.is(Items.FLINT);


    /** How long a dropped stack stays unpickable for maids (dropped items despawn after 6000). */
    private static final long GUARD_TICKS = 6200L;

    /**
     * Stacks this class dropped, keyed by item entity UUID with the game time they may be
     * picked up again. Maids are blocked from picking their own junk back up; players are
     * not affected.
     */
    private static final Map<UUID, Long> GUARDED = new HashMap<>();

    private InventoryCleanup() {
    }

    public static int totalSlots(EntityMaid maid) {
        return maid.getAvailableInv(true).getSlots();
    }

    public static int freeSlots(EntityMaid maid) {
        IItemHandler inventory = maid.getAvailableInv(true);
        int free = 0;
        for (int slot = 0; slot < inventory.getSlots(); slot++) {
            if (inventory.getStackInSlot(slot).isEmpty()) {
                free++;
            }
        }
        return free;
    }

    public static boolean hasFreeSlot(EntityMaid maid) {
        return freeSlots(maid) > 0;
    }

    public static int usagePercent(EntityMaid maid) {
        int total = totalSlots(maid);
        if (total <= 0) {
            return 0;
        }
        return (total - freeSlots(maid)) * 100 / total;
    }

    /**
     * True when cleaning is enabled and the backpack is over the configured fill
     * percentage or has no free slot at all.
     */
    public static boolean shouldClean(EntityMaid maid) {
        if (!SurvivalConfig.INVENTORY_CLEANUP.get()) {
            return false;
        }
        return !hasFreeSlot(maid) || usagePercent(maid) >= SurvivalConfig.CLEANUP_THRESHOLD.get();
    }

    /**
     * Frees junk stacks until {@link #MIN_FREE_SLOTS} slots are available again. Junk is
     * handed to the owner when possible and dropped on the ground only when nobody can
     * take it. Seeds, ores, food and tools are never discarded.
     */
    public static int tryFree(EntityMaid maid, ServerLevel level) {
        if (!SurvivalConfig.INVENTORY_CLEANUP.get()) {
            return 0;
        }
        IItemHandlerModifiable inventory = (IItemHandlerModifiable) maid.getAvailableInv(true);
        int handed = 0;
        int dropped = 0;

        for (int slot = 0; slot < inventory.getSlots() && freeSlots(maid) < MIN_FREE_SLOTS; slot++) {
            ItemStack stack = inventory.getStackInSlot(slot);
            if (stack.isEmpty() || !JUNK.test(stack)) {
                continue;
            }
            int count = stack.getCount();
            if (handToOwner(maid, inventory, slot, count)) {
                handed++;
            } else if (drop(inventory, slot, level, maid)) {
                dropped++;
            }
        }

        if (handed + dropped > 0) {
            SurvivalLogic.log(maid, "inventory cleanup freed " + (handed + dropped) + " stack(s) ("
                    + handed + " handed to the owner, " + dropped + " dropped), "
                    + freeSlots(maid) + " free slot(s) left");
        }
        return handed + dropped;
    }

    /**
     * Moves a junk stack into the owner's inventory. Returns false when the owner is not
     * around, his inventory is full or the configuration disables it - then the caller
     * falls back to dropping the stack.
     */
    private static boolean handToOwner(EntityMaid maid, IItemHandlerModifiable inventory, int slot, int count) {
        if (!SurvivalConfig.GIVE_JUNK_TO_OWNER.get()) {
            return false;
        }
        if (!(maid.getOwner() instanceof Player player) || player.level() != maid.level()) {
            return false;
        }
        if (player.distanceToSqr(maid) > OWNER_REACH * OWNER_REACH) {
            return false;
        }
        ItemStack stack = inventory.getStackInSlot(slot).copy();
        PlayerMainInvWrapper ownerInv = new PlayerMainInvWrapper(player.getInventory());
        // Simulate first: insertItemStacked would already fill his inventory even when the
        // remainder says "not everything fits", which would duplicate the stack.
        if (!ItemHandlerHelper.insertItemStacked(ownerInv, stack, true).isEmpty()) {
            // His inventory is full: keep the junk in the backpack and drop it later.
            return false;
        }
        ItemHandlerHelper.insertItemStacked(ownerInv, stack.copy(), false);
        inventory.extractItem(slot, count, false);
        return true;
    }

    private static boolean drop(IItemHandlerModifiable inventory, int slot, ServerLevel level, EntityMaid maid) {
        int count = inventory.getStackInSlot(slot).getCount();
        ItemStack removed = inventory.extractItem(slot, count, false);
        if (removed.isEmpty()) {
            return false;
        }
        // Spawn the item ourselves so its UUID can be registered in {@link #GUARDED}:
        // Block#popResource would let her walk straight back and pick the junk up again.
        ItemEntity itemEntity = new ItemEntity(level, maid.getX(), maid.getY() + 0.4D, maid.getZ(), removed);
        itemEntity.setPickUpDelay(10);
        if (level.addFreshEntity(itemEntity)) {
            GUARDED.put(itemEntity.getUUID(), level.getGameTime() + GUARD_TICKS);
        }
        return true;
    }

    /**
     * True while the given item entity is a stack dropped by the cleanup and therefore
     * must not be picked up by a maid again.
     */
    public static boolean isGuarded(UUID uuid, long gameTime) {
        Long expiry = GUARDED.get(uuid);
        if (expiry == null) {
            return false;
        }
        if (gameTime > expiry) {
            GUARDED.remove(uuid);
            return false;
        }
        if (GUARDED.size() > 256) {
            GUARDED.entrySet().removeIf(entry -> gameTime > entry.getValue());
        }
        return true;
    }
}