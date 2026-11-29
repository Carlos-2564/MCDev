package com.maidsurvivalai.survival;

import com.github.tartaricacid.touhoulittlemaid.api.entity.data.TaskDataKey;
import com.github.tartaricacid.touhoulittlemaid.entity.data.TaskDataRegister;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.maidsurvivalai.MaidSurvivalAI;
import net.minecraft.resources.ResourceLocation;

/**
 * Registration and accessors for the survival TaskData of a maid.
 */
public final class SurvivalData {

    private static TaskDataKey<SurvivalState> key;

    public static void register(TaskDataRegister register) {
        key = register.register(
                new ResourceLocation(MaidSurvivalAI.MODID, "survival_state"),
                SurvivalState.CODEC
        );
    }

    public static TaskDataKey<SurvivalState> getKey() {
        return key;
    }

    /**
     * Returns the live state of the maid, creating and attaching one if needed.
     */
    public static SurvivalState get(EntityMaid maid) {
        if (key == null) {
            return new SurvivalState();
        }
        SurvivalState state = maid.getOrCreateData(key, new SurvivalState());
        return state == null ? new SurvivalState() : state;
    }

    /**
     * Returns the stored state or {@code null} when the maid never used survival mode.
     * Unlike {@link #get(EntityMaid)} this never creates data.
     */
    public static SurvivalState peek(EntityMaid maid) {
        return key == null ? null : maid.getData(key);
    }
    /**
     * Stores the state server side without a client sync.
     */
    public static void set(EntityMaid maid, SurvivalState state) {
        if (key != null && state != null) {
            maid.setData(key, state);
        }
    }

    /**
     * Stores the state and syncs it to the clients.
     */
    public static void sync(EntityMaid maid, SurvivalState state) {
        if (key != null && state != null) {
            maid.setAndSyncData(key, state);
        }
    }

    private SurvivalData() {
    }
}