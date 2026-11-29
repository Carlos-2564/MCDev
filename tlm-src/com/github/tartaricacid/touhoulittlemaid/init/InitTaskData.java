/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.init;

import com.github.tartaricacid.touhoulittlemaid.api.entity.data.TaskDataKey;
import com.github.tartaricacid.touhoulittlemaid.entity.data.TaskDataRegister;
import com.github.tartaricacid.touhoulittlemaid.entity.data.inner.AttackListData;
import net.minecraft.resources.ResourceLocation;

public final class InitTaskData {
    public static TaskDataKey<AttackListData> ATTACK_LIST;

    public static void registerAll(TaskDataRegister register) {
        ATTACK_LIST = register.register(new ResourceLocation("touhou_little_maid", "maid_attack_list"), AttackListData.CODEC);
    }
}

