/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.serialization.Dynamic
 *  it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap
 *  javax.annotation.Nullable
 *  net.minecraft.Util
 *  net.minecraft.client.Minecraft
 *  net.minecraft.core.BlockPos
 *  net.minecraft.core.BlockPos$MutableBlockPos
 *  net.minecraft.core.Direction
 *  net.minecraft.core.Vec3i
 *  net.minecraft.core.particles.ItemParticleOption
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.ParticleTypes
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.Component$Serializer
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.tags.DamageTypeTags
 *  net.minecraft.tags.TagKey
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.DifficultyInstance
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.MenuProvider
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.effect.MobEffectInstance
 *  net.minecraft.world.effect.MobEffects
 *  net.minecraft.world.entity.AgeableMob
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$RemovalReason
 *  net.minecraft.world.entity.EntityDimensions
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityType$Builder
 *  net.minecraft.world.entity.EquipmentSlot
 *  net.minecraft.world.entity.EquipmentSlot$Type
 *  net.minecraft.world.entity.ExperienceOrb
 *  net.minecraft.world.entity.HumanoidArm
 *  net.minecraft.world.entity.LightningBolt
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.Mob
 *  net.minecraft.world.entity.MobCategory
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.entity.Pose
 *  net.minecraft.world.entity.SpawnGroupData
 *  net.minecraft.world.entity.TamableAnimal
 *  net.minecraft.world.entity.ai.Brain
 *  net.minecraft.world.entity.ai.Brain$Provider
 *  net.minecraft.world.entity.ai.attributes.Attribute
 *  net.minecraft.world.entity.ai.attributes.AttributeInstance
 *  net.minecraft.world.entity.ai.attributes.AttributeSupplier$Builder
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.ai.behavior.BehaviorUtils
 *  net.minecraft.world.entity.ai.memory.MemoryModuleType
 *  net.minecraft.world.entity.ai.navigation.PathNavigation
 *  net.minecraft.world.entity.item.ItemEntity
 *  net.minecraft.world.entity.monster.CrossbowAttackMob
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.entity.projectile.AbstractArrow
 *  net.minecraft.world.entity.projectile.AbstractArrow$Pickup
 *  net.minecraft.world.entity.projectile.Projectile
 *  net.minecraft.world.entity.schedule.Activity
 *  net.minecraft.world.entity.schedule.Schedule
 *  net.minecraft.world.item.ArmorItem
 *  net.minecraft.world.item.ArmorMaterials
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.FireworkRocketItem
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemCooldowns
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.item.Items
 *  net.minecraft.world.item.ProjectileWeaponItem
 *  net.minecraft.world.item.context.BlockPlaceContext
 *  net.minecraft.world.item.crafting.Ingredient
 *  net.minecraft.world.item.enchantment.EnchantmentHelper
 *  net.minecraft.world.item.enchantment.Enchantments
 *  net.minecraft.world.level.BlockGetter
 *  net.minecraft.world.level.GameRules
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.ServerLevelAccessor
 *  net.minecraft.world.level.block.BaseFireBlock
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.HorizontalDirectionalBlock
 *  net.minecraft.world.level.block.entity.BlockEntity
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraft.world.level.gameevent.GameEvent
 *  net.minecraft.world.level.gameevent.GameEvent$Context
 *  net.minecraft.world.level.material.FluidState
 *  net.minecraft.world.level.pathfinder.BlockPathTypes
 *  net.minecraft.world.level.pathfinder.Path
 *  net.minecraft.world.level.pathfinder.WalkNodeEvaluator
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.BlockHitResult
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.common.ForgeHooks
 *  net.minecraftforge.common.ForgeMod
 *  net.minecraftforge.common.MinecraftForge
 *  net.minecraftforge.common.ToolActions
 *  net.minecraftforge.common.capabilities.Capability
 *  net.minecraftforge.common.capabilities.ForgeCapabilities
 *  net.minecraftforge.common.util.FakePlayer
 *  net.minecraftforge.common.util.ITeleporter
 *  net.minecraftforge.common.util.LazyOptional
 *  net.minecraftforge.event.ForgeEventFactory
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.items.IItemHandler
 *  net.minecraftforge.items.IItemHandlerModifiable
 *  net.minecraftforge.items.ItemHandlerHelper
 *  net.minecraftforge.items.ItemStackHandler
 *  net.minecraftforge.items.wrapper.CombinedInvWrapper
 *  net.minecraftforge.items.wrapper.EntityArmorInvWrapper
 *  net.minecraftforge.items.wrapper.EntityHandsInvWrapper
 *  net.minecraftforge.items.wrapper.RangedWrapper
 *  net.minecraftforge.network.NetworkHooks
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.tags.ITagManager
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package com.github.tartaricacid.touhoulittlemaid.entity.passive;

