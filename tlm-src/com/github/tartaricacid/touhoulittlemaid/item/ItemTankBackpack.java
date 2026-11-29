/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.material.Fluids
 *  net.minecraftforge.fluids.FluidStack
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.item;

import com.github.tartaricacid.touhoulittlemaid.entity.backpack.data.TankBackpackData;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.item.ItemMaidBackpack;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;

public class ItemTankBackpack
extends ItemMaidBackpack {
    public static ItemStack getTankBackpack(TankBackpackData data) {
        ItemStack backpack = ((Item)InitItems.TANK_BACKPACK.get()).m_7968_();
        CompoundTag tags = backpack.m_41698_("Tanks");
        data.getTank().writeToNBT(tags);
        return backpack;
    }

    public static void setTankBackpack(EntityMaid maid, TankBackpackData data, ItemStack backpack) {
        CompoundTag tags = backpack.m_41737_("Tanks");
        if (tags != null) {
            data.loadTank(tags, maid);
        }
    }

    public void m_7373_(ItemStack stack, @Nullable Level pLevel, List<Component> components, TooltipFlag pIsAdvanced) {
        CompoundTag nbt = stack.m_41737_("Tanks");
        if (nbt != null) {
            FluidStack fluidStack = FluidStack.loadFluidStackFromNBT((CompoundTag)nbt);
            MutableComponent fluidInfo = fluidStack.getFluid() == Fluids.f_76191_ || fluidStack.getAmount() == 0 ? Component.m_237115_((String)"tooltips.touhou_little_maid.tank_backpack.empty_fluid").m_130940_(ChatFormatting.GRAY) : Component.m_237110_((String)"tooltips.touhou_little_maid.tank_backpack.fluid", (Object[])new Object[]{fluidStack.getFluid().getFluidType().getDescription(), fluidStack.getAmount()}).m_130940_(ChatFormatting.GRAY);
            components.add((Component)fluidInfo);
        }
    }
}

