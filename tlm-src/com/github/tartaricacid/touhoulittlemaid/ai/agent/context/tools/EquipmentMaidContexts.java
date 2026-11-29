/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.ai.agent.context.tools;

import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.AbstractMaidContext;
import com.github.tartaricacid.touhoulittlemaid.ai.agent.context.GameContextRegister;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;
import org.apache.commons.lang3.StringUtils;

public final class EquipmentMaidContexts {
    public static final String CATEGORY = "equipment";
    private static final String SUMMARY = "Held items, backpack inventory, and equipped armor.";

    private EquipmentMaidContexts() {
    }

    public static void registerAll(GameContextRegister register) {
        register.registerCategory(CATEGORY, SUMMARY, false);
        register.registerContext(CATEGORY, new MainHandItemContext());
        register.registerContext(CATEGORY, new OffHandItemContext());
        register.registerContext(CATEGORY, new InventoryItemsContext());
        register.registerContext(CATEGORY, new ArmorItemsContext());
    }

    private static String getSlotItemName(EquipmentSlot slot, EntityMaid maid) {
        ItemStack stack = maid.m_6844_(slot);
        if (stack.m_41619_()) {
            return "Empty";
        }
        String itemName = stack.m_41611_().getString();
        int count = stack.m_41613_();
        return "%sx%s".formatted(itemName, count);
    }

    private static final class MainHandItemContext
    extends AbstractMaidContext {
        private MainHandItemContext() {
            super("mainhand_item", "Main-hand item");
        }

        @Override
        public String getValue(EntityMaid maid) {
            return EquipmentMaidContexts.getSlotItemName(EquipmentSlot.MAINHAND, maid);
        }
    }

    private static final class OffHandItemContext
    extends AbstractMaidContext {
        private OffHandItemContext() {
            super("offhand_item", "Off-hand item");
        }

        @Override
        public String getValue(EntityMaid maid) {
            return EquipmentMaidContexts.getSlotItemName(EquipmentSlot.OFFHAND, maid);
        }
    }

    private static final class InventoryItemsContext
    extends AbstractMaidContext {
        private InventoryItemsContext() {
            super("inventory_items", "Backpack items");
        }

        @Override
        public String getValue(EntityMaid maid) {
            ArrayList names = Lists.newArrayList();
            CombinedInvWrapper backpack = maid.getAvailableBackpackInv();
            for (int i = 0; i < backpack.getSlots(); ++i) {
                ItemStack stack = backpack.getStackInSlot(i);
                if (stack.m_41619_()) continue;
                String itemName = stack.m_41611_().getString();
                int count = stack.m_41613_();
                names.add("%sx%s".formatted(itemName, count));
            }
            if (names.isEmpty()) {
                return "Empty";
            }
            return StringUtils.join((Iterable)names, (String)", ");
        }
    }

    private static final class ArmorItemsContext
    extends AbstractMaidContext {
        private ArmorItemsContext() {
            super("armor_items", "Equipped armor");
        }

        @Override
        public String getValue(EntityMaid maid) {
            ArrayList names = Lists.newArrayList();
            maid.m_6168_().forEach(stack -> {
                if (!stack.m_41619_()) {
                    String itemName = stack.m_41611_().getString();
                    int count = stack.m_41613_();
                    names.add("%sx%s".formatted(itemName, count));
                }
            });
            if (names.isEmpty()) {
                return "Empty";
            }
            return StringUtils.join((Iterable)names, (String)", ");
        }
    }
}

