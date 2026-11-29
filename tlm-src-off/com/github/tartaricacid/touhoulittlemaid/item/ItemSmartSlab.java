/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.ChatFormatting
 *  net.minecraft.Util
 *  net.minecraft.client.resources.language.I18n
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.inventory.tooltip.TooltipComponent
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Rarity
 *  net.minecraft.world.item.TooltipFlag
 *  net.minecraft.world.item.context.UseOnContext
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.ServerLevelAccessor
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.eventbus.api.Event
 */
package com.github.tartaricacid.touhoulittlemaid.item;

import com.github.tartaricacid.touhoulittlemaid.api.event.MaidAndItemTransformEvent;
import com.github.tartaricacid.touhoulittlemaid.capability.MaidNumCapabilityProvider;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.item.AbstractStoreMaidItem;
import com.github.tartaricacid.touhoulittlemaid.util.PlaceHelper;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.Event;

public class ItemSmartSlab
extends AbstractStoreMaidItem {
    private static final String MAID_OWNER = "Owner";
    private static final String INIT_MAID_OWNER = "InitMaidOwner";
    private final Type type;

    public ItemSmartSlab(Type type) {
        super(new Item.Properties().stacksTo(1).rarity(Rarity.RARE));
        this.type = type;
    }

    public static void storeMaidData(ItemStack stack, EntityMaid maid) {
        CompoundTag data = stack.getOrCreateTagElement("MaidInfo");
        maid.saveWithoutId(data);
        MaidAndItemTransformEvent.ToItem event = new MaidAndItemTransformEvent.ToItem(maid, stack, data);
        MinecraftForge.EVENT_BUS.post((Event)event);
    }

    public static UUID getInitMaidOwner(ItemStack stack) {
        CompoundTag data = stack.getOrCreateTag();
        if (data.contains(INIT_MAID_OWNER, 11)) {
            return data.getUUID(INIT_MAID_OWNER);
        }
        return Util.NIL_UUID;
    }

    public static boolean setInitMaidOwner(ItemStack stack, UUID ownerUid) {
        Item item = stack.getItem();
        if (item instanceof ItemSmartSlab) {
            ItemSmartSlab smartSlab = (ItemSmartSlab)item;
            if (smartSlab.type == Type.INIT) {
                CompoundTag data = stack.getOrCreateTag();
                data.putUUID(INIT_MAID_OWNER, ownerUid);
                return true;
            }
        }
        return false;
    }

    public String getDescriptionId() {
        return "item.touhou_little_maid.smart_slab";
    }

    public InteractionResult useOn(UseOnContext context) {
        Direction clickedFace = context.getClickedFace();
        Player player = context.getPlayer();
        Level worldIn = context.getLevel();
        BlockPos clickedPos = context.getClickedPos();
        if (player == null) {
            return super.useOn(context);
        }
        if (clickedFace == Direction.UP && !PlaceHelper.notSuitableForPlaceMaid(worldIn, clickedPos)) {
            EntityMaid maid = (EntityMaid)((EntityType)InitEntities.MAID.get()).create(worldIn);
            if (maid == null) {
                return super.useOn(context);
            }
            if (this.type == Type.INIT) {
                UUID initOwnerUid = ItemSmartSlab.getInitMaidOwner(context.getItemInHand());
                if (!initOwnerUid.equals(Util.NIL_UUID) && !player.getUUID().equals(initOwnerUid)) {
                    MutableComponent tip = Component.translatable((String)"tooltips.touhou_little_maid.smart_slab.not_your_maid").withStyle(ChatFormatting.DARK_RED);
                    if (!worldIn.isClientSide) {
                        player.sendSystemMessage((Component)tip);
                    }
                    return InteractionResult.FAIL;
                }
                return this.spawnNewMaid(context, player, worldIn, maid);
            }
            if (this.type == Type.HAS_MAID) {
                return this.spawnFromStore(context, player, worldIn, maid);
            }
        } else if (worldIn.isClientSide) {
            player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.photo.not_suitable_for_place_maid"));
        }
        return super.useOn(context);
    }

    private InteractionResult spawnFromStore(UseOnContext context, Player player, Level worldIn, EntityMaid maid) {
        ItemStack stack = context.getItemInHand();
        if (ItemSmartSlab.hasMaidData(stack)) {
            CompoundTag maidData = ItemSmartSlab.getMaidData(stack);
            UUID ownerUid = maidData.getUUID(MAID_OWNER);
            if (!player.getUUID().equals(ownerUid)) {
                MutableComponent tip = Component.translatable((String)"tooltips.touhou_little_maid.smart_slab.not_your_maid").withStyle(ChatFormatting.DARK_RED);
                if (!worldIn.isClientSide) {
                    player.sendSystemMessage((Component)tip);
                }
                return InteractionResult.FAIL;
            }
            MaidAndItemTransformEvent.ToMaid event = new MaidAndItemTransformEvent.ToMaid(maid, stack, maidData);
            MinecraftForge.EVENT_BUS.post((Event)event);
            maid.load(maidData);
            maid.moveTo(context.getClickedPos().above(), 0.0f, 0.0f);
            if (worldIn instanceof ServerLevel) {
                worldIn.addFreshEntity((Entity)maid);
            }
            maid.spawnExplosionParticle();
            maid.playSound(SoundEvents.PLAYER_SPLASH, 1.0f, worldIn.random.nextFloat() * 0.1f + 0.9f);
            player.setItemInHand(context.getHand(), ((Item)InitItems.SMART_SLAB_EMPTY.get()).getDefaultInstance());
            player.getCooldowns().addCooldown((Item)InitItems.SMART_SLAB_EMPTY.get(), 20);
            return InteractionResult.sidedSuccess((boolean)worldIn.isClientSide);
        }
        return super.useOn(context);
    }

    private InteractionResult spawnNewMaid(UseOnContext context, Player player, Level worldIn, EntityMaid maid) {
        return player.getCapability(MaidNumCapabilityProvider.MAID_NUM_CAP).map(cap -> {
            if (cap.canAdd() || player.isCreative()) {
                if (!player.isCreative()) {
                    cap.add();
                }
                maid.tame(player);
                if (worldIn instanceof ServerLevel) {
                    maid.finalizeSpawn((ServerLevelAccessor)((ServerLevel)worldIn), worldIn.getCurrentDifficultyAt(context.getClickedPos()), MobSpawnType.SPAWN_EGG, null, null);
                    maid.moveTo(context.getClickedPos().above(), 0.0f, 0.0f);
                    worldIn.addFreshEntity((Entity)maid);
                }
                maid.spawnExplosionParticle();
                maid.playSound(SoundEvents.PLAYER_SPLASH, 1.0f, worldIn.random.nextFloat() * 0.1f + 0.9f);
                player.setItemInHand(context.getHand(), ((Item)InitItems.SMART_SLAB_EMPTY.get()).getDefaultInstance());
                player.getCooldowns().addCooldown((Item)InitItems.SMART_SLAB_EMPTY.get(), 20);
                return InteractionResult.sidedSuccess((boolean)worldIn.isClientSide);
            }
            if (worldIn.isClientSide) {
                player.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.owner_maid_num.can_not_add", (Object[])new Object[]{cap.get(), cap.getMaxNum()}));
            }
            return super.useOn(context);
        }).orElse(super.useOn(context));
    }

    public boolean isFoil(ItemStack stack) {
        return this.type != Type.EMPTY;
    }

    public boolean canFitInsideContainerItems() {
        return this.type != Type.HAS_MAID;
    }

    @OnlyIn(value=Dist.CLIENT)
    public void appendHoverText(ItemStack stack, @Nullable Level worldIn, List<Component> tooltip, TooltipFlag flagIn) {
        if (this.type == Type.INIT) {
            MutableComponent text = Component.translatable((String)"tooltips.touhou_little_maid.smart_slab.maid_name", (Object[])new Object[]{I18n.get((String)"tooltips.touhou_little_maid.smart_slab.maid_name.unknown", (Object[])new Object[0])});
            tooltip.add((Component)text.withStyle(ChatFormatting.GRAY));
        }
        tooltip.add((Component)Component.translatable((String)"tooltips.touhou_little_maid.smart_slab.desc").withStyle(ChatFormatting.GRAY));
    }

    @Override
    public Optional<TooltipComponent> getTooltipImage(ItemStack stack) {
        if (this.type == Type.HAS_MAID) {
            return super.getTooltipImage(stack);
        }
        return Optional.empty();
    }

    public static enum Type {
        INIT,
        EMPTY,
        HAS_MAID;

    }
}

