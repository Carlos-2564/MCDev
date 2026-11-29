/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.ChatFormatting
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.ByteArrayTag
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.InteractionResultHolder
 *  net.minecraft.world.MenuProvider
 *  net.minecraft.world.entity.player.Inventory
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.AbstractContainerMenu
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraftforge.items.ItemStackHandler
 *  net.minecraftforge.network.NetworkHooks
 */
package com.github.tartaricacid.touhoulittlemaid.item;

import com.github.tartaricacid.touhoulittlemaid.api.bauble.IChestType;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.inventory.chest.ChestManager;
import com.github.tartaricacid.touhoulittlemaid.inventory.container.other.WirelessIOContainer;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.ByteArrayTag;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.network.NetworkHooks;

public class ItemWirelessIO
extends Item
implements MenuProvider {
    private static final int FILTER_LIST_SIZE = 9;
    private static final String FILTER_LIST_TAG = "ItemFilterList";
    private static final String FILTER_MODE_TAG = "ItemFilterMode";
    private static final String IO_MODE_TAG = "ItemIOMode";
    private static final String BINDING_POS = "BindingPos";
    private static final String SLOT_CONFIG_TAG = "SlotConfigData";
    private static final String TOOLTIPS_PREFIX = "\u00a7a\u258d \u00a77";

    public ItemWirelessIO() {
        super(new Item.Properties().stacksTo(1));
    }

    public static void setMode(ItemStack stack, boolean maidToChest) {
        if (stack.getItem() == InitItems.WIRELESS_IO.get()) {
            stack.getOrCreateTag().putBoolean(IO_MODE_TAG, maidToChest);
        }
    }

    public static boolean isMaidToChest(ItemStack stack) {
        if (stack.getItem() == InitItems.WIRELESS_IO.get() && stack.hasTag()) {
            CompoundTag nbt = stack.getTag();
            return Objects.requireNonNull(nbt).getBoolean(IO_MODE_TAG);
        }
        return false;
    }

    public static void setFilterMode(ItemStack stack, boolean isBlacklist) {
        if (stack.getItem() == InitItems.WIRELESS_IO.get()) {
            stack.getOrCreateTag().putBoolean(FILTER_MODE_TAG, isBlacklist);
        }
    }

    public static boolean isBlacklist(ItemStack stack) {
        if (stack.getItem() == InitItems.WIRELESS_IO.get() && stack.hasTag()) {
            CompoundTag nbt = stack.getTag();
            return Objects.requireNonNull(nbt).getBoolean(FILTER_MODE_TAG);
        }
        return false;
    }

    public static ItemStackHandler getFilterList(ItemStack stack) {
        CompoundTag tag;
        WirelessIOHandler handler = new WirelessIOHandler(9);
        if (stack.getItem() == InitItems.WIRELESS_IO.get() && (tag = stack.getTag()) != null && tag.contains(FILTER_LIST_TAG, 10)) {
            handler.deserializeNBT(tag.getCompound(FILTER_LIST_TAG));
        }
        return handler;
    }

    public static void setFilterList(ItemStack stack, ItemStackHandler itemStackHandler) {
        if (stack.getItem() == InitItems.WIRELESS_IO.get()) {
            stack.getOrCreateTag().put(FILTER_LIST_TAG, (Tag)itemStackHandler.serializeNBT());
        }
    }

    @Nullable
    public static BlockPos getBindingPos(ItemStack stack) {
        CompoundTag tag;
        if (stack.getItem() == InitItems.WIRELESS_IO.get() && (tag = stack.getTag()) != null && tag.contains(BINDING_POS, 10)) {
            return NbtUtils.readBlockPos((CompoundTag)tag.getCompound(BINDING_POS));
        }
        return null;
    }

    public static void setBindingPos(ItemStack stack, BlockPos pos) {
        if (stack.getItem() == InitItems.WIRELESS_IO.get()) {
            stack.getOrCreateTag().put(BINDING_POS, (Tag)NbtUtils.writeBlockPos((BlockPos)pos));
        }
    }

    public static void setSlotConfig(ItemStack stack, byte[] config) {
        if (stack.getItem() == InitItems.WIRELESS_IO.get()) {
            stack.getOrCreateTag().put(SLOT_CONFIG_TAG, (Tag)new ByteArrayTag(config));
        }
    }

    @Nullable
    public static byte[] getSlotConfig(ItemStack stack) {
        CompoundTag tag;
        if (stack.getItem() == InitItems.WIRELESS_IO.get() && (tag = stack.getTag()) != null && tag.contains(SLOT_CONFIG_TAG, 7)) {
            return tag.getByteArray(SLOT_CONFIG_TAG);
        }
        return null;
    }

    public InteractionResult useOn(UseOnContext context) {
        Level worldIn = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        InteractionHand hand = context.getHand();
        BlockEntity te = worldIn.getBlockEntity(pos);
        if (hand != InteractionHand.MAIN_HAND) {
            return super.useOn(context);
        }
        if (player == null) {
            return super.useOn(context);
        }
        for (IChestType type : ChestManager.getAllChestTypes()) {
            if (!type.isChest(te) || !type.canOpenByPlayer(te, player)) continue;
            ItemStack stack = player.getMainHandItem();
            ItemWirelessIO.setBindingPos(stack, pos);
            return InteractionResult.sidedSuccess((boolean)worldIn.isClientSide);
        }
        return super.useOn(context);
    }

    public InteractionResultHolder<ItemStack> use(Level worldIn, Player playerIn, InteractionHand handIn) {
        if (handIn == InteractionHand.MAIN_HAND && playerIn instanceof ServerPlayer) {
            NetworkHooks.openScreen((ServerPlayer)((ServerPlayer)playerIn), (MenuProvider)this, buffer -> buffer.writeItem(playerIn.getMainHandItem()));
            return InteractionResultHolder.success((Object)playerIn.getMainHandItem());
        }
        return super.use(worldIn, playerIn, handIn);
    }

    public void appendHoverText(ItemStack stack, @Nullable Level worldIn, List<Component> tooltip, TooltipFlag flagIn) {
        boolean maidToChest = ItemWirelessIO.isMaidToChest(stack);
        boolean isBlacklist = ItemWirelessIO.isBlacklist(stack);
        BlockPos pos = ItemWirelessIO.getBindingPos(stack);
        String ioModeText = maidToChest ? I18n.get((String)"tooltips.touhou_little_maid.wireless_io.io_mode.input", (Object[])new Object[0]) : I18n.get((String)"tooltips.touhou_little_maid.wireless_io.io_mode.output", (Object[])new Object[0]);
        String filterModeText = isBlacklist ? I18n.get((String)"tooltips.touhou_little_maid.wireless_io.filter_mode.blacklist", (Object[])new Object[0]) : I18n.get((String)"tooltips.touhou_little_maid.wireless_io.filter_mode.whitelist", (Object[])new Object[0]);
        String hasPos = pos != null ? I18n.get((String)"tooltips.touhou_little_maid.wireless_io.binding_pos.has", (Object[])new Object[]{pos.getX(), pos.getY(), pos.getZ()}) : I18n.get((String)"tooltips.touhou_little_maid.wireless_io.binding_pos.none", (Object[])new Object[0]);
        tooltip.add((Component)Component.literal((String)(TOOLTIPS_PREFIX + ioModeText)));
        tooltip.add((Component)Component.literal((String)(TOOLTIPS_PREFIX + filterModeText)));
        tooltip.add((Component)Component.literal((String)(TOOLTIPS_PREFIX + hasPos)));
        tooltip.add((Component)Component.literal((String)" "));
        tooltip.add((Component)Component.translatable((String)"tooltips.touhou_little_maid.wireless_io.usage.1").withStyle(ChatFormatting.GRAY));
        tooltip.add((Component)Component.translatable((String)"tooltips.touhou_little_maid.wireless_io.usage.2").withStyle(ChatFormatting.GRAY));
    }

    public Component getDisplayName() {
        return Component.translatable((String)"item.touhou_little_maid.wireless_io");
    }

    @Nullable
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new WirelessIOContainer(id, inventory, player.getMainHandItem());
    }

    private static class WirelessIOHandler
    extends ItemStackHandler {
        private WirelessIOHandler(int size) {
            super(size);
        }

        public int getSlotLimit(int slot) {
            return 1;
        }
    }
}

