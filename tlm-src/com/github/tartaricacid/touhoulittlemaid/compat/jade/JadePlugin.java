/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  snownee.jade.api.IBlockComponentProvider
 *  snownee.jade.api.IEntityComponentProvider
 *  snownee.jade.api.IWailaClientRegistration
 *  snownee.jade.api.IWailaCommonRegistration
 *  snownee.jade.api.IWailaPlugin
 *  snownee.jade.api.WailaPlugin
 *  snownee.jade.api.view.IClientExtensionProvider
 *  snownee.jade.api.view.IServerExtensionProvider
 */
package com.github.tartaricacid.touhoulittlemaid.compat.jade;

import com.github.tartaricacid.touhoulittlemaid.block.BlockMaidBeacon;
import com.github.tartaricacid.touhoulittlemaid.compat.jade.provider.AltarProvider;
import com.github.tartaricacid.touhoulittlemaid.compat.jade.provider.MaidProvider;
import com.github.tartaricacid.touhoulittlemaid.compat.jade.provider.PicnicMatProvider;
import com.github.tartaricacid.touhoulittlemaid.compat.jade.provider.ShrineLampProvider;
import com.github.tartaricacid.touhoulittlemaid.compat.jade.provider.TombstoneProvider;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityTombstone;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityAltar;
import com.github.tartaricacid.touhoulittlemaid.tileentity.TileEntityPicnicMat;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IEntityComponentProvider;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;
import snownee.jade.api.view.IClientExtensionProvider;
import snownee.jade.api.view.IServerExtensionProvider;

@WailaPlugin
public class JadePlugin
implements IWailaPlugin {
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent((IBlockComponentProvider)ShrineLampProvider.INSTANCE, BlockMaidBeacon.class);
        registration.registerEntityComponent((IEntityComponentProvider)MaidProvider.INSTANCE, EntityMaid.class);
        registration.registerItemStorageClient((IClientExtensionProvider)TombstoneProvider.INSTANCE);
        registration.registerItemStorageClient((IClientExtensionProvider)AltarProvider.INSTANCE);
        registration.registerItemStorageClient((IClientExtensionProvider)PicnicMatProvider.INSTANCE);
    }

    public void register(IWailaCommonRegistration registration) {
        registration.registerItemStorage((IServerExtensionProvider)TombstoneProvider.INSTANCE, EntityTombstone.class);
        registration.registerItemStorage((IServerExtensionProvider)AltarProvider.INSTANCE, TileEntityAltar.class);
        registration.registerItemStorage((IServerExtensionProvider)PicnicMatProvider.INSTANCE, TileEntityPicnicMat.class);
    }
}

