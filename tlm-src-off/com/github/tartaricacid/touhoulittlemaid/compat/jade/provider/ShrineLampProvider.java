/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  snownee.jade.api.BlockAccessor
 *  snownee.jade.api.IBlockComponentProvider
 *  snownee.jade.api.ITooltip
 *  snownee.jade.api.config.IPluginConfig
 */
package com.github.tartaricacid.touhoulittlemaid.compat.jade.provider;

import com.github.tartaricacid.touhoulittlemaid.item.ItemMaidBeacon;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityMaidBeacon;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum ShrineLampProvider implements IBlockComponentProvider
{
    INSTANCE;

    private static final ResourceLocation UID;

    public void appendTooltip(ITooltip iTooltip, BlockAccessor blockAccessor, IPluginConfig iPluginConfig) {
        BlockEntity blockEntity = blockAccessor.getBlockEntity();
        if (blockEntity instanceof TileEntityMaidBeacon) {
            TileEntityMaidBeacon lamp = (TileEntityMaidBeacon)blockEntity;
            float storagePower = lamp.getStoragePower();
            float costPower = lamp.getEffectCost() * 900.0f;
            iTooltip.add((Component)Component.translatable((String)"tooltips.touhou_little_maid.maid_beacon.desc", (Object[])new Object[]{ItemMaidBeacon.DECIMAL_FORMAT.format(storagePower)}));
            if (lamp.getPotionIndex() == -1) {
                iTooltip.add((Component)Component.translatable((String)"gui.touhou_little_maid.maid_beacon.cost_power", (Object[])new Object[]{ItemMaidBeacon.DECIMAL_FORMAT.format(0L)}));
            } else {
                iTooltip.add((Component)Component.translatable((String)"gui.touhou_little_maid.maid_beacon.cost_power", (Object[])new Object[]{ItemMaidBeacon.DECIMAL_FORMAT.format(costPower)}));
            }
        }
    }

    public ResourceLocation getUid() {
        return UID;
    }

    static {
        UID = new ResourceLocation("touhou_little_maid", "shrine_lamp");
    }
}

