/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.registries.ForgeRegistries
 */
package com.github.tartaricacid.touhoulittlemaid.api.task.meal;

import com.github.tartaricacid.touhoulittlemaid.datagen.tag.TagItem;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;

public interface IMaidMeal {
    public static boolean isBlockList(ItemStack food, List<String> blockList) {
        if (food.m_204117_(TagItem.MAID_EAT_BLOCKLIST_ITEM)) {
            return true;
        }
        ResourceLocation key = ForgeRegistries.ITEMS.getKey((Object)food.m_41720_());
        return key == null || blockList.contains(key.toString());
    }

    public boolean canMaidEat(EntityMaid var1, ItemStack var2, InteractionHand var3);

    public void onMaidEat(EntityMaid var1, ItemStack var2, InteractionHand var3);
}

