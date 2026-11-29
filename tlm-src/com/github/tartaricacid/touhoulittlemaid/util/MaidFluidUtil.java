/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.fluids.FluidActionResult
 *  net.minecraftforge.fluids.FluidUtil
 *  net.minecraftforge.fluids.capability.IFluidHandler
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.ItemHandlerHelper
 */
package com.github.tartaricacid.touhoulittlemaid.util;

import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fluids.FluidActionResult;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;

public class MaidFluidUtil {
    public static FluidActionResult tankToBucket(ItemStack bucket, IFluidHandler tank, IItemHandler maidBackpack) {
        ItemStack remainder;
        if (bucket.m_41619_()) {
            return FluidActionResult.FAILURE;
        }
        FluidActionResult filledSimulated = FluidUtil.tryFillContainer((ItemStack)bucket, (IFluidHandler)tank, (int)Integer.MAX_VALUE, null, (boolean)false);
        if (filledSimulated.isSuccess() && (remainder = ItemHandlerHelper.insertItemStacked((IItemHandler)maidBackpack, (ItemStack)filledSimulated.getResult(), (boolean)true)).m_41619_()) {
            FluidActionResult filledReal = FluidUtil.tryFillContainer((ItemStack)bucket, (IFluidHandler)tank, (int)Integer.MAX_VALUE, null, (boolean)true);
            ItemHandlerHelper.insertItemStacked((IItemHandler)maidBackpack, (ItemStack)filledReal.getResult(), (boolean)false);
            bucket.m_41774_(1);
            return new FluidActionResult(bucket);
        }
        return FluidActionResult.FAILURE;
    }

    public static FluidActionResult bucketToTank(ItemStack bucket, IFluidHandler tank, IItemHandler maidBackpack) {
        ItemStack remainder;
        if (bucket.m_41619_()) {
            return FluidActionResult.FAILURE;
        }
        FluidActionResult emptiedSimulated = FluidUtil.tryEmptyContainer((ItemStack)bucket, (IFluidHandler)tank, (int)Integer.MAX_VALUE, null, (boolean)false);
        if (emptiedSimulated.isSuccess() && (remainder = ItemHandlerHelper.insertItemStacked((IItemHandler)maidBackpack, (ItemStack)emptiedSimulated.getResult(), (boolean)true)).m_41619_()) {
            FluidActionResult emptiedReal = FluidUtil.tryEmptyContainer((ItemStack)bucket, (IFluidHandler)tank, (int)Integer.MAX_VALUE, null, (boolean)true);
            ItemHandlerHelper.insertItemStacked((IItemHandler)maidBackpack, (ItemStack)emptiedReal.getResult(), (boolean)false);
            bucket.m_41774_(1);
            return new FluidActionResult(bucket);
        }
        return FluidActionResult.FAILURE;
    }
}

