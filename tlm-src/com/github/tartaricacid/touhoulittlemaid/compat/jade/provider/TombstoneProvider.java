/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.item.ItemStack
 *  net.minecraftforge.items.ItemStackHandler
 *  org.jetbrains.annotations.Nullable
 *  snownee.jade.api.Accessor
 *  snownee.jade.api.view.ClientViewGroup
 *  snownee.jade.api.view.IClientExtensionProvider
 *  snownee.jade.api.view.IServerExtensionProvider
 *  snownee.jade.api.view.ItemView
 *  snownee.jade.api.view.ViewGroup
 */
package com.github.tartaricacid.touhoulittlemaid.compat.jade.provider;

import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityTombstone;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import org.jetbrains.annotations.Nullable;
import snownee.jade.api.Accessor;
import snownee.jade.api.view.ClientViewGroup;
import snownee.jade.api.view.IClientExtensionProvider;
import snownee.jade.api.view.IServerExtensionProvider;
import snownee.jade.api.view.ItemView;
import snownee.jade.api.view.ViewGroup;

public enum TombstoneProvider implements IServerExtensionProvider<Object, ItemStack>,
IClientExtensionProvider<ItemStack, ItemView>
{
    INSTANCE;

    private static final ResourceLocation UID;

    public List<ClientViewGroup<ItemView>> getClientGroups(Accessor<?> accessor, List<ViewGroup<ItemStack>> list) {
        return ClientViewGroup.map(list, ItemView::new, null);
    }

    @Nullable
    public List<ViewGroup<ItemStack>> getGroups(ServerPlayer player, ServerLevel world, Object target, boolean showDetails) {
        if (target instanceof EntityTombstone) {
            EntityTombstone tombstone = (EntityTombstone)((Object)target);
            ArrayList list = Lists.newArrayList();
            ItemStackHandler items = tombstone.getItems();
            for (int i = 0; i < items.getSlots(); ++i) {
                ItemStack stack = items.getStackInSlot(i);
                list.add(stack.m_41777_());
            }
            return List.of(new ViewGroup((List)list));
        }
        return null;
    }

    public ResourceLocation getUid() {
        return UID;
    }

    static {
        UID = new ResourceLocation("touhou_little_maid", "tombstone");
    }
}

