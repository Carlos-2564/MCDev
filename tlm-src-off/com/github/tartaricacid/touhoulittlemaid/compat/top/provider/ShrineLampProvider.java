/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  mcjty.theoneprobe.api.ElementAlignment
 *  mcjty.theoneprobe.api.IBlockDisplayOverride
 *  mcjty.theoneprobe.api.IProbeConfig
 *  mcjty.theoneprobe.api.IProbeHitData
 *  mcjty.theoneprobe.api.IProbeInfo
 *  mcjty.theoneprobe.api.ProbeMode
 *  mcjty.theoneprobe.apiimpl.providers.DefaultProbeInfoProvider
 *  mcjty.theoneprobe.config.Config
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 */
package com.github.tartaricacid.touhoulittlemaid.compat.top.provider;

import com.github.tartaricacid.touhoulittlemaid.item.ItemMaidBeacon;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityMaidBeacon;
import mcjty.theoneprobe.api.ElementAlignment;
import mcjty.theoneprobe.api.IBlockDisplayOverride;
import mcjty.theoneprobe.api.IProbeConfig;
import mcjty.theoneprobe.api.IProbeHitData;
import mcjty.theoneprobe.api.IProbeInfo;
import mcjty.theoneprobe.api.ProbeMode;
import mcjty.theoneprobe.apiimpl.providers.DefaultProbeInfoProvider;
import mcjty.theoneprobe.config.Config;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class ShrineLampProvider
implements IBlockDisplayOverride {
    public boolean overrideStandardInfo(ProbeMode mode, IProbeInfo probeInfo, Player player, Level world, BlockState blockState, IProbeHitData data) {
        BlockEntity te = world.getBlockEntity(data.getPos());
        if (te instanceof TileEntityMaidBeacon) {
            TileEntityMaidBeacon lamp = (TileEntityMaidBeacon)te;
            DefaultProbeInfoProvider.showStandardBlockInfo((IProbeConfig)Config.getRealConfig(), (ProbeMode)mode, (IProbeInfo)probeInfo, (BlockState)blockState, (Block)blockState.getBlock(), (Level)world, (BlockPos)data.getPos(), (Player)player, (IProbeHitData)data);
            float storagePower = lamp.getStoragePower();
            float costPower = lamp.getEffectCost() * 900.0f;
            probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER)).text((Component)Component.translatable((String)"tooltips.touhou_little_maid.maid_beacon.desc", (Object[])new Object[]{ItemMaidBeacon.DECIMAL_FORMAT.format(storagePower)}));
            if (lamp.getPotionIndex() == -1) {
                probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER)).text((Component)Component.translatable((String)"gui.touhou_little_maid.maid_beacon.cost_power", (Object[])new Object[]{ItemMaidBeacon.DECIMAL_FORMAT.format(0L)}));
            } else {
                probeInfo.horizontal(probeInfo.defaultLayoutStyle().alignment(ElementAlignment.ALIGN_CENTER)).text((Component)Component.translatable((String)"gui.touhou_little_maid.maid_beacon.cost_power", (Object[])new Object[]{ItemMaidBeacon.DECIMAL_FORMAT.format(costPower)}));
            }
            return true;
        }
        return false;
    }
}