import com.github.tartaricacid.simplebedrockmodel.client.bedrock.model.BedrockPart;
import com.github.tartaricacid.touhoulittlemaid.TouhouLittleMaid;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.MaidAIChatManager;
import com.github.tartaricacid.touhoulittlemaid.api.backpack.IBackpackData;
import com.github.tartaricacid.touhoulittlemaid.api.backpack.IMaidBackpack;
import com.github.tartaricacid.touhoulittlemaid.api.client.render.MaidRenderState;
import com.github.tartaricacid.touhoulittlemaid.api.entity.IMaid;
import com.github.tartaricacid.touhoulittlemaid.api.entity.data.TaskDataKey;
import com.github.tartaricacid.touhoulittlemaid.api.event.InteractMaidEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidAfterEatEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidAttackEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidDeathEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidEquipEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidHurtTarget;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidPickupEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidPlaySoundEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidTamedEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidTickEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidTombstoneEvent;
import com.github.tartaricacid.touhoulittlemaid.api.event.MaidTypeNameEvent;
import com.github.tartaricacid.touhoulittlemaid.api.task.IAttackTask;
import com.github.tartaricacid.touhoulittlemaid.api.task.IMaidTask;
import com.github.tartaricacid.touhoulittlemaid.api.task.IRangedAttackTask;
import com.github.tartaricacid.touhoulittlemaid.capability.MaidNumCapabilityProvider;
import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.BedrockModel;
import com.github.tartaricacid.touhoulittlemaid.client.resource.CustomPackLoader;
import com.github.tartaricacid.touhoulittlemaid.client.resource.pojo.MaidModelInfo;
import com.github.tartaricacid.touhoulittlemaid.compat.curios.CuriosCompat;
import com.github.tartaricacid.touhoulittlemaid.compat.domesticationinnovation.PetBedDrop;
import com.github.tartaricacid.touhoulittlemaid.compat.slashblade.SlashBladeCompat;
import com.github.tartaricacid.touhoulittlemaid.compat.ysm.YsmCompat;
import com.github.tartaricacid.touhoulittlemaid.compat.ysm.event.YsmMaidClientTickEvent;
import com.github.tartaricacid.touhoulittlemaid.config.ServerConfig;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.MaidConfig;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.MiscConfig;
import com.github.tartaricacid.touhoulittlemaid.datagen.tag.TagBlock;
import com.github.tartaricacid.touhoulittlemaid.datagen.tag.TagEntity;
import com.github.tartaricacid.touhoulittlemaid.datagen.tag.TagItem;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.MaidBrain;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.brain.MaidSchedule;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.control.MaidMoveControl;
import com.github.tartaricacid.touhoulittlemaid.entity.ai.navigation.MaidPathNavigation;
import com.github.tartaricacid.touhoulittlemaid.entity.backpack.BackpackManager;
import com.github.tartaricacid.touhoulittlemaid.entity.backpack.BigBackpack;
import com.github.tartaricacid.touhoulittlemaid.entity.backpack.EmptyBackpack;
import com.github.tartaricacid.touhoulittlemaid.entity.backpack.MiddleBackpack;
import com.github.tartaricacid.touhoulittlemaid.entity.backpack.SmallBackpack;
import com.github.tartaricacid.touhoulittlemaid.entity.chatbubble.ChatBubbleDataCollection;
import com.github.tartaricacid.touhoulittlemaid.entity.chatbubble.ChatBubbleManager;
import com.github.tartaricacid.touhoulittlemaid.entity.chatbubble.ChatBubbleRegister;
import com.github.tartaricacid.touhoulittlemaid.entity.data.MaidTaskDataMaps;
import com.github.tartaricacid.touhoulittlemaid.entity.favorability.FavorabilityManager;
import com.github.tartaricacid.touhoulittlemaid.entity.favorability.Type;
import com.github.tartaricacid.touhoulittlemaid.entity.info.ServerCustomPackLoader;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityPowerPoint;
import com.github.tartaricacid.touhoulittlemaid.entity.item.EntityTombstone;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.DefaultMaidSoundPack;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.MaidConfigManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.MaidGameRecordManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.MaidKillRecordManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.MaidNavigationManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.MaidSwimManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.PickType;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.SchedulePos;
import com.github.tartaricacid.touhoulittlemaid.entity.projectile.MaidFishingHook;
import com.github.tartaricacid.touhoulittlemaid.entity.task.TaskIdle;
import com.github.tartaricacid.touhoulittlemaid.entity.task.TaskManager;
import com.github.tartaricacid.touhoulittlemaid.init.InitAttribute;
import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.init.InitSounds;
import com.github.tartaricacid.touhoulittlemaid.init.InitTrigger;
import com.github.tartaricacid.touhoulittlemaid.inventory.container.backpack.BaubleContainer;
import com.github.tartaricacid.touhoulittlemaid.inventory.container.config.MaidConfigContainer;
import com.github.tartaricacid.touhoulittlemaid.inventory.handler.BaubleItemHandler;
import com.github.tartaricacid.touhoulittlemaid.inventory.handler.MaidBackpackHandler;
import com.github.tartaricacid.touhoulittlemaid.inventory.handler.MaidHandsInvWrapper;
import com.github.tartaricacid.touhoulittlemaid.inventory.handler.MaidInvWrapper;
import com.github.tartaricacid.touhoulittlemaid.item.ItemFilm;
import com.github.tartaricacid.touhoulittlemaid.mixin.accessor.ArrowAccessor;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ItemBreakMessage;
import com.github.tartaricacid.touhoulittlemaid.network.message.PlayMaidSoundMessage;
import com.github.tartaricacid.touhoulittlemaid.network.message.SendEffectMessage;
import com.github.tartaricacid.touhoulittlemaid.network.message.SyncYsmMaidDataMessage;
import com.github.tartaricacid.touhoulittlemaid.util.ItemsUtil;
import com.github.tartaricacid.touhoulittlemaid.util.ParseI18n;
import com.github.tartaricacid.touhoulittlemaid.util.TeleportHelper;
import com.github.tartaricacid.touhoulittlemaid.world.backups.MaidBackupsManager;
import com.github.tartaricacid.touhoulittlemaid.world.data.MaidWorldData;
import com.google.common.collect.Lists;
import com.mojang.serialization.Dynamic;
import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.CrossbowAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.schedule.Activity;
import net.minecraft.world.entity.schedule.Schedule;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ProjectileWeaponItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.ITeleporter;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.IItemHandlerModifiable;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.wrapper.CombinedInvWrapper;
import net.minecraftforge.items.wrapper.EntityArmorInvWrapper;
import net.minecraftforge.items.wrapper.EntityHandsInvWrapper;
import net.minecraftforge.items.wrapper.RangedWrapper;
import net.minecraftforge.network.NetworkHooks;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.tags.ITagManager;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class EntityMaid
extends TamableAnimal
implements CrossbowAttackMob,
IMaid {
    public static final EntityType<EntityMaid> TYPE = EntityType.Builder.of(EntityMaid::new, (MobCategory)MobCategory.CREATURE).sized(0.6f, 1.5f).clientTrackingRange(10).build("maid");
    public static final String IS_YSM_MODEL_TAG = "IsYsmModel";
    public static final String YSM_MODEL_ID_TAG = "YsmModelId";
    public static final String YSM_MODEL_TEXTURE_TAG = "YsmModelTexture";
    public static final String YSM_MODEL_NAME_TAG = "YsmModelName";
    public static final String YSM_ROULETTE_ANIM_TAG = "YsmRouletteAnim";
    public static final String YSM_ROAMING_VARS_TAG = "YsmRoamingVars";
    public static final String YSM_ROAMING_UPDATE_FLAG_TAG = "YsmRoamingUpdateFlag";
    public static final String MODEL_ID_TAG = "ModelId";
    public static final String SOUND_PACK_ID_TAG = "SoundPackId";
    public static final String MAID_BACKPACK_TYPE = "MaidBackpackType";
    public static final String MAID_INVENTORY_TAG = "MaidInventory";
    public static final String MAID_BAUBLE_INVENTORY_TAG = "MaidBaubleInventory";
    public static final String MAID_HIDE_INVENTORY_TAG = "MaidHideInventory";
    public static final String MAID_TASK_INVENTORY_TAG = "MaidTaskInventory";
    public static final String EXPERIENCE_TAG = "MaidExperience";
    private static final long WARNING_TIME_NANOS = Duration.ofMillis(50L).toNanos();
    private static final int MAX_TELEPORT_ATTEMPTS_TIMES = 10;
    public static final int BAUBLE_INV_SIZE = 30;
    private static final EntityDataAccessor<Boolean> DATA_IS_YSM_MODEL = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<String> DATA_YSM_MODEL_ID = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    private static final EntityDataAccessor<String> DATA_YSM_MODEL_TEXTURE = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Component> DATA_YSM_MODEL_NAME = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.COMPONENT);
    private static final EntityDataAccessor<String> DATA_MODEL_ID = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    private static final EntityDataAccessor<String> DATA_SOUND_PACK_ID = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    private static final EntityDataAccessor<String> DATA_TASK = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Boolean> DATA_BEGGING = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_INVULNERABLE = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_HUNGER = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_FAVORABILITY = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_EXPERIENCE = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_STRUCK_BY_LIGHTNING = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_IS_CHARGING_CROSSBOW = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_ARM_RISE = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<MaidSchedule> SCHEDULE_MODE = SynchedEntityData.defineId(EntityMaid.class, MaidSchedule.DATA);
    private static final EntityDataAccessor<BlockPos> RESTRICT_CENTER = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BLOCK_POS);
    private static final EntityDataAccessor<Float> RESTRICT_RADIUS = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<ChatBubbleDataCollection> CHAT_BUBBLE = SynchedEntityData.defineId(EntityMaid.class, ChatBubbleRegister.INSTANCE);
    private static final EntityDataAccessor<String> BACKPACK_TYPE = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    private static final EntityDataAccessor<ItemStack> BACKPACK_ITEM_SHOW = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.ITEM_STACK);
    private static final EntityDataAccessor<String> BACKPACK_FLUID = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Boolean> DATA_IS_AIMING = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    static final EntityDataAccessor<CompoundTag> GAME_SKILL = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.COMPOUND_TAG);
    static final EntityDataAccessor<Byte> GAME_STATUE = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BYTE);
    static final EntityDataAccessor<Boolean> DATA_PICKUP = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    static final EntityDataAccessor<Boolean> DATA_HOME_MODE = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    static final EntityDataAccessor<Boolean> DATA_RIDEABLE = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    static final EntityDataAccessor<Boolean> BACKPACK_SHOW = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    static final EntityDataAccessor<Boolean> BACK_ITEM_SHOW = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    static final EntityDataAccessor<Boolean> CHATBUBBLE_SHOW = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    static final EntityDataAccessor<Float> SOUND_FREQ = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.FLOAT);
    static final EntityDataAccessor<Integer> PICKUP_TYPE = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.INT);
    static final EntityDataAccessor<Boolean> OPEN_DOOR = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    static final EntityDataAccessor<Boolean> OPEN_FENCE_GATE = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    static final EntityDataAccessor<Boolean> ACTIVE_CLIMBING = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<CompoundTag> TASK_DATA_SYNC = SynchedEntityData.defineId(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.COMPOUND_TAG);
    private static final String TASK_TAG = "MaidTask";
    private static final String STRUCK_BY_LIGHTNING_TAG = "StruckByLightning";
    private static final String INVULNERABLE_TAG = "Invulnerable";
    private static final String HUNGER_TAG = "MaidHunger";
    private static final String FAVORABILITY_TAG = "MaidFavorability";
    private static final String SCHEDULE_MODE_TAG = "MaidScheduleMode";
    private static final String BACKPACK_DATA_TAG = "MaidBackpackData";
    private static final String STRUCTURE_SPAWN_TAG = "StructureSpawn";
    private static final String DEFAULT_MODEL_ID = "touhou_little_maid:hakurei_reimu";
    @Deprecated
    private static final String BACKPACK_LEVEL_TAG = "MaidBackpackLevel";
    @Deprecated
    private static final String RESTRICT_CENTER_TAG = "MaidRestrictCenter";
    public final ItemStack[] handItemsForAnimation = new ItemStack[]{ItemStack.EMPTY, ItemStack.EMPTY};
    private final EntityArmorInvWrapper armorInvWrapper = new EntityArmorInvWrapper((LivingEntity)this);
    private final EntityHandsInvWrapper handsInvWrapper = new MaidHandsInvWrapper((LivingEntity)this);
    private final ItemStackHandler maidInv = new MaidBackpackHandler(36, this);
    private final BaubleItemHandler maidBauble = new BaubleItemHandler(30);
    private final ItemStackHandler hideInv = new ItemStackHandler(1);
    private final ItemStackHandler taskInv = new ItemStackHandler(9);
    private final MaidKillRecordManager killRecordManager = new MaidKillRecordManager();
    private final ChatBubbleManager chatBubbleManager = new ChatBubbleManager(this);
    private final MaidTaskDataMaps taskDataMaps = new MaidTaskDataMaps();
    private final FavorabilityManager favorabilityManager;
    private final MaidSwimManager swimManager;
    private final MaidNavigationManager navigationManager;
    private final MaidAIChatManager aiChatManager;
    private final SchedulePos schedulePos;
    private final ItemCooldowns cooldowns;
    public boolean guiOpening = false;
    public MaidFishingHook fishing = null;
    public MaidRenderState renderState = MaidRenderState.ENTITY;
    public boolean rouletteAnimPlaying = false;
    public String rouletteAnim = "empty";
    public boolean rouletteAnimDirty = false;
    public int roamingVarsUpdateFlag = 0;
    public Object2FloatOpenHashMap<String> roamingVars = new Object2FloatOpenHashMap();
    public int animationId = 0;
    public long animationRecordTime = -1L;
    public boolean shouldReset = false;
    private List<SendEffectMessage.EffectData> effects = Lists.newArrayList();
    private IMaidTask task = TaskManager.getIdleTask();
    private IMaidBackpack backpack = BackpackManager.getEmptyBackpack();
    private int playerHurtSoundCount = 120;
    private int pickupSoundCount = 5;
    private int backpackDelay = 0;
    private int passiveUseShieldTick = 0;
    private IBackpackData backpackData = null;
    private boolean syncTaskDataMaps = false;
    private MaidConfigManager configManager = new MaidConfigManager(this.entityData);
    private MaidGameRecordManager gameRecordManager = new MaidGameRecordManager(this);
    private boolean structureSpawn = false;
    private boolean canClimb = false;
    private boolean alreadyDropped = false;
    private int climbFallDelayTicks = 0;

    protected EntityMaid(EntityType<EntityMaid> type, Level world) {
        super(type, world);
        this.favorabilityManager = new FavorabilityManager(this);
        this.aiChatManager = new MaidAIChatManager(this);
        ResourceKey dimension = Objects.requireNonNullElse(world.dimension(), Level.OVERWORLD);
        this.schedulePos = new SchedulePos(BlockPos.ZERO, dimension.location());
        this.moveControl = new MaidMoveControl(this);
        this.swimManager = new MaidSwimManager(this);
        this.navigationManager = new MaidNavigationManager(this);
        this.cooldowns = new ItemCooldowns();
        this.setPersistenceRequired();
    }

    public EntityMaid(Level worldIn) {
        this(TYPE, worldIn);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return LivingEntity.createLivingAttributes().add(Attributes.FOLLOW_RANGE, 64.0).add(Attributes.ATTACK_KNOCKBACK).add(Attributes.ATTACK_DAMAGE).add(Attributes.LUCK).add(Attributes.ATTACK_SPEED).add((Attribute)ForgeMod.ENTITY_REACH.get(), 2.0).add((Attribute)InitAttribute.MAID_USE_ITEM_SPEED.get()).add((Attribute)InitAttribute.MAID_CROSSBOW_ATTACK_SPEED.get()).add((Attribute)InitAttribute.MAID_GUN_ATTACK_SPEED.get()).add((Attribute)InitAttribute.MAID_SHOOT_COOLDOWN.get()).add((Attribute)InitAttribute.MAID_TRIDENT_COOLDOWN.get()).add((Attribute)InitAttribute.MAID_PICKUP_RANGE.get()).add((Attribute)InitAttribute.MAID_PASSIVE_USE_SHIELD_TICK.get()).add((Attribute)InitAttribute.MAID_HUNGER.get());
    }

    public static boolean canInsertItem(ItemStack stack) {
        ResourceLocation key = ForgeRegistries.ITEMS.getKey((Object)stack.getItem());
        if (key != null && ((List)MaidConfig.MAID_BACKPACK_BLACKLIST.get()).contains(key.toString())) {
            return false;
        }
        return stack.getItem().canFitInsideContainerItems();
    }

    public static EntityDataAccessor<ChatBubbleDataCollection> getChatBubbleKey() {
        return CHAT_BUBBLE;
    }

    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_IS_YSM_MODEL, (Object)false);
        this.entityData.define(DATA_YSM_MODEL_ID, (Object)"");
        this.entityData.define(DATA_YSM_MODEL_TEXTURE, (Object)"");
        this.entityData.define(DATA_YSM_MODEL_NAME, (Object)Component.empty());
        this.entityData.define(DATA_MODEL_ID, (Object)DEFAULT_MODEL_ID);
        this.entityData.define(DATA_SOUND_PACK_ID, (Object)DefaultMaidSoundPack.getInitSoundPackId());
        this.entityData.define(DATA_TASK, (Object)TaskIdle.UID.toString());
        this.entityData.define(DATA_BEGGING, (Object)false);
        this.entityData.define(DATA_INVULNERABLE, (Object)false);
        this.entityData.define(DATA_HUNGER, (Object)0);
        this.entityData.define(DATA_FAVORABILITY, (Object)0);
        this.entityData.define(DATA_EXPERIENCE, (Object)0);
        this.entityData.define(DATA_STRUCK_BY_LIGHTNING, (Object)false);
        this.entityData.define(DATA_IS_CHARGING_CROSSBOW, (Object)false);
        this.entityData.define(DATA_ARM_RISE, (Object)false);
        this.entityData.define(SCHEDULE_MODE, (Object)MaidSchedule.DAY);
        this.entityData.define(RESTRICT_CENTER, (Object)BlockPos.ZERO);
        this.entityData.define(RESTRICT_RADIUS, (Object)Float.valueOf(((Integer)MaidConfig.MAID_NON_HOME_RANGE.get()).floatValue()));
        this.entityData.define(CHAT_BUBBLE, (Object)ChatBubbleDataCollection.getEmptyCollection());
        this.entityData.define(BACKPACK_TYPE, (Object)EmptyBackpack.ID.toString());
        this.entityData.define(BACKPACK_ITEM_SHOW, (Object)ItemStack.EMPTY);
        this.entityData.define(BACKPACK_FLUID, (Object)"");
        this.entityData.define(TASK_DATA_SYNC, (Object)new CompoundTag());
        this.entityData.define(DATA_IS_AIMING, (Object)false);
        if (this.configManager == null) {
            this.configManager = new MaidConfigManager(this.entityData);
        }
        this.configManager.defineSynchedData();
        if (this.gameRecordManager == null) {
            this.gameRecordManager = new MaidGameRecordManager(this);
        }
        this.gameRecordManager.defineSynchedData();
    }

    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (this.level.isClientSide && TASK_DATA_SYNC.equals(key)) {
            this.taskDataMaps.readFromServer(this.getSyncTaskData());
        }
    }

    @Nullable
    public <T> T getData(TaskDataKey<T> dataKey) {
        return this.taskDataMaps.getData(dataKey);
    }

    public <T> T getOrCreateData(TaskDataKey<T> dataKey, T defaultValue) {
        return this.taskDataMaps.getOrCreateData(dataKey, defaultValue);
    }

    public <T> void setData(TaskDataKey<T> dataKey, T value) {
        this.taskDataMaps.setData(dataKey, value);
    }

    public <T> void setAndSyncData(TaskDataKey<T> dataKey, T value) {
        this.setData(dataKey, value);
        this.syncTaskDataMaps = true;
    }

    protected PathNavigation createNavigation(Level levelIn) {
        return new MaidPathNavigation((Mob)this, levelIn);
    }

    public Brain<EntityMaid> getBrain() {
        return super.getBrain();
    }

    protected Brain.Provider<EntityMaid> brainProvider() {
        return Brain.provider(MaidBrain.getMemoryTypes(), MaidBrain.getSensorTypes());
    }

    protected Brain<?> makeBrain(Dynamic<?> dynamicIn) {
        Brain brain = this.brainProvider().makeBrain(dynamicIn);
        MaidBrain.registerBrainGoals((Brain<EntityMaid>)brain, this);
        return brain;
    }

    public void refreshBrain(ServerLevel serverWorldIn) {
        Brain<EntityMaid> brain = this.getBrain();
        brain.stopAll(serverWorldIn, (LivingEntity)this);
        this.brain = brain.copyWithoutBehaviors();
        MaidBrain.registerBrainGoals(this.getBrain(), this);
    }

    protected void customServerAiStep() {
        long timeRecord = Util.getNanos();
        this.level.getProfiler().push("maidBrain");
        if (!this.guiOpening) {
            this.getBrain().tick((ServerLevel)this.level, (LivingEntity)this);
        }
        this.level.getProfiler().pop();
        timeRecord = Util.getNanos() - timeRecord;
        if (((Boolean)ServerConfig.MAID_AI_TIME_DEBUG.get()).booleanValue() && timeRecord > WARNING_TIME_NANOS) {
            double timeMs = (double)timeRecord / 1000000.0;
            BlockPos blockPos = this.blockPosition();
            String taskId = this.getTask().getUid().toString();
            int searchRange = Math.round(this.getRestrictRadius());
            TouhouLittleMaid.LOGGER.error("Maid's AI taking too long! Time: {} ms, Pos: ({},{},{}), Task ID: {}, Search Range: {}", (Object)timeMs, (Object)blockPos.getX(), (Object)blockPos.getY(), (Object)blockPos.getZ(), (Object)taskId, (Object)searchRange);
        }
        super.customServerAiStep();
    }

    public void tick() {
        Level level;
        if (!MinecraftForge.EVENT_BUS.post((Event)new MaidTickEvent(this))) {
            super.tick();
            this.maidBauble.fireEvent((b, s) -> {
                b.onTick(this, (ItemStack)s);
                return false;
            });
        }
        if (YsmCompat.isInstalled() && this.isYsmModel()) {
            if (this.level.isClientSide) {
                MinecraftForge.EVENT_BUS.post((Event)new YsmMaidClientTickEvent(this));
            }
            if (!this.level.isClientSide && this.rouletteAnimDirty) {
                this.rouletteAnimDirty = false;
                SyncYsmMaidDataMessage message = new SyncYsmMaidDataMessage(this.getId(), this.rouletteAnim, this.rouletteAnimPlaying, this.roamingVars);
                NetworkHandler.sendToTrackingEntity(message, (Entity)this);
            }
        }
        int saveIntervalTick = (Integer)ServerConfig.MAID_BACKUP_INTERVAL_SECONDS.get() * 20;
        int checkTick = Math.abs(this.getUUID().hashCode()) % saveIntervalTick;
        if (this.level.getGameTime() % (long)saveIntervalTick == (long)checkTick && (level = this.level) instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)level;
            MaidBackupsManager.save(serverLevel.getServer(), this);
        }
    }

    public void baseTick() {
        super.baseTick();
        if (this.backpackDelay > 0) {
            --this.backpackDelay;
        }
        if (this.playerHurtSoundCount > 0) {
            --this.playerHurtSoundCount;
        }
        if (this.climbFallDelayTicks > 0) {
            --this.climbFallDelayTicks;
            this.fallDistance = 0.0f;
        }
        this.spawnPortalParticle();
        this.randomRestoreHealth();
        this.onMaidSleep();
        this.syncData();
        this.gameRecordManager.tick();
    }

    public void rideTick() {
        super.rideTick();
        Entity vehicle = this.getVehicle();
        if (vehicle != null && !vehicle.getType().is(TagEntity.MAID_VEHICLE_ROTATE_BLOCKLIST)) {
            this.setYHeadRot(vehicle.getYRot());
            this.setYBodyRot(vehicle.getYRot());
        }
    }

    private void syncData() {
        if (!this.level.isClientSide && this.syncTaskDataMaps) {
            this.setSyncTaskData(this.taskDataMaps.getUpdateTag());
            this.syncTaskDataMaps = false;
        }
    }

    private void onMaidSleep() {
        if (this.isSleeping()) {
            this.getSleepingPos().ifPresent(pos -> this.setPos((double)pos.getX() + 0.5, (double)pos.getY() + 0.5625, (double)pos.getZ() + 0.5));
            this.setDeltaMovement(Vec3.ZERO);
            if (!this.isSilent()) {
                this.setSilent(true);
            }
        } else if (this.isSilent()) {
            this.setSilent(false);
        }
    }

    public void aiStep() {
        super.aiStep();
        this.updateSwingTime();
        this.navigationManager.tick();
        if (!this.level.isClientSide) {
            this.chatBubbleManager.tick();
            if (this.backpackData != null) {
                this.level.getProfiler().push("maidBackpackData");
                this.backpackData.serverTick(this);
                this.level.getProfiler().pop();
            }
            this.level.getProfiler().push("maidFavorability");
            this.favorabilityManager.tick();
            this.level.getProfiler().pop();
            this.level.getProfiler().push("maidSchedulePos");
            this.schedulePos.tick(this);
            this.level.getProfiler().pop();
            this.level.getProfiler().push("maidCooldowns");
            this.cooldowns.tick();
            if (this.passiveUseShieldTick > 0) {
                ItemStack offHandItem = this.getItemInHand(InteractionHand.OFF_HAND);
                this.passiveUseShieldTick = offHandItem.canPerformAction(ToolActions.SHIELD_BLOCK) ? --this.passiveUseShieldTick : 1;
                if (this.passiveUseShieldTick == 1 && this.isUsingItem() && this.getUsedItemHand() == InteractionHand.OFF_HAND) {
                    this.stopUsingItem();
                }
            }
            this.level.getProfiler().pop();
        }
    }

    public InteractionResult mobInteract(Player playerIn, InteractionHand hand) {
        if (playerIn instanceof FakePlayer) {
            return InteractionResult.PASS;
        }
        if (hand == InteractionHand.MAIN_HAND && this.isOwnedBy((LivingEntity)playerIn)) {
            ItemStack stack = playerIn.getMainHandItem();
            InteractMaidEvent event = new InteractMaidEvent(playerIn, this, stack);
            if (MinecraftForge.EVENT_BUS.post((Event)event) || stack.interactLivingEntity(playerIn, (LivingEntity)this, hand).consumesAction() || this.openMaidGui(playerIn)) {
                return InteractionResult.SUCCESS;
            }
        } else {
            return this.tameMaid(playerIn.getItemInHand(hand), playerIn);
        }
        return InteractionResult.PASS;
    }

    private InteractionResult tameMaid(ItemStack stack, Player player) {
        return player.getCapability(MaidNumCapabilityProvider.MAID_NUM_CAP).map(cap -> {
            if (cap.canAdd() || player.isCreative()) {
                boolean isNormal = !this.isTame() && this.getTamedItem().test(stack);
                boolean isNtr = EntityMaid.getNtrItem().test(stack);
                if (isNormal || isNtr) {
                    if (!player.isCreative()) {
                        stack.shrink(1);
                        cap.add();
                    }
                    this.tame(player);
                    this.navigation.stop();
                    this.setTarget(null);
                    this.brain.eraseMemory(MemoryModuleType.ATTACK_TARGET);
                    this.level.broadcastEntityEvent((Entity)this, (byte)7);
                    this.playSound((SoundEvent)InitSounds.MAID_TAMED.get(), 1.0f, 1.0f);
                    if (player instanceof ServerPlayer) {
                        ServerPlayer serverPlayer = (ServerPlayer)player;
                        InitTrigger.MAID_EVENT.trigger(serverPlayer, "tamed_maid");
                        if (this.isStructureSpawn()) {
                            InitTrigger.MAID_EVENT.trigger(serverPlayer, "tamed_maid_from_structure");
                        }
                    }
                    MinecraftForge.EVENT_BUS.post((Event)new MaidTamedEvent(this, player, isNtr));
                    return InteractionResult.SUCCESS;
                }
            } else if (player instanceof ServerPlayer) {
                MutableComponent msg = Component.translatable((String)"message.touhou_little_maid.owner_maid_num.can_not_add", (Object[])new Object[]{cap.get(), cap.getMaxNum()});
                player.sendSystemMessage((Component)msg);
            }
            return InteractionResult.PASS;
        }).orElse(InteractionResult.PASS);
    }

    protected void pushEntities() {
        AttributeInstance attribute;
        AABB pickupBox;
        List entityList;
        super.pushEntities();
        if (this.isPickup() && this.isTame() && !(entityList = this.level.getEntities((Entity)this, pickupBox = (attribute = this.getAttribute((Attribute)InitAttribute.MAID_PICKUP_RANGE.get())) != null ? this.getBoundingBox().inflate(attribute.getValue()) : this.getBoundingBox().inflate(0.5), this::canPickup)).isEmpty() && this.isAlive()) {
            for (Entity entityPickup : entityList) {
                if (entityPickup instanceof ItemEntity) {
                    this.pickupItem((ItemEntity)entityPickup, false);
                }
                if (entityPickup instanceof ExperienceOrb) {
                    this.pickupXPOrb((ExperienceOrb)entityPickup);
                }
                if (entityPickup instanceof EntityPowerPoint) {
                    this.pickupPowerPoint((EntityPowerPoint)entityPickup);
                }
                if (!(entityPickup instanceof AbstractArrow)) continue;
                this.pickupArrow((AbstractArrow)entityPickup, false);
            }
        }
    }

    public boolean pickupItem(ItemEntity entityItem, boolean simulate) {
        MaidPickupEvent.ItemResultPre event = new MaidPickupEvent.ItemResultPre(this, entityItem, simulate);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return event.isCanPickup();
        }
        if (!this.level.isClientSide && entityItem.isAlive() && !entityItem.hasPickUpDelay()) {
            ItemStack itemstack = entityItem.getItem();
            if (!EntityMaid.canInsertItem(itemstack)) {
                return false;
            }
            int count = itemstack.getCount();
            if (count == (itemstack = ItemHandlerHelper.insertItemStacked((IItemHandler)this.getAvailableInv(false), (ItemStack)itemstack, (boolean)simulate)).getCount()) {
                return false;
            }
            if (!simulate) {
                this.take((Entity)entityItem, count - itemstack.getCount());
                this.tryPlayMaidPickupSound();
                ItemStack copy = new ItemStack((ItemLike)itemstack.getItem(), count - itemstack.getCount());
                if (itemstack.isEmpty()) {
                    entityItem.discard();
                } else {
                    entityItem.setItem(itemstack);
                }
                MinecraftForge.EVENT_BUS.post((Event)new MaidPickupEvent.ItemResultPost(this, copy));
            }
            return true;
        }
        return false;
    }

    public void pickupXPOrb(ExperienceOrb entityXPOrb) {
        MaidPickupEvent.ExperienceResult event = new MaidPickupEvent.ExperienceResult(this, entityXPOrb, false);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return;
        }
        if (!this.level.isClientSide && entityXPOrb.isAlive() && entityXPOrb.tickCount > 2) {
            this.take((Entity)entityXPOrb, 1);
            this.tryPlayMaidPickupSound();
            CombinedInvWrapper allItems = new CombinedInvWrapper(new IItemHandlerModifiable[]{this.armorInvWrapper, this.handsInvWrapper, this.maidBauble});
            ItemStack itemstack = this.getRandomItemWithMendingEnchantments((IItemHandler)allItems);
            if (!itemstack.isEmpty() && itemstack.isDamaged()) {
                int i = Math.min((int)((float)entityXPOrb.value * itemstack.getXpRepairRatio()), itemstack.getDamageValue());
                entityXPOrb.value -= i / 2;
                itemstack.setDamageValue(itemstack.getDamageValue() - i);
            }
            if (entityXPOrb.value > 0) {
                this.setExperience(this.getExperience() + entityXPOrb.value);
            }
            entityXPOrb.discard();
        }
    }

    public void pickupPowerPoint(EntityPowerPoint powerPoint) {
        MaidPickupEvent.PowerPointResult event = new MaidPickupEvent.PowerPointResult(this, powerPoint, false);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return;
        }
        if (!this.level.isClientSide && powerPoint.isAlive() && powerPoint.throwTime == 0) {
            powerPoint.take((Entity)this, 1);
            this.tryPlayMaidPickupSound();
            LazyOptional allItems = this.getCapability(ForgeCapabilities.ITEM_HANDLER, null);
            ItemStack itemstack = this.getRandomItemWithMendingEnchantments(allItems);
            int xpValue = EntityPowerPoint.transPowerValueToXpValue(powerPoint.getValue());
            if (!itemstack.isEmpty() && itemstack.isDamaged()) {
                int i = Math.min((int)((float)xpValue * itemstack.getXpRepairRatio()), itemstack.getDamageValue());
                xpValue -= i / 2;
                itemstack.setDamageValue(itemstack.getDamageValue() - i);
            }
            if (xpValue > 0) {
                this.setExperience(this.getExperience() + xpValue);
            }
            powerPoint.discard();
        }
    }

    private ItemStack getRandomItemWithMendingEnchantments(LazyOptional<IItemHandler> cap) {
        return cap.map(this::getRandomItemWithMendingEnchantments).orElse(ItemStack.EMPTY);
    }

    private ItemStack getRandomItemWithMendingEnchantments(IItemHandler handler) {
        ArrayList stacks = Lists.newArrayList();
        for (int i = 0; i < handler.getSlots(); ++i) {
            ItemStack stackInSlot = handler.getStackInSlot(i);
            if (stackInSlot.isEmpty() || stackInSlot.getEnchantmentLevel(Enchantments.MENDING) <= 0 || !stackInSlot.isDamaged() || stackInSlot.is(TagItem.MAID_MENDING_BLOCKLIST_ITEM)) continue;
            stacks.add(stackInSlot);
        }
        return stacks.isEmpty() ? ItemStack.EMPTY : (ItemStack)stacks.get(this.getRandom().nextInt(stacks.size()));
    }

    public boolean pickupArrow(AbstractArrow arrow, boolean simulate) {
        MaidPickupEvent.ArrowResult event = new MaidPickupEvent.ArrowResult(this, arrow, simulate);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return event.isCanPickup();
        }
        if (!this.level.isClientSide && arrow.isAlive() && arrow.shakeTime <= 0) {
            if (arrow.pickup != AbstractArrow.Pickup.ALLOWED) {
                return false;
            }
            ItemStack stack = this.getArrowFromEntity(arrow);
            if (stack.isEmpty()) {
                return false;
            }
            if (!ItemHandlerHelper.insertItemStacked((IItemHandler)this.getAvailableInv(false), (ItemStack)stack, (boolean)simulate).isEmpty()) {
                return false;
            }
            if (!simulate) {
                this.take((Entity)arrow, 1);
                this.tryPlayMaidPickupSound();
                arrow.discard();
            }
            return true;
        }
        return false;
    }

    public void tryPlayMaidPickupSound() {
        if (!MinecraftForge.EVENT_BUS.post((Event)new MaidPlaySoundEvent(this))) {
            --this.pickupSoundCount;
            if (this.pickupSoundCount == 0) {
                this.playSound((SoundEvent)InitSounds.MAID_ITEM_GET.get(), 1.0f, 1.0f);
                this.pickupSoundCount = 5;
            }
        }
    }

    private ItemStack getArrowFromEntity(AbstractArrow entity) {
        ArrowAccessor mixinArrow;
        if (entity instanceof ArrowAccessor && ((mixinArrow = (ArrowAccessor)entity).tlmInGround() || entity.isNoPhysics())) {
            return mixinArrow.getTlmPickupItem();
        }
        return ItemStack.EMPTY;
    }

    public double getMeleeAttackRangeSqr(LivingEntity entity) {
        int attackPlusDistance = this.favorabilityManager.getAttackDistancePlusByPoint(this.getFavorability());
        double attackDistance = this.getAttributeValue((Attribute)ForgeMod.ENTITY_REACH.get()) + (double)attackPlusDistance;
        return attackDistance * attackDistance;
    }

    public boolean doHurtTarget(Entity target) {
        IAttackTask attackTask;
        MaidHurtTarget.Pre event = new MaidHurtTarget.Pre(this, target);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return true;
        }
        this.maidBauble.fireEvent((b, s) -> {
            b.onMeleeAttack(this, (ItemStack)s, target);
            return false;
        });
        boolean result = super.doHurtTarget(target);
        if (result) {
            this.doSweepHurt(target);
            ItemStack mainHandItem = this.getMainHandItem();
            if (target instanceof LivingEntity) {
                LivingEntity livingEntity = (LivingEntity)target;
                mainHandItem.getItem().hurtEnemy(mainHandItem, livingEntity, (LivingEntity)this);
            }
        }
        MaidHurtTarget.Post postEvent = new MaidHurtTarget.Post(this, target, result);
        MinecraftForge.EVENT_BUS.post((Event)postEvent);
        IMaidTask iMaidTask = this.getTask();
        if (iMaidTask instanceof IAttackTask && (attackTask = (IAttackTask)iMaidTask).hasExtraAttack(this, target)) {
            boolean extraResult = attackTask.doExtraAttack(this, target);
            return result && extraResult;
        }
        return result;
    }

    private void doSweepHurt(Entity target) {
        ItemStack mainhandItem = this.getItemInHand(InteractionHand.MAIN_HAND);
        boolean canSweep = mainhandItem.canPerformAction(ToolActions.SWORD_SWEEP);
        float sweepingDamageRatio = EnchantmentHelper.getSweepingDamageRatio((LivingEntity)this);
        if (canSweep && sweepingDamageRatio > 0.0f) {
            float baseDamage = (float)this.getAttributeValue(Attributes.ATTACK_DAMAGE);
            float sweepDamage = 1.0f + sweepingDamageRatio * baseDamage;
            AABB sweepRange = this.getFavorabilityManager().getSweepRange(target, this.getFavorability());
            List hurtEntities = this.level.getEntitiesOfClass(LivingEntity.class, sweepRange);
            for (LivingEntity entity : hurtEntities) {
                if (entity == this || entity == target || this.isAlliedTo((Entity)entity) || !this.canAttack(entity) || !this.canAttackType(entity.getType())) continue;
                float posX = Mth.sin((float)(this.getYRot() * ((float)Math.PI / 180)));
                float posY = -Mth.cos((float)(this.getYRot() * ((float)Math.PI / 180)));
                entity.knockback(0.4, (double)posX, (double)posY);
                entity.hurt(this.damageSources().mobAttack((LivingEntity)this), sweepDamage);
            }
            this.level.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.PLAYER_ATTACK_SWEEP, this.getSoundSource(), 1.0f, 1.0f);
            this.spawnSweepAttackParticle();
        }
    }

    public boolean hurt(DamageSource source, float amount) {
        Player player;
        if (MinecraftForge.EVENT_BUS.post((Event)new MaidAttackEvent(this, source, amount))) {
            return false;
        }
        Entity entity = source.getEntity();
        if (entity instanceof Player && this.isAlliedTo((Entity)(player = (Player)entity))) {
            amount = Mth.clamp((float)(amount / 5.0f), (float)0.0f, (float)2.0f);
            return super.hurt(source, amount);
        }
        if (source.is(DamageTypeTags.IS_PROJECTILE) && this.canUseShield()) {
            boolean isUsingShield;
            boolean bl = isUsingShield = this.isUsingItem() && this.getUsedItemHand() == InteractionHand.OFF_HAND;
            if (!isUsingShield) {
                this.startUsingItem(InteractionHand.OFF_HAND);
                AttributeInstance attribute = this.getAttribute((Attribute)InitAttribute.MAID_PASSIVE_USE_SHIELD_TICK.get());
                this.passiveUseShieldTick = attribute != null ? (int)attribute.getValue() : 100;
            }
        }
        return super.hurt(source, amount);
    }

    @Nullable
    public Entity changeDimension(ServerLevel serverLevel, ITeleporter teleporter) {
        if (this.level instanceof ServerLevel && !this.isRemoved()) {
            int MAX_RETRY = 16;
            for (int i = 0; i < 16; ++i) {
                if (!TeleportHelper.teleport(this)) continue;
                this.addEffect(new MobEffectInstance(MobEffects.GLOWING, 200, 1, true, false));
            }
        }
        return null;
    }

    public void onAddedToWorld() {
        MaidWorldData data;
        super.onAddedToWorld();
        if (this.getOwnerUUID() != null && (data = MaidWorldData.get(this.level)) != null) {
            data.removeInfo(this);
        }
    }

    public void onRemovedFromWorld() {
        MaidWorldData data;
        super.onRemovedFromWorld();
        if (!this.level.isClientSide && this.isAlive() && this.getOwnerUUID() != null && (data = MaidWorldData.get(this.level)) != null) {
            data.addInfo(this);
        }
    }

    public void die(DamageSource cause) {
        boolean baubleCancel = this.maidBauble.fireEvent((b, s) -> b.onDeath(this, (ItemStack)s, cause));
        if (!baubleCancel && !MinecraftForge.EVENT_BUS.post((Event)new MaidDeathEvent(this, cause))) {
            this.clearFire();
            this.setTicksFrozen(0);
            this.setSharedFlagOnFire(false);
            this.removeAllEffects();
            super.die(cause);
            this.sendMaidPos();
        }
    }

    private void sendMaidPos() {
        LivingEntity livingEntity;
        if (this.dead && !this.level.isClientSide && this.level.getGameRules().getBoolean(GameRules.RULE_SHOWDEATHMESSAGES) && (livingEntity = this.getOwner()) instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer)livingEntity;
            BlockPos blockPos = this.blockPosition();
            String name = new ResourceLocation(this.getModelId()).getPath();
            MutableComponent msg = Component.literal((String)"[name:\"%s\", x:%d, y:%d, z:%d, dim:%s]".formatted(name, blockPos.getX(), blockPos.getY(), blockPos.getZ(), this.level.dimension().location().toString()));
            serverPlayer.sendSystemMessage((Component)msg);
        }
    }

    public boolean canPickup(Entity pickupEntity, boolean checkInWater) {
        if (this.isPickup()) {
            if (checkInWater && pickupEntity.isInWater()) {
                return false;
            }
            PickType pickupType = this.configManager.getPickupType();
            if (pickupType.canPickItem() && pickupEntity instanceof ItemEntity) {
                return this.pickupItem((ItemEntity)pickupEntity, true);
            }
            if (pickupType.canPickItem() && pickupEntity instanceof AbstractArrow) {
                return this.pickupArrow((AbstractArrow)pickupEntity, true);
            }
            if (pickupType.canPickXp() && pickupEntity instanceof ExperienceOrb) {
                return true;
            }
            return pickupType.canPickXp() && pickupEntity instanceof EntityPowerPoint;
        }
        return false;
    }

    public boolean canPickup(Entity pickupEntity) {
        return this.canPickup(pickupEntity, false);
    }

    public void setChargingCrossbow(boolean isCharging) {
        this.entityData.set(DATA_IS_CHARGING_CROSSBOW, (Object)isCharging);
    }

    public void shootCrossbowProjectile(LivingEntity target, ItemStack crossbow, Projectile projectileEntity, float projectileAngle) {
        if (projectileEntity instanceof AbstractArrow) {
            AbstractArrow arrow = (AbstractArrow)projectileEntity;
            AttributeInstance attackDamage = this.getAttribute(Attributes.ATTACK_DAMAGE);
            double attackValue = 2.0;
            if (attackDamage != null) {
                attackValue = attackDamage.getBaseValue();
            }
            float multiplier = (float)(attackValue / 2.0);
            arrow.setBaseDamage(arrow.getBaseDamage() * (double)multiplier);
        }
        this.shootCrossbowProjectile((LivingEntity)this, target, projectileEntity, projectileAngle, 1.6f);
    }

    public void shootCrossbowProjectile(LivingEntity shooter, LivingEntity target, Projectile projectile, float angle, float velocityIn) {
        double x = target.getX() - shooter.getX();
        double y = target.getEyeY() - shooter.getEyeY();
        double z = target.getZ() - shooter.getZ();
        float distance = shooter.distanceTo((Entity)target);
        float velocity = Mth.clamp((float)(distance / 10.0f), (float)velocityIn, (float)3.2f);
        float inaccuracy = 1.0f - Mth.clamp((float)(distance / 100.0f), (float)0.0f, (float)0.9f);
        projectile.setNoGravity(true);
        projectile.shoot(x, y, z, velocity, inaccuracy);
        shooter.playSound(SoundEvents.CROSSBOW_SHOOT, 1.0f, 1.0f / (shooter.getRandom().nextFloat() * 0.4f + 0.8f));
    }

    public void onCrossbowAttackPerformed() {
        this.noActionTime = 0;
    }

    @Nullable
    public LivingEntity getTarget() {
        return this.brain.getMemory(MemoryModuleType.ATTACK_TARGET).orElse(null);
    }

    public ItemStack getProjectile(ItemStack weaponStack) {
        if (this.getOffhandItem().getItem() instanceof FireworkRocketItem) {
            return this.getOffhandItem();
        }
        Item item = this.getMainHandItem().getItem();
        if (!(item instanceof ProjectileWeaponItem)) {
            return ItemStack.EMPTY;
        }
        ProjectileWeaponItem weaponItem = (ProjectileWeaponItem)item;
        CombinedInvWrapper handler = this.getAvailableInv(true);
        int slot = ItemsUtil.findStackSlot((IItemHandler)handler, weaponItem.getAllSupportedProjectiles());
        if (slot < 0) {
            return ItemStack.EMPTY;
        }
        return handler.getStackInSlot(slot);
    }

    public void thunderHit(ServerLevel world, LightningBolt lightning) {
        super.thunderHit(world, lightning);
        if (!this.isStruckByLightning()) {
            double beforeMaxHealth = this.getAttributeBaseValue(Attributes.MAX_HEALTH);
            Objects.requireNonNull(this.getAttribute(Attributes.MAX_HEALTH)).setBaseValue(beforeMaxHealth + 20.0);
            this.setStruckByLightning(true);
            LivingEntity livingEntity = this.getOwner();
            if (livingEntity instanceof ServerPlayer) {
                ServerPlayer serverPlayer = (ServerPlayer)livingEntity;
                InitTrigger.MAID_EVENT.trigger(serverPlayer, "lightning_bolt");
                if (this.getMaxHealth() >= 100.0f) {
                    InitTrigger.MAID_EVENT.trigger(serverPlayer, "maid_100_healthy");
                }
            }
        }
    }

    protected void hurtArmor(DamageSource damageSource, float damage) {
        if (damage <= 0.0f) {
            return;
        }
        if ((damage /= 4.0f) < 1.0f) {
            damage = 1.0f;
        }
        for (int i = 0; i < this.armorInvWrapper.getSlots(); ++i) {
            boolean fireResistant;
            ItemStack stack = this.armorInvWrapper.getStackInSlot(i);
            boolean bl = fireResistant = damageSource.is(DamageTypeTags.IS_FIRE) && stack.getItem().isFireResistant();
            if (fireResistant || !(stack.getItem() instanceof ArmorItem)) continue;
            int index = i;
            stack.hurtAndBreak((int)damage, (LivingEntity)this, maid -> maid.broadcastBreakEvent(EquipmentSlot.byTypeAndIndex((EquipmentSlot.Type)EquipmentSlot.Type.ARMOR, (int)index)));
        }
    }

    public void performRangedAttack(LivingEntity target, float distanceFactor) {
        IMaidTask maidTask = this.getTask();
        if (maidTask instanceof IRangedAttackTask) {
            IRangedAttackTask rangedAttackTask = (IRangedAttackTask)maidTask;
            this.maidBauble.fireEvent((b, s) -> {
                b.onRangedAttack(this, (ItemStack)s, rangedAttackTask);
                return false;
            });
            rangedAttackTask.performRangedAttack(this, target, distanceFactor);
        }
    }

    public boolean canAttackType(EntityType<?> typeIn) {
        return typeIn != EntityType.ARMOR_STAND;
    }

    public boolean canAttack(LivingEntity target) {
        IMaidTask iMaidTask = this.getTask();
        if (iMaidTask instanceof IAttackTask) {
            IAttackTask attackTask = (IAttackTask)iMaidTask;
            return attackTask.canAttack(this, target);
        }
        return super.canAttack(target);
    }

    public boolean shouldLeaveMountOrSitForDanger() {
        Entity vehicle = this.getVehicle();
        return vehicle == null || !(vehicle.getControllingPassenger() instanceof Player);
    }

    public void sendItemBreakMessage(ItemStack stack) {
        if (!this.level.isClientSide) {
            NetworkHandler.sendToNearby((Entity)this, new ItemBreakMessage(this.getId(), stack));
        }
    }

    private void randomRestoreHealth() {
        if (this.getHealth() < this.getMaxHealth() && (double)this.random.nextFloat() < 0.0025) {
            this.heal(1.0f);
            this.spawnRestoreHealthParticle(this.random.nextInt(3) + 7);
        }
    }

    private void spawnPortalParticle() {
        if (this.level.isClientSide && this.getIsInvulnerable() && ((Boolean)MiscConfig.INVULNERABLE_PARTICLE_EFFECT.get()).booleanValue() && this.getOwner() != null) {
            this.level.addParticle((ParticleOptions)ParticleTypes.PORTAL, this.getX() + (this.random.nextDouble() - 0.5) * (double)this.getBbWidth(), this.getY() + this.random.nextDouble() * (double)this.getBbHeight() - 0.25, this.getZ() + (this.random.nextDouble() - 0.5) * (double)this.getBbWidth(), (this.random.nextDouble() - 0.5) * 2.0, -this.random.nextDouble(), (this.random.nextDouble() - 0.5) * 2.0);
        }
    }

    public void spawnRestoreHealthParticle(int particleCount) {
        if (this.level.isClientSide) {
            for (int i = 0; i < particleCount; ++i) {
                double xRandom = this.random.nextGaussian() * 0.02;
                double yRandom = this.random.nextGaussian() * 0.02;
                double zRandom = this.random.nextGaussian() * 0.02;
                this.level.addParticle((ParticleOptions)ParticleTypes.ENTITY_EFFECT, this.getX() + (double)(this.random.nextFloat() * this.getBbWidth() * 2.0f) - (double)this.getBbWidth() - xRandom * 10.0, this.getY() + (double)(this.random.nextFloat() * this.getBbHeight()) - yRandom * 10.0, this.getZ() + (double)(this.random.nextFloat() * this.getBbWidth() * 2.0f) - (double)this.getBbWidth() - zRandom * 10.0, 0.9, 0.1, 0.1);
            }
        }
    }

    public void spawnExplosionParticle() {
        if (this.level.isClientSide) {
            for (int i = 0; i < 20; ++i) {
                float mx = (this.random.nextFloat() - 0.5f) * 0.02f;
                float my = (this.random.nextFloat() - 0.5f) * 0.02f;
                float mz = (this.random.nextFloat() - 0.5f) * 0.02f;
                this.level.addParticle((ParticleOptions)ParticleTypes.CLOUD, this.getX() + (double)this.random.nextFloat() - 0.5, this.getY() + (double)this.random.nextFloat() - 0.5, this.getZ() + (double)this.random.nextFloat() - 0.5, (double)mx, (double)my, (double)mz);
            }
        }
    }

    public void spawnBubbleParticle() {
        if (this.level.isClientSide) {
            for (int i = 0; i < 8; ++i) {
                double offsetX = 2.0 * this.random.nextDouble() - 1.0;
                double offsetY = this.random.nextDouble() / 2.0;
                double offsetZ = 2.0 * this.random.nextDouble() - 1.0;
                this.level.addParticle((ParticleOptions)ParticleTypes.BUBBLE, this.getX() + offsetX, this.getY() + offsetY, this.getZ() + offsetZ, 0.0, 0.1, 0.0);
            }
        }
    }

    public void spawnHeartParticle() {
        if (this.level.isClientSide) {
            for (int i = 0; i < 8; ++i) {
                double offsetX = this.random.nextGaussian() * 0.02;
                double offsetY = this.random.nextGaussian() * 0.02;
                double offsetZ = this.random.nextGaussian() * 0.02;
                this.level.addParticle((ParticleOptions)ParticleTypes.HEART, this.getRandomX(1.0), this.getRandomY() + 0.5, this.getRandomZ(1.0), offsetX, offsetY, offsetZ);
            }
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    public void spawnRankUpParticle() {
        if (this.level.isClientSide) {
            Minecraft minecraft = Minecraft.getInstance();
            minecraft.particleEngine.createTrackingEmitter((Entity)this, (ParticleOptions)ParticleTypes.TOTEM_OF_UNDYING, 30);
            this.level.playLocalSound(this.getX(), this.getY(), this.getZ(), SoundEvents.BELL_BLOCK, this.getSoundSource(), 1.0f, 1.0f, false);
            minecraft.gui.setTitle((Component)Component.translatable((String)"message.touhou_little_maid.gomoku.rank_up.title"));
            minecraft.gui.setSubtitle((Component)Component.translatable((String)"message.touhou_little_maid.gomoku.rank_up.subtitle"));
        }
    }

    private void spawnSweepAttackParticle() {
        double xOffset = -Mth.sin((float)(this.getYRot() * ((float)Math.PI / 180)));
        double zOffset = Mth.cos((float)(this.getYRot() * ((float)Math.PI / 180)));
        Level level = this.level;
        if (level instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)level;
            serverLevel.sendParticles((ParticleOptions)ParticleTypes.SWEEP_ATTACK, this.getX() + xOffset, this.getY(0.5), this.getZ() + zOffset, 0, xOffset, 0.0, zOffset, 0.0);
        }
    }

    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putString(MODEL_ID_TAG, this.getModelId());
        compound.putBoolean(IS_YSM_MODEL_TAG, this.isYsmModel());
        compound.putString(YSM_MODEL_ID_TAG, this.getYsmModelId());
        compound.putString(YSM_MODEL_TEXTURE_TAG, this.getYsmModelTexture());
        compound.putString(YSM_MODEL_NAME_TAG, Component.Serializer.toJson((Component)this.getYsmModelName()));
        compound.putString(YSM_ROULETTE_ANIM_TAG, this.rouletteAnim);
        compound.putInt(YSM_ROAMING_UPDATE_FLAG_TAG, this.roamingVarsUpdateFlag);
        CompoundTag roamingVarsTag = new CompoundTag();
        this.roamingVars.forEach((arg_0, arg_1) -> ((CompoundTag)roamingVarsTag).putFloat(arg_0, arg_1));
        compound.put(YSM_ROAMING_VARS_TAG, (Tag)roamingVarsTag);
        compound.putString(SOUND_PACK_ID_TAG, this.getSoundPackId());
        compound.putString(TASK_TAG, this.getTask().getUid().toString());
        compound.put(MAID_INVENTORY_TAG, (Tag)this.maidInv.serializeNBT());
        compound.put(MAID_BAUBLE_INVENTORY_TAG, (Tag)this.maidBauble.serializeNBT());
        compound.put(MAID_HIDE_INVENTORY_TAG, (Tag)this.hideInv.serializeNBT());
        compound.put(MAID_TASK_INVENTORY_TAG, (Tag)this.taskInv.serializeNBT());
        compound.putBoolean(STRUCK_BY_LIGHTNING_TAG, this.isStruckByLightning());
        compound.putBoolean(INVULNERABLE_TAG, this.getIsInvulnerable());
        compound.putInt(HUNGER_TAG, this.getHunger());
        compound.putInt(FAVORABILITY_TAG, this.getFavorability());
        compound.putInt(EXPERIENCE_TAG, this.getExperience());
        compound.putString(SCHEDULE_MODE_TAG, this.getSchedule().name());
        compound.putString(MAID_BACKPACK_TYPE, this.getMaidBackpackType().getId().toString());
        compound.putBoolean(STRUCTURE_SPAWN_TAG, this.structureSpawn);
        this.configManager.addAdditionalSaveData(compound);
        this.gameRecordManager.addAdditionalSaveData(compound);
        this.favorabilityManager.addAdditionalSaveData(compound);
        this.schedulePos.save(compound);
        if (this.backpackData != null) {
            CompoundTag tag = new CompoundTag();
            this.backpackData.save(tag, this);
            compound.put(BACKPACK_DATA_TAG, (Tag)tag);
        } else {
            compound.put(BACKPACK_DATA_TAG, (Tag)new CompoundTag());
        }
        this.taskDataMaps.writeSaveData(compound);
        this.killRecordManager.addAdditionalSaveData(compound);
        this.aiChatManager.writeToTag(compound);
    }

    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        this.taskDataMaps.readSaveData(compound);
        this.setSyncTaskData(this.taskDataMaps.getUpdateTag());
        if (compound.contains(MODEL_ID_TAG, 8)) {
            this.setModelId(compound.getString(MODEL_ID_TAG));
        }
        if (compound.contains(IS_YSM_MODEL_TAG, 1)) {
            this.setIsYsmModel(compound.getBoolean(IS_YSM_MODEL_TAG));
        }
        if (compound.contains(YSM_MODEL_ID_TAG, 8)) {
            this.setYsmModelId(compound.getString(YSM_MODEL_ID_TAG));
        }
        if (compound.contains(YSM_MODEL_TEXTURE_TAG, 8)) {
            this.setYsmModelTexture(compound.getString(YSM_MODEL_TEXTURE_TAG));
        }
        if (compound.contains(YSM_MODEL_NAME_TAG, 8)) {
            MutableComponent component = Component.Serializer.fromJson((String)compound.getString(YSM_MODEL_NAME_TAG));
            this.setYsmModelName((Component)Objects.requireNonNullElse(component, Component.empty()));
        }
        if (compound.contains(YSM_ROULETTE_ANIM_TAG, 8)) {
            this.rouletteAnim = compound.getString(YSM_ROULETTE_ANIM_TAG);
        }
        if (compound.contains(YSM_ROAMING_UPDATE_FLAG_TAG, 3)) {
            this.roamingVarsUpdateFlag = compound.getInt(YSM_ROAMING_UPDATE_FLAG_TAG);
        }
        if (compound.contains(YSM_ROAMING_VARS_TAG, 10)) {
            CompoundTag roamingVarsTag = compound.getCompound(YSM_ROAMING_VARS_TAG);
            roamingVarsTag.getAllKeys().forEach(key -> this.roamingVars.put(key, roamingVarsTag.getFloat(key)));
        }
        if (compound.contains(SOUND_PACK_ID_TAG, 8)) {
            this.setSoundPackId(compound.getString(SOUND_PACK_ID_TAG));
        }
        if (compound.contains(SCHEDULE_MODE_TAG, 8)) {
            this.setSchedule(MaidSchedule.valueOf(compound.getString(SCHEDULE_MODE_TAG)));
        }
        if (compound.contains(TASK_TAG, 8)) {
            ResourceLocation uid = new ResourceLocation(compound.getString(TASK_TAG));
            IMaidTask task = TaskManager.findTask(uid).orElse(TaskManager.getIdleTask());
            this.setTask(task);
        }
        if (compound.contains(BACKPACK_LEVEL_TAG, 3)) {
            int backpackLevel = compound.getInt(BACKPACK_LEVEL_TAG);
            if (backpackLevel == 1) {
                BackpackManager.findBackpack(SmallBackpack.ID).ifPresent(this::setMaidBackpackType);
            }
            if (backpackLevel == 2) {
                BackpackManager.findBackpack(MiddleBackpack.ID).ifPresent(this::setMaidBackpackType);
            }
            if (backpackLevel == 3) {
                BackpackManager.findBackpack(BigBackpack.ID).ifPresent(this::setMaidBackpackType);
            }
            compound.remove(BACKPACK_LEVEL_TAG);
        }
        if (compound.contains(MAID_INVENTORY_TAG, 10)) {
            this.maidInv.deserializeNBT(compound.getCompound(MAID_INVENTORY_TAG));
        }
        if (compound.contains(MAID_BAUBLE_INVENTORY_TAG, 10)) {
            int oldSize;
            CompoundTag baubleTag = compound.getCompound(MAID_BAUBLE_INVENTORY_TAG);
            if (baubleTag.contains("Size", 3) && (oldSize = baubleTag.getInt("Size")) < 30) {
                baubleTag.putInt("Size", 30);
            }
            this.maidBauble.deserializeNBT(baubleTag);
        }
        if (compound.contains(MAID_HIDE_INVENTORY_TAG, 10)) {
            this.hideInv.deserializeNBT(compound.getCompound(MAID_HIDE_INVENTORY_TAG));
        }
        if (compound.contains(MAID_TASK_INVENTORY_TAG, 10)) {
            this.taskInv.deserializeNBT(compound.getCompound(MAID_TASK_INVENTORY_TAG));
        }
        if (compound.contains(STRUCK_BY_LIGHTNING_TAG, 1)) {
            this.setStruckByLightning(compound.getBoolean(STRUCK_BY_LIGHTNING_TAG));
        }
        if (compound.contains(INVULNERABLE_TAG, 1)) {
            this.setEntityInvulnerable(compound.getBoolean(INVULNERABLE_TAG));
        }
        if (compound.contains(HUNGER_TAG, 3)) {
            this.setHunger(compound.getInt(HUNGER_TAG));
        }
        if (compound.contains(FAVORABILITY_TAG, 3)) {
            this.setFavorability(compound.getInt(FAVORABILITY_TAG));
        }
        if (compound.contains(EXPERIENCE_TAG, 3)) {
            this.setExperience(compound.getInt(EXPERIENCE_TAG));
        }
        if (compound.contains(STRUCTURE_SPAWN_TAG, 1)) {
            this.structureSpawn = compound.getBoolean(STRUCTURE_SPAWN_TAG);
        }
        if (compound.contains(RESTRICT_CENTER_TAG, 10)) {
            BlockPos blockPos = NbtUtils.readBlockPos((CompoundTag)compound.getCompound(RESTRICT_CENTER_TAG));
            this.schedulePos.setHomeModeEnable(this, blockPos);
            compound.remove(RESTRICT_CENTER_TAG);
        }
        if (compound.contains(MAID_BACKPACK_TYPE, 8)) {
            ResourceLocation id = new ResourceLocation(compound.getString(MAID_BACKPACK_TYPE));
            IMaidBackpack backpack = BackpackManager.findBackpack(id).orElse(BackpackManager.getEmptyBackpack());
            this.setMaidBackpackType(backpack);
            if (this.backpackData != null && compound.contains(BACKPACK_DATA_TAG, 10)) {
                this.backpackData.load(compound.getCompound(BACKPACK_DATA_TAG), this);
            }
        }
        this.configManager.readAdditionalSaveData(compound);
        this.gameRecordManager.readAdditionalSaveData(compound);
        this.favorabilityManager.readAdditionalSaveData(compound);
        this.schedulePos.load(compound, this);
        this.setBackpackShowItem(this.maidInv.getStackInSlot(5));
        this.killRecordManager.readAdditionalSaveData(compound);
        this.aiChatManager.readFromTag(compound);
    }

    public boolean openMaidGui(Player player) {
        return this.openMaidGui(player, 0);
    }

    public boolean openMaidGui(Player player, int tabIndex) {
        if (player instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer)player;
            if (!this.isSleeping()) {
                this.navigation.stop();
                int id = this.getId();
                MenuProvider guiProvider = this.getGuiProvider(tabIndex);
                NetworkHooks.openScreen((ServerPlayer)serverPlayer, (MenuProvider)guiProvider, buffer -> buffer.writeInt(id));
            }
        }
        return true;
    }

    private MenuProvider getGuiProvider(int tabIndex) {
        return switch (tabIndex) {
            case 1 -> this.task.getTaskConfigGuiProvider(this);
            case 2 -> MaidConfigContainer.create(this.getId());
            case 3 -> BaubleContainer.create(this);
            case 4 -> CuriosCompat.create(this);
            default -> this.getMaidBackpackType().getGuiProvider(this.getId());
        };
    }

    public <T> LazyOptional<T> getCapability(Capability<T> capability, @Nullable Direction facing) {
        if (this.isAlive() && capability == ForgeCapabilities.ITEM_HANDLER) {
            if (facing == null) {
                return LazyOptional.of(() -> new CombinedInvWrapper(new IItemHandlerModifiable[]{this.armorInvWrapper, this.handsInvWrapper, this.maidInv, this.maidBauble})).cast();
            }
            if (facing.getAxis().isVertical()) {
                return LazyOptional.of(() -> this.handsInvWrapper).cast();
            }
            if (facing.getAxis().isHorizontal()) {
                return LazyOptional.of(() -> this.armorInvWrapper).cast();
            }
        }
        return super.getCapability(capability, facing);
    }

    protected void dropEquipment() {
        if (this.getOwnerUUID() != null && !this.level.isClientSide && !PetBedDrop.hasPetBedPos(this)) {
            Vec3 position = Vec3.atBottomCenterOf((Vec3i)this.blockPosition());
            if (this.getY() < (double)(this.level.getMinBuildHeight() + 5)) {
                position = new Vec3(position.x, (double)(this.level.getMinBuildHeight() + 5), position.z);
            }
            if (this.getY() > (double)this.level.getMaxBuildHeight()) {
                position = new Vec3(position.x, (double)this.level.getMaxBuildHeight(), position.z);
            }
            EntityTombstone tombstone = new EntityTombstone(this.level, this.getOwnerUUID(), position);
            tombstone.setMaidName(this.getDisplayName());
            CombinedInvWrapper invWrapper = new CombinedInvWrapper(new IItemHandlerModifiable[]{this.armorInvWrapper, this.handsInvWrapper, this.maidInv, this.maidBauble, this.hideInv, this.taskInv});
            this.destroyVanishingCursedItems(invWrapper);
            for (int i = 0; i < invWrapper.getSlots(); ++i) {
                int size = invWrapper.getSlotLimit(i);
                tombstone.insertItem(invWrapper.extractItem(i, size, false));
            }
            IMaidBackpack maidBackpack = this.getMaidBackpackType();
            tombstone.insertItem(maidBackpack.getTakeOffItemStack(ItemStack.EMPTY, null, this));
            maidBackpack.onSpawnTombstone(this, tombstone);
            ItemStack filmItem = ItemFilm.maidToFilm(this);
            tombstone.insertItem(filmItem);
            MaidTombstoneEvent tombstoneEvent = new MaidTombstoneEvent(this, tombstone);
            if (MinecraftForge.EVENT_BUS.post((Event)tombstoneEvent)) {
                return;
            }
            MaidWorldData maidWorldData = MaidWorldData.get(this.level);
            if (maidWorldData != null) {
                maidWorldData.addTombstones(this, tombstone);
            }
            this.alreadyDropped = true;
            this.level.addFreshEntity((Entity)tombstone);
        }
    }

    private void destroyVanishingCursedItems(CombinedInvWrapper invWrapper) {
        if (this.level.getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY)) {
            return;
        }
        for (int i = 0; i < invWrapper.getSlots(); ++i) {
            ItemStack stack = invWrapper.getStackInSlot(i);
            if (stack.isEmpty() || !EnchantmentHelper.hasVanishingCurse((ItemStack)stack) || stack.is(TagItem.MAID_VANISHING_BLOCKLIST_ITEM)) continue;
            invWrapper.setStackInSlot(i, ItemStack.EMPTY);
        }
    }

    public void remove(Entity.RemovalReason reason) {
        if (reason == Entity.RemovalReason.KILLED && !this.alreadyDropped) {
            this.dropEquipment();
        }
        super.remove(reason);
    }

    protected void completeUsingItem() {
        this.getSwimManager().resetEatBreatheItem();
        super.completeUsingItem();
        this.backCurrentHandItemStack();
    }

    public void memoryHandItemStack(ItemStack itemStack) {
        ItemStack extractItem;
        ItemStack hideItemStack = this.getHideInv().getStackInSlot(0);
        if (!hideItemStack.isEmpty() && !(extractItem = this.getHideInv().extractItem(0, hideItemStack.getCount(), false)).isEmpty()) {
            ItemEntity itemEntity = new ItemEntity(this.level(), this.getX(), this.getY() + 0.5, this.getZ(), extractItem);
            this.level.addFreshEntity((Entity)itemEntity);
        }
        ItemHandlerHelper.insertItemStacked((IItemHandler)this.getHideInv(), (ItemStack)itemStack, (boolean)false);
    }

    private void backCurrentHandItemStack() {
        ItemStack stack;
        ItemStack offhandItem = this.getItemInHand(InteractionHand.OFF_HAND);
        if (!offhandItem.isEmpty() && !(stack = ItemHandlerHelper.insertItemStacked((IItemHandler)this.getAvailableBackpackInv(), (ItemStack)offhandItem.copy(), (boolean)false)).isEmpty()) {
            ItemEntity itemEntity = new ItemEntity(this.level(), this.getX(), this.getY() + 0.5, this.getZ(), stack);
            this.level.addFreshEntity((Entity)itemEntity);
        }
        ItemStack output = this.getHideInv().extractItem(0, this.getHideInv().getStackInSlot(0).getCount(), false);
        this.setItemInHand(InteractionHand.OFF_HAND, output);
    }

    public ItemStack eat(Level level, ItemStack food) {
        ItemStack foodAfterEat = super.eat(level, food);
        MinecraftForge.EVENT_BUS.post((Event)new MaidAfterEatEvent(this, foodAfterEat));
        return foodAfterEat;
    }

    protected boolean isAlwaysExperienceDropper() {
        return true;
    }

    public int getExperienceReward() {
        return this.getExperience();
    }

    protected Component getTypeName() {
        MaidTypeNameEvent typeNameEvent = new MaidTypeNameEvent(this);
        MinecraftForge.EVENT_BUS.post((Event)typeNameEvent);
        if (typeNameEvent.getTypeName() != null) {
            return typeNameEvent.getTypeName();
        }
        if (YsmCompat.isInstalled() && this.isYsmModel()) {
            Component name = this.getYsmModelName();
            if (name.equals(Component.empty())) {
                return Component.literal((String)this.getYsmModelId());
            }
            return name;
        }
        Optional<MaidModelInfo> info = ServerCustomPackLoader.SERVER_MAID_MODELS.getInfo(this.getModelId());
        return (Component)info.map(maidModelInfo -> ParseI18n.parse(maidModelInfo.getName())).orElseGet(() -> Component.literal((String)this.getType().getDescriptionId()));
    }

    public SpawnGroupData finalizeSpawn(ServerLevelAccessor worldIn, DifficultyInstance difficultyIn, MobSpawnType reason, @Nullable SpawnGroupData spawnDataIn, @Nullable CompoundTag dataTag) {
        int modelSize;
        if (reason == MobSpawnType.STRUCTURE) {
            this.structureSpawn = true;
        }
        if ((modelSize = ServerCustomPackLoader.SERVER_MAID_MODELS.getModelSize()) > 0) {
            int skipRandom = this.random.nextInt(modelSize);
            Optional modelId = ServerCustomPackLoader.SERVER_MAID_MODELS.getModelIdSet().stream().skip(skipRandom).findFirst();
            return modelId.map(id -> {
                this.setModelId((String)id);
                return spawnDataIn;
            }).orElse(spawnDataIn);
        }
        return spawnDataIn;
    }

    public void setItemSlot(EquipmentSlot slot, ItemStack stack) {
        super.setItemSlot(slot, stack);
        if (!this.level.isClientSide) {
            MinecraftForge.EVENT_BUS.post((Event)new MaidEquipEvent(this, slot, stack));
        }
    }

    public void onEquipItem(EquipmentSlot slot, ItemStack oldItem, ItemStack newItem) {
        ServerPlayer serverPlayer;
        super.onEquipItem(slot, oldItem, newItem);
        if (newItem.isEmpty() || this.firstTick || !slot.isArmor()) {
            return;
        }
        LivingEntity livingEntity = this.getOwner();
        if (livingEntity instanceof ServerPlayer) {
            serverPlayer = (ServerPlayer)livingEntity;
            InitTrigger.MAID_EVENT.trigger(serverPlayer, "any_equipment");
        }
        if (this.isNetheriteArmor(newItem)) {
            for (EquipmentSlot slotIn : EquipmentSlot.values()) {
                ItemStack itemBySlot;
                if (!slotIn.isArmor() || slotIn == slot || this.isNetheriteArmor(itemBySlot = this.getItemBySlot(slotIn))) continue;
                return;
            }
            LivingEntity livingEntity2 = this.getOwner();
            if (livingEntity2 instanceof ServerPlayer) {
                serverPlayer = (ServerPlayer)livingEntity2;
                InitTrigger.MAID_EVENT.trigger(serverPlayer, "all_netherite_equipment");
            }
        }
    }

    private boolean isNetheriteArmor(ItemStack stack) {
        Item item = stack.getItem();
        if (item instanceof ArmorItem) {
            ArmorItem armorItem = (ArmorItem)item;
            return armorItem.getMaterial() == ArmorMaterials.NETHERITE;
        }
        return false;
    }

    public void playSound(SoundEvent soundEvent, float volume, float pitch) {
        if (soundEvent.getLocation().getPath().startsWith("maid") && !this.level.isClientSide) {
            NetworkHandler.sendToNearby((Entity)this, new PlayMaidSoundMessage(soundEvent.getLocation(), this.getSoundPackId(), this.getId()), 16);
        } else {
            super.playSound(soundEvent, volume, pitch);
        }
    }

    @Nullable
    protected SoundEvent getAmbientSound() {
        if (MinecraftForge.EVENT_BUS.post((Event)new MaidPlaySoundEvent(this))) {
            return null;
        }
        return this.task.getAmbientSound(this);
    }

    @Nullable
    protected SoundEvent getHurtSound(DamageSource damageSourceIn) {
        if (MinecraftForge.EVENT_BUS.post((Event)new MaidPlaySoundEvent(this))) {
            return null;
        }
        if (damageSourceIn.is(DamageTypeTags.IS_FIRE)) {
            return (SoundEvent)InitSounds.MAID_HURT_FIRE.get();
        }
        if (damageSourceIn.getEntity() instanceof Player) {
            if (this.playerHurtSoundCount == 0) {
                this.playerHurtSoundCount = 120;
                return (SoundEvent)InitSounds.MAID_PLAYER.get();
            }
            return null;
        }
        return (SoundEvent)InitSounds.MAID_HURT.get();
    }

    protected SoundEvent getDeathSound() {
        if (MinecraftForge.EVENT_BUS.post((Event)new MaidPlaySoundEvent(this))) {
            return null;
        }
        return (SoundEvent)InitSounds.MAID_DEATH.get();
    }

    public float getVoicePitch() {
        return 1.0f + this.random.nextFloat() * 0.1f;
    }

    public float getStandingEyeHeight(Pose poseIn, EntityDimensions sizeIn) {
        return sizeIn.height * (this.isMaidInSittingPose() ? 0.65f : 0.85f);
    }

    public boolean isBaby() {
        return false;
    }

    public AgeableMob getBreedOffspring(ServerLevel serverWorld, AgeableMob ageableEntity) {
        return null;
    }

    public boolean isFood(ItemStack stack) {
        return false;
    }

    public boolean canBeLeashed(Player player) {
        return this.isOwnedBy((LivingEntity)player) && super.canBeLeashed(player);
    }

    public boolean canPathReach(BlockPos pos) {
        Path path = this.getNavigation().createPath(pos, 0);
        return path != null && path.canReach();
    }

    public boolean canPathReach(Entity entity) {
        Path path = this.getNavigation().createPath(entity, 0);
        return path != null && path.canReach();
    }

    public boolean canFireProjectileWeapon(ProjectileWeaponItem shootableItem) {
        return this.getTask() instanceof IRangedAttackTask;
    }

    public boolean canSee(LivingEntity target) {
        IMaidTask iMaidTask = this.getTask();
        if (iMaidTask instanceof IRangedAttackTask) {
            IRangedAttackTask rangedTask = (IRangedAttackTask)iMaidTask;
            return rangedTask.canSee(this, target);
        }
        return BehaviorUtils.canSee((LivingEntity)this, (LivingEntity)target);
    }

    public AABB searchDimension() {
        if (this.getScheduleDetail() == Activity.WORK) {
            return this.getTask().searchDimension(this);
        }
        return TaskManager.getIdleTask().searchDimension(this);
    }

    public float searchRadius() {
        return this.getTask().searchRadius(this);
    }

    @OnlyIn(value=Dist.CLIENT)
    public AABB getBoundingBoxForCulling() {
        BedrockModel model = CustomPackLoader.MAID_MODELS.getModel(this.getModelId()).orElse(null);
        if (model == null) {
            return super.getBoundingBoxForCulling();
        }
        return model.getRenderBoundingBox().move(this.position());
    }

    @OnlyIn(value=Dist.CLIENT)
    public Vec3 getLeashOffset() {
        String modelId = this.getModelId();
        Vec3 pose = this.getLegacyLeashOffset(modelId);
        if (pose != null) {
            return pose;
        }
        return super.getLeashOffset();
    }

    @Nullable
    @OnlyIn(value=Dist.CLIENT)
    private Vec3 getLegacyLeashOffset(String modelId) {
        Optional<BedrockModel<Mob>> modelOptional = CustomPackLoader.MAID_MODELS.getModel(modelId);
        Optional<MaidModelInfo> infoOptional = CustomPackLoader.MAID_MODELS.getInfo(modelId);
        if (modelOptional.isPresent() && infoOptional.isPresent()) {
            BedrockModel<Mob> model = modelOptional.get();
            float renderEntityScale = infoOptional.get().getRenderEntityScale();
            BedrockPart arm = null;
            HumanoidArm armSide = HumanoidArm.RIGHT;
            if (model.hasRightArm()) {
                arm = model.getRightArm();
            } else if (model.hasLeftArm()) {
                arm = model.getLeftArm();
                armSide = HumanoidArm.LEFT;
            }
            if (arm != null) {
                BedrockPart positioningModel = model.getArmPositioningModel(armSide);
                Vector3f positionVec = positioningModel != null ? positioningModel.getTranslateAndRotateVector3f() : new Vector3f(0.0f, 0.5f, 0.0f);
                Vector3f armVec = arm.getTranslateAndRotateVector3f();
                Vector3f pose = armVec.add((Vector3fc)positionVec);
                return new Vec3((double)(pose.x() * renderEntityScale), (1.5 - (double)pose.y) * (double)renderEntityScale, (double)(pose.z() * renderEntityScale));
            }
            if (model.hasHead()) {
                BedrockPart head = model.getHead();
                return new Vec3((double)(head.x * renderEntityScale), (1.5 - (double)(head.y / 16.0f)) * (double)renderEntityScale, (double)(head.z * renderEntityScale));
            }
        }
        return null;
    }

    public void swing(InteractionHand pHand) {
        SlashBladeCompat.swingSlashBlade(this, this.getItemInHand(pHand));
        super.swing(pHand);
    }

    protected void updateUsingItem(ItemStack usingItem) {
        AttributeInstance attribute;
        ItemStack currentItem;
        if (this.isUsingItem() && ((currentItem = this.getUseItem()).isEmpty() || currentItem.getUseDuration() <= 0)) {
            this.stopUsingItem();
            return;
        }
        if (!usingItem.isEmpty() && (attribute = this.getAttribute((Attribute)InitAttribute.MAID_USE_ITEM_SPEED.get())) != null) {
            this.useItemRemaining = this.useItemRemaining - (int)attribute.getValue() + 1;
        }
        super.updateUsingItem(usingItem);
    }

    public boolean shouldRenderAtSqrDistance(double distance) {
        double range = 64.0 * EntityMaid.getViewScale();
        return distance < range * range;
    }

    public void startSleeping(BlockPos pPos) {
        super.startSleeping(pPos);
        this.setHealth(this.getMaxHealth());
        this.favorabilityManager.apply(Type.SLEEP);
        LivingEntity livingEntity = this.getOwner();
        if (livingEntity instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer)livingEntity;
            InitTrigger.MAID_EVENT.trigger(serverPlayer, "maid_sleep");
        }
    }

    public void setBackpackDelay() {
        this.backpackDelay = 20;
    }

    public boolean backpackHasDelay() {
        return this.backpackDelay > 0;
    }

    @Override
    public String getModelId() {
        return (String)this.entityData.get(DATA_MODEL_ID);
    }

    public void setModelId(String modelId) {
        this.entityData.set(DATA_MODEL_ID, (Object)modelId);
    }

    @Override
    public boolean isYsmModel() {
        return (Boolean)this.entityData.get(DATA_IS_YSM_MODEL);
    }

    @Override
    public void setIsYsmModel(boolean isYsmModel) {
        this.entityData.set(DATA_IS_YSM_MODEL, (Object)isYsmModel);
    }

    @Override
    public String getYsmModelId() {
        return (String)this.entityData.get(DATA_YSM_MODEL_ID);
    }

    protected void setYsmModelId(String modelId) {
        this.entityData.set(DATA_YSM_MODEL_ID, (Object)modelId);
    }

    @Override
    public String getYsmModelTexture() {
        return (String)this.entityData.get(DATA_YSM_MODEL_TEXTURE);
    }

    protected void setYsmModelTexture(String texture) {
        this.entityData.set(DATA_YSM_MODEL_TEXTURE, (Object)texture);
    }

    @Override
    public Component getYsmModelName() {
        return (Component)this.entityData.get(DATA_YSM_MODEL_NAME);
    }

    protected void setYsmModelName(Component name) {
        this.entityData.set(DATA_YSM_MODEL_NAME, (Object)name);
    }

    @Override
    public void setYsmModel(String modelId, String texture, Component name) {
        if (!modelId.equals(this.getYsmModelId())) {
            this.roamingVars = new Object2FloatOpenHashMap();
            this.stopRouletteAnim();
        }
        this.setYsmModelId(modelId);
        this.setYsmModelTexture(texture);
        this.setYsmModelName(name);
    }

    @Override
    public void playRouletteAnim(String rouletteAnim) {
        this.rouletteAnimPlaying = true;
        this.rouletteAnim = rouletteAnim;
        this.rouletteAnimDirty = true;
    }

    @Override
    public void stopRouletteAnim() {
        this.rouletteAnimPlaying = false;
        this.rouletteAnimDirty = true;
    }

    public String getSoundPackId() {
        return (String)this.entityData.get(DATA_SOUND_PACK_ID);
    }

    public void setSoundPackId(String soundPackId) {
        this.entityData.set(DATA_SOUND_PACK_ID, (Object)soundPackId);
    }

    @Override
    public boolean isMaidInSittingPose() {
        return super.isInSittingPose();
    }

    @Override
    public boolean isBegging() {
        return (Boolean)this.entityData.get(DATA_BEGGING);
    }

    public void setBegging(boolean begging) {
        this.entityData.set(DATA_BEGGING, (Object)begging);
    }

    public boolean isHomeModeEnable() {
        return this.configManager.isHomeModeEnable();
    }

    public void setHomeModeEnable(boolean enable) {
        this.configManager.setHomeModeEnable(enable);
    }

    public MaidConfigManager getConfigManager() {
        return this.configManager;
    }

    public boolean isWithinRestriction() {
        return this.isWithinRestriction(this.blockPosition());
    }

    public boolean isWithinRestriction(BlockPos pos) {
        if (this.hasRestriction()) {
            return this.getRestrictCenter().distSqr((Vec3i)pos) < (double)(this.getRestrictRadius() * this.getRestrictRadius());
        }
        return true;
    }

    public void restrictTo(BlockPos pos, int distance) {
        this.entityData.set(RESTRICT_CENTER, (Object)pos);
        this.entityData.set(RESTRICT_RADIUS, (Object)Float.valueOf(distance));
    }

    public BlockPos getRestrictCenter() {
        return (BlockPos)this.entityData.get(RESTRICT_CENTER);
    }

    public float getRestrictRadius() {
        return ((Float)this.entityData.get(RESTRICT_RADIUS)).floatValue();
    }

    public void clearRestriction() {
        this.schedulePos.clear(this);
    }

    public boolean hasRestriction() {
        return this.isHomeModeEnable();
    }

    public BlockPos getBrainSearchPos() {
        if (this.hasRestriction()) {
            return this.getRestrictCenter();
        }
        return this.blockPosition();
    }

    public boolean canBrainMoving() {
        return !this.isMaidInSittingPose() && !this.isPassenger() && !this.isSleeping() && !this.isLeashed();
    }

    public boolean isPickup() {
        return this.configManager.isPickup();
    }

    public void setPickup(boolean isPickup) {
        this.configManager.setPickup(isPickup);
    }

    public boolean isRideable() {
        return this.configManager.isRideable();
    }

    public void setRideable(boolean rideable) {
        this.configManager.setRideable(rideable);
    }

    public int getHunger() {
        return (Integer)this.entityData.get(DATA_HUNGER);
    }

    public void setHunger(int hunger) {
        this.entityData.set(DATA_HUNGER, (Object)hunger);
    }

    @Override
    public int getFavorability() {
        return (Integer)this.entityData.get(DATA_FAVORABILITY);
    }

    public void setFavorability(int favorability) {
        this.entityData.set(DATA_FAVORABILITY, (Object)favorability);
    }

    @Override
    public int getExperience() {
        return (Integer)this.entityData.get(DATA_EXPERIENCE);
    }

    public void setExperience(int experience) {
        this.entityData.set(DATA_EXPERIENCE, (Object)experience);
    }

    public boolean isStruckByLightning() {
        return (Boolean)this.entityData.get(DATA_STRUCK_BY_LIGHTNING);
    }

    public void setStruckByLightning(boolean isStruck) {
        this.entityData.set(DATA_STRUCK_BY_LIGHTNING, (Object)isStruck);
    }

    @Override
    public boolean isSwingingArms() {
        return (Boolean)this.entityData.get(DATA_ARM_RISE);
    }

    public void setSwingingArms(boolean swingingArms) {
        this.entityData.set(DATA_ARM_RISE, (Object)swingingArms);
    }

    public String getBackpackFluid() {
        return (String)this.entityData.get(BACKPACK_FLUID);
    }

    public void setBackpackFluid(String fluidName) {
        this.entityData.set(BACKPACK_FLUID, (Object)fluidName);
    }

    public MaidSchedule getSchedule() {
        return (MaidSchedule)((Object)this.entityData.get(SCHEDULE_MODE));
    }

    public Activity getScheduleDetail() {
        MaidSchedule schedule = this.getSchedule();
        int time = (int)(this.level.getDayTime() % 24000L);
        switch (schedule) {
            case ALL: {
                return Activity.WORK;
            }
            case NIGHT: {
                return ((Schedule)InitEntities.MAID_NIGHT_SHIFT_SCHEDULES.get()).getActivityAt(time);
            }
        }
        return ((Schedule)InitEntities.MAID_DAY_SHIFT_SCHEDULES.get()).getActivityAt(time);
    }

    public SchedulePos getSchedulePos() {
        return this.schedulePos;
    }

    public void setBackpackShowItem(ItemStack stack) {
        this.entityData.set(BACKPACK_ITEM_SHOW, (Object)stack);
    }

    @Override
    public ItemStack getBackpackShowItem() {
        return (ItemStack)this.entityData.get(BACKPACK_ITEM_SHOW);
    }

    public void setMaidBackpackType(IMaidBackpack backpack) {
        if (backpack == this.backpack) {
            return;
        }
        this.backpack = backpack;
        this.backpackData = this.backpack.hasBackpackData() ? this.backpack.getBackpackData(this) : null;
        this.entityData.set(BACKPACK_TYPE, (Object)backpack.getId().toString());
    }

    @Override
    public IMaidBackpack getMaidBackpackType() {
        ResourceLocation id = new ResourceLocation((String)this.entityData.get(BACKPACK_TYPE));
        return BackpackManager.findBackpack(id).orElse(BackpackManager.getEmptyBackpack());
    }

    public IBackpackData getBackpackData() {
        return this.backpackData;
    }

    public void setSchedule(MaidSchedule schedule) {
        this.entityData.set(SCHEDULE_MODE, (Object)schedule);
        if (this.level instanceof ServerLevel) {
            this.refreshBrain((ServerLevel)this.level);
        }
    }

    public ItemStackHandler getMaidInv() {
        return this.maidInv;
    }

    public CombinedInvWrapper getAvailableInv(boolean handsFirst) {
        int maxContainerIndex = this.getMaidBackpackType().getAvailableMaxContainerIndex();
        RangedWrapper combinedInvWrapper = new RangedWrapper((IItemHandlerModifiable)this.maidInv, 0, maxContainerIndex);
        return handsFirst ? new MaidInvWrapper(this, new IItemHandlerModifiable[]{this.handsInvWrapper, combinedInvWrapper}) : new MaidInvWrapper(this, new IItemHandlerModifiable[]{combinedInvWrapper, this.handsInvWrapper});
    }

    public CombinedInvWrapper getAvailableBackpackInv() {
        int maxContainerIndex = this.getMaidBackpackType().getAvailableMaxContainerIndex();
        RangedWrapper rangedWrapper = new RangedWrapper((IItemHandlerModifiable)this.maidInv, 0, maxContainerIndex);
        return new MaidInvWrapper(this, new IItemHandlerModifiable[]{rangedWrapper});
    }

    public EntityHandsInvWrapper getHandsInvWrapper() {
        return this.handsInvWrapper;
    }

    public BaubleItemHandler getMaidBauble() {
        return this.maidBauble;
    }

    public ItemStackHandler getHideInv() {
        return this.hideInv;
    }

    public ItemStackHandler getTaskInv() {
        return this.taskInv;
    }

    public boolean getIsInvulnerable() {
        return (Boolean)this.entityData.get(DATA_INVULNERABLE);
    }

    public void setEntityInvulnerable(boolean isInvulnerable) {
        super.setInvulnerable(isInvulnerable);
        this.entityData.set(DATA_INVULNERABLE, (Object)isInvulnerable);
    }

    @Override
    public IMaidTask getTask() {
        ResourceLocation uid = new ResourceLocation((String)this.entityData.get(DATA_TASK));
        return TaskManager.findTask(uid).orElse(TaskManager.getIdleTask());
    }

    public void setTask(IMaidTask task) {
        if (task == this.task) {
            return;
        }
        this.task = task;
        this.entityData.set(DATA_TASK, (Object)task.getUid().toString());
        if (this.level instanceof ServerLevel) {
            this.refreshBrain((ServerLevel)this.level);
        }
    }

    public void setInSittingPose(boolean inSittingPose) {
        super.setInSittingPose(inSittingPose);
        this.setOrderedToSit(inSittingPose);
    }

    public MaidGameRecordManager getGameRecordManager() {
        return this.gameRecordManager;
    }

    private CompoundTag getSyncTaskData() {
        return (CompoundTag)this.entityData.get(TASK_DATA_SYNC);
    }

    private void setSyncTaskData(CompoundTag compoundTag) {
        this.entityData.set(TASK_DATA_SYNC, (Object)compoundTag, true);
    }

    public float getLuck() {
        return (float)this.getAttributeValue(Attributes.LUCK);
    }

    public MaidKillRecordManager getKillRecordManager() {
        return this.killRecordManager;
    }

    @Override
    public boolean hasFishingHook() {
        return this.fishing != null;
    }

    public boolean isStructureSpawn() {
        return this.structureSpawn;
    }

    public List<SendEffectMessage.EffectData> getEffects() {
        return this.effects;
    }

    public void setEffects(List<SendEffectMessage.EffectData> effects) {
        this.effects = effects;
    }

    public boolean canDestroyBlock(BlockPos pos) {
        BlockState state = this.level.getBlockState(pos);
        return state.getBlock().canEntityDestroy(state, (BlockGetter)this.level, pos, (Entity)this) && ForgeEventFactory.onEntityDestroyBlock((LivingEntity)this, (BlockPos)pos, (BlockState)state);
    }

    public boolean canPlaceBlock(BlockPos pos) {
        BlockState oldState = this.level.getBlockState(pos);
        return oldState.canBeReplaced();
    }

    public boolean destroyBlock(BlockPos pos) {
        return this.destroyBlock(pos, true);
    }

    public boolean destroyBlock(BlockPos pos, boolean dropBlock) {
        return this.canDestroyBlock(pos) && this.destroyBlock(this.level, pos, dropBlock, (Entity)this);
    }

    public boolean destroyBlock(Level level, BlockPos blockPos, boolean dropBlock, @Nullable Entity entity) {
        boolean setResult;
        BlockState blockState = level.getBlockState(blockPos);
        if (blockState.isAir()) {
            return false;
        }
        FluidState fluidState = level.getFluidState(blockPos);
        if (!(blockState.getBlock() instanceof BaseFireBlock)) {
            level.levelEvent(2001, blockPos, Block.getId((BlockState)blockState));
        }
        if (dropBlock) {
            BlockEntity blockEntity = blockState.hasBlockEntity() ? level.getBlockEntity(blockPos) : null;
            this.dropResourcesToMaidInv(blockState, level, blockPos, blockEntity, this, ItemStack.EMPTY);
        }
        if (setResult = level.setBlock(blockPos, fluidState.createLegacyBlock(), 3)) {
            level.gameEvent(GameEvent.BLOCK_DESTROY, blockPos, GameEvent.Context.of((Entity)entity, (BlockState)blockState));
        }
        return setResult;
    }

    public void dropResourcesToMaidInv(BlockState state, Level level, BlockPos pos, @Nullable BlockEntity blockEntity, EntityMaid maid, ItemStack tool) {
        if (level instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)level;
            CombinedInvWrapper availableInv = this.getAvailableInv(false);
            Block.getDrops((BlockState)state, (ServerLevel)serverLevel, (BlockPos)pos, (BlockEntity)blockEntity, (Entity)maid, (ItemStack)tool).forEach(stack -> {
                ItemStack remindItemStack = ItemHandlerHelper.insertItemStacked((IItemHandler)availableInv, (ItemStack)stack, (boolean)false);
                if (!remindItemStack.isEmpty()) {
                    Block.popResource((Level)level, (BlockPos)pos, (ItemStack)remindItemStack);
                }
            });
            state.spawnAfterBreak(serverLevel, pos, tool, true);
        }
    }

    public boolean placeItemBlock(InteractionHand hand, BlockPos placePos, Direction direction, ItemStack stack) {
        if (stack.getItem() instanceof BlockItem) {
            return ((BlockItem)stack.getItem()).place(new BlockPlaceContext(this.level, null, hand, stack, this.getBlockRayTraceResult(placePos, direction))).consumesAction();
        }
        return false;
    }

    public boolean placeItemBlock(BlockPos placePos, Direction direction, ItemStack stack) {
        return this.placeItemBlock(InteractionHand.MAIN_HAND, placePos, direction, stack);
    }

    public boolean placeItemBlock(BlockPos placePos, ItemStack stack) {
        return this.placeItemBlock(placePos, Direction.UP, stack);
    }

    private BlockHitResult getBlockRayTraceResult(BlockPos pos, Direction direction) {
        return new BlockHitResult(new Vec3((double)pos.getX() + 0.5 + (double)direction.getStepX() * 0.5, (double)pos.getY() + 0.5 + (double)direction.getStepY() * 0.5, (double)pos.getZ() + 0.5 + (double)direction.getStepZ() * 0.5), direction, pos, false);
    }

    public FavorabilityManager getFavorabilityManager() {
        return this.favorabilityManager;
    }

    public Ingredient getTamedItem() {
        Ingredient configIngredient = EntityMaid.getConfigIngredient((String)MaidConfig.MAID_TAMED_ITEM.get(), Items.CAKE);
        Ingredient tagIngredient = Ingredient.of(TagItem.MAID_TAMED_ITEM);
        return Ingredient.merge((Collection)Lists.newArrayList((Object[])new Ingredient[]{configIngredient, tagIngredient}));
    }

    public Ingredient getTemptationItem() {
        return EntityMaid.getConfigIngredient((String)MaidConfig.MAID_TEMPTATION_ITEM.get(), Items.CAKE);
    }

    public static Ingredient getNtrItem() {
        return Ingredient.of((ItemLike[])new ItemLike[]{(ItemLike)InitItems.OWNER_CONVERSION_TOOL.get()});
    }

    private static Ingredient getConfigIngredient(String config, Item defaultItem) {
        if (config.startsWith("#")) {
            ITagManager tags = ForgeRegistries.ITEMS.tags();
            if (tags != null) {
                ResourceLocation key = new ResourceLocation(config.substring(1));
                TagKey tagKey = TagKey.create((ResourceKey)ForgeRegistries.ITEMS.getRegistryKey(), (ResourceLocation)key);
                if (tags.isKnownTagName(tagKey)) {
                    return Ingredient.of((TagKey)tagKey);
                }
            }
        } else {
            ResourceLocation key = new ResourceLocation(config);
            if (ForgeRegistries.ITEMS.containsKey(key)) {
                return Ingredient.of((ItemLike[])new ItemLike[]{(ItemLike)ForgeRegistries.ITEMS.getValue(key)});
            }
        }
        return Ingredient.of((ItemLike[])new ItemLike[]{defaultItem});
    }

    @Override
    public EntityMaid asStrictMaid() {
        return this;
    }

    @Override
    public Mob asEntity() {
        return this;
    }

    @Override
    public ItemStack[] getHandItemsForAnimation() {
        return this.handItemsForAnimation;
    }

    public Vec3 handleOnClimbable(Vec3 deltaMovement) {
        Vec3 oriDelta = super.handleOnClimbable(deltaMovement);
        if (this.isCanClimb()) {
            Vec3 vec3 = this.position();
            if (vec3.x() % 1.0 != 0.5 || vec3.z() % 1.0 != 0.5) {
                BlockPos.MutableBlockPos currentPosition = this.blockPosition().mutable();
                Vec3 centerPos = Vec3.atBottomCenterOf((Vec3i)currentPosition);
                this.moveTo(centerPos.x, vec3.y(), centerPos.z);
            }
            oriDelta = new Vec3(0.0, oriDelta.y, 0.0);
        }
        return oriDelta;
    }

    @Override
    public boolean onClimbable() {
        Optional ladderPos;
        boolean result = false;
        Path path = this.navigation.getPath();
        if (path != null && !path.isDone()) {
            for (int i = Math.max(0, path.getNextNodeIndex() - 3); i < Math.min(path.getNodeCount(), path.getNextNodeIndex() + 3) - 1; ++i) {
                BlockPos pos1 = path.getNodePos(i);
                BlockPos pos2 = path.getNodePos(i + 1);
                if (pos1.getX() != pos2.getX() || pos1.getZ() != pos2.getZ()) continue;
                result = true;
                break;
            }
        }
        if (result && !(result = super.onClimbable()) && !this.isSpectator() && (ladderPos = ForgeHooks.isLivingOnLadder((BlockState)this.level.getBlockState(this.blockPosition().below()), (Level)this.level(), (BlockPos)this.blockPosition().below(), (LivingEntity)this)).isPresent()) {
            result = true;
        }
        if (result) {
            this.climbFallDelayTicks = 30;
            this.getLastClimbablePos().ifPresent(climbablePos -> {
                BlockState blockState = this.level.getBlockState(climbablePos);
                blockState.getOptionalValue((Property)HorizontalDirectionalBlock.FACING).ifPresent(direction -> {
                    int yRot = direction.getOpposite().get2DDataValue() * 90;
                    this.setYRot(yRot);
                    this.setYHeadRot(yRot);
                });
            });
        }
        return result;
    }

    public Vec3 handleRelativeFrictionAndCalculateMovement(Vec3 deltaMovement, float friction) {
        this.moveRelative(this.getFrictionInfluencedSpeed(friction), deltaMovement);
        this.setDeltaMovement(this.handleOnClimbable(this.getDeltaMovement()));
        this.move(MoverType.SELF, this.getDeltaMovement());
        return this.getDeltaMovement();
    }

    public boolean isCanClimb() {
        return this.canClimb;
    }

    public void setCanClimb(boolean canClimb) {
        this.canClimb = canClimb;
    }

    public void setNavigation(PathNavigation navigation) {
        this.navigation = navigation;
    }

    public MaidSwimManager getSwimManager() {
        return this.swimManager;
    }

    public boolean isPushedByFluid() {
        return !this.getSwimManager().wantToSwim();
    }

    public void travel(Vec3 travelVector) {
        if (this.isControlledByLocalInstance() && this.isInWater()) {
            if (this.getSwimManager().wantToSwim()) {
                this.moveRelative(0.01f, travelVector);
                this.move(MoverType.SELF, this.getDeltaMovement());
                this.setDeltaMovement(this.getDeltaMovement().scale(0.9));
            } else if (this.getSwimManager().isReadyToLand() || this.isUnderWater()) {
                super.travel(travelVector.scale(1.2).add(0.0, 0.5, 0.0));
            } else {
                super.travel(travelVector.scale(1.2).add(0.0, 0.05, 0.0));
            }
        } else {
            super.travel(travelVector);
        }
    }

    public EntityDimensions getDimensions(Pose pose) {
        return pose == Pose.SWIMMING ? this.getSwimManager().getSwimmingDimensions() : super.getDimensions(pose);
    }

    public void updateSwimming() {
        this.getSwimManager().updateSwimming();
    }

    public boolean isVisuallySwimming() {
        return this.isSwimming();
    }

    public boolean canUseShield() {
        ItemStack offhandItem = this.getOffhandItem();
        return offhandItem.canPerformAction(ToolActions.SHIELD_BLOCK) && !this.getCooldowns().isOnCooldown(offhandItem.getItem());
    }

    public boolean isBlocking() {
        return this.isUsingItem() && !this.useItem.isEmpty() && this.useItem.canPerformAction(ToolActions.SHIELD_BLOCK);
    }

    protected void blockUsingShield(LivingEntity attacker) {
        super.blockUsingShield(attacker);
        if (attacker.getMainHandItem().canDisableShield(this.useItem, (LivingEntity)this, attacker)) {
            this.getCooldowns().addCooldown(this.getUseItem().getItem(), 100);
            this.stopUsingItem();
            this.level.broadcastEntityEvent((Entity)this, (byte)30);
        }
    }

    protected void hurtCurrentlyUsedShield(float damage) {
        if (this.useItem.canPerformAction(ToolActions.SHIELD_BLOCK) && damage >= 3.0f) {
            int damageAmount = 1 + Mth.floor((float)damage);
            InteractionHand interactionhand = this.getUsedItemHand();
            this.useItem.hurtAndBreak(damageAmount, (LivingEntity)this, maid -> {
                maid.broadcastBreakEvent(interactionhand);
                maid.stopUsingItem();
            });
            if (this.useItem.isEmpty()) {
                if (interactionhand == InteractionHand.MAIN_HAND) {
                    this.setItemSlot(EquipmentSlot.MAINHAND, ItemStack.EMPTY);
                } else {
                    this.setItemSlot(EquipmentSlot.OFFHAND, ItemStack.EMPTY);
                }
                this.useItem = ItemStack.EMPTY;
                this.playSound(SoundEvents.SHIELD_BREAK, 0.8f, 0.8f + this.level.random.nextFloat() * 0.4f);
            } else {
                this.playSound(SoundEvents.SHIELD_BLOCK, 1.0f, 1.0f);
            }
        }
    }

    public ItemCooldowns getCooldowns() {
        return this.cooldowns;
    }

    public MaidAIChatManager getAiChatManager() {
        return this.aiChatManager;
    }

    public MaidNavigationManager getNavigationManager() {
        return this.navigationManager;
    }

    @Nullable
    public LivingEntity getOwner() {
        UUID uuid = this.getOwnerUUID();
        if (uuid == null) {
            return null;
        }
        MinecraftServer server = this.level().getServer();
        if (server == null) {
            return this.level().getPlayerByUUID(uuid);
        }
        return server.getPlayerList().getPlayer(uuid);
    }

    public boolean teleportToOwner(LivingEntity owner) {
        BlockPos blockPos = owner.blockPosition();
        for (int i = 0; i < 10; ++i) {
            int x = this.randomIntInclusive(this.getRandom(), -3, 3);
            int y = this.randomIntInclusive(this.getRandom(), -1, 1);
            int z = this.randomIntInclusive(this.getRandom(), -3, 3);
            if (!this.maybeTeleportTo(owner, blockPos.getX() + x, blockPos.getY() + y, blockPos.getZ() + z)) continue;
            return true;
        }
        return false;
    }

    private boolean maybeTeleportTo(LivingEntity owner, int x, int y, int z) {
        if (this.teleportTooClosed(owner, x, z)) {
            return false;
        }
        if (!this.canTeleportTo(new BlockPos(x, y, z))) {
            return false;
        }
        this.moveTo((double)x + 0.5, y, (double)z + 0.5, this.getYRot(), this.getXRot());
        this.getNavigation().stop();
        this.getBrain().eraseMemory(MemoryModuleType.WALK_TARGET);
        this.getBrain().eraseMemory(MemoryModuleType.LOOK_TARGET);
        this.getBrain().eraseMemory(MemoryModuleType.ATTACK_TARGET);
        this.getBrain().eraseMemory(MemoryModuleType.PATH);
        return true;
    }

    private boolean teleportTooClosed(LivingEntity owner, int x, int z) {
        return Math.abs((double)x - owner.getX()) < 2.0 && Math.abs((double)z - owner.getZ()) < 2.0;
    }

    private boolean canTeleportTo(BlockPos pos) {
        BlockState blockState = this.level().getBlockState(pos.below());
        if (blockState.is(TagBlock.MAID_AVOID_BLOCK)) {
            return false;
        }
        BlockPathTypes pathNodeType = WalkNodeEvaluator.getBlockPathTypeStatic((BlockGetter)this.level(), (BlockPos.MutableBlockPos)pos.mutable());
        if (pathNodeType == BlockPathTypes.WALKABLE || pathNodeType == BlockPathTypes.WATER) {
            BlockPos blockPos = pos.subtract((Vec3i)this.blockPosition());
            return this.level().noCollision((Entity)this, this.getBoundingBox().move(blockPos));
        }
        return false;
    }

    private int randomIntInclusive(RandomSource random, int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    public ChatBubbleManager getChatBubbleManager() {
        return this.chatBubbleManager;
    }

    public boolean isAiming() {
        return (Boolean)this.entityData.get(DATA_IS_AIMING);
    }

    public void setAiming(boolean aiming) {
        this.entityData.set(DATA_IS_AIMING, (Object)aiming);
    }

    public void spawnItemParticles(ItemStack stack, int amount) {
        for (int i = 0; i < amount; ++i) {
            Vec3 speed = new Vec3(((double)this.random.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
            speed = speed.xRot(-this.getXRot() * ((float)Math.PI / 180));
            speed = speed.yRot(-this.getYRot() * ((float)Math.PI / 180));
            double yOffset = (double)(-this.random.nextFloat()) * 0.6 - 0.3;
            Vec3 pos = new Vec3(((double)this.random.nextFloat() - 0.5) * 0.3, yOffset, 0.6);
            pos = pos.xRot(-this.getXRot() * ((float)Math.PI / 180));
            pos = pos.yRot(-this.getYRot() * ((float)Math.PI / 180));
            pos = pos.add(this.getX(), this.getEyeY(), this.getZ());
            ItemParticleOption option = new ItemParticleOption(ParticleTypes.ITEM, stack);
            Level level = this.level;
            if (level instanceof ServerLevel) {
                ServerLevel serverLevel = (ServerLevel)level;
                serverLevel.sendParticles((ParticleOptions)option, pos.x, pos.y, pos.z, 1, speed.x, speed.y + 0.05, speed.z, 0.0);
                continue;
            }
            this.level.addParticle((ParticleOptions)option, pos.x, pos.y, pos.z, speed.x, speed.y + 0.05, speed.z);
        }
    }

    public int hashCode() {
        return super.hashCode();
    }

    public boolean equals(Object pObject) {
        return super.equals(pObject);
    }
}

