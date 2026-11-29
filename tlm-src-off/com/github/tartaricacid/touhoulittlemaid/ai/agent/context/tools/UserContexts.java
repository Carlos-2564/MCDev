/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.item.ItemStack
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.context.tools;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.AbstractMaidContext;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.GameContextRegister;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.apache.commons.lang3.StringUtils;

public final class UserContexts {
    public static final String CATEGORY = "user";
    private static final String SUMMARY = "User identity, health, and equipment information.";

    private UserContexts() {
    }

    public static void registerAll(GameContextRegister register) {
        register.registerCategory(CATEGORY, SUMMARY, false);
        register.registerContext(CATEGORY, new UserNameContext());
        register.registerContext(CATEGORY, new UserHealthContext());
        register.registerContext(CATEGORY, new UserMainHandContext());
        register.registerContext(CATEGORY, new UserArmorContext());
    }

    private static final class UserNameContext
    extends AbstractMaidContext {
        private UserNameContext() {
            super("user_name", "User name");
        }

        @Override
        public String getValue(EntityMaid maid) {
            String ownerName = maid.getAiChatManager().ownerName;
            if (StringUtils.isBlank((CharSequence)ownerName)) {
                return "Master (Chinese is '\u4e3b\u4eba')";
            }
            return ownerName;
        }
    }

    private static final class UserHealthContext
    extends AbstractMaidContext {
        private UserHealthContext() {
            super("user_healthy", "User health");
        }

        @Override
        public String getValue(EntityMaid maid) {
            LivingEntity owner = maid.getOwner();
            if (owner != null) {
                float maxHealth = owner.getMaxHealth();
                float health = owner.getHealth();
                return "%s (max %s)".formatted(Float.valueOf(health), Float.valueOf(maxHealth));
            }
            return "";
        }
    }

    private static final class UserMainHandContext
    extends AbstractMaidContext {
        private UserMainHandContext() {
            super("user_mainhand", "User main-hand item");
        }

        @Override
        public String getValue(EntityMaid maid) {
            LivingEntity owner = maid.getOwner();
            if (owner == null) {
                return "Empty";
            }
            ItemStack stack = owner.getItemBySlot(EquipmentSlot.MAINHAND);
            if (stack.isEmpty()) {
                return "Empty";
            }
            return "%sx%s".formatted(stack.getDisplayName().getString(), stack.getCount());
        }
    }

    private static final class UserArmorContext
    extends AbstractMaidContext {
        private UserArmorContext() {
            super("user_armor", "User equipped armor");
        }

        @Override
        public String getValue(EntityMaid maid) {
            LivingEntity owner = maid.getOwner();
            if (owner == null) {
                return "Empty";
            }
            ArrayList names = Lists.newArrayList();
            owner.getArmorSlots().forEach(stack -> {
                if (!stack.isEmpty()) {
                    names.add("%sx%s".formatted(stack.getDisplayName().getString(), stack.getCount()));
                }
            });
            if (names.isEmpty()) {
                return "Empty";
            }
            return StringUtils.join((Iterable)names, (String)", ");
        }
    }
}

