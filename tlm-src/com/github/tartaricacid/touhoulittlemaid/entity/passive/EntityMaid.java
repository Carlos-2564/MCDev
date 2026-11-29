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
    public static final EntityType<EntityMaid> TYPE = EntityType.Builder.m_20704_(EntityMaid::new, (MobCategory)MobCategory.CREATURE).m_20699_(0.6f, 1.5f).m_20702_(10).m_20712_("maid");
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
    private static final EntityDataAccessor<Boolean> DATA_IS_YSM_MODEL = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    private static final EntityDataAccessor<String> DATA_YSM_MODEL_ID = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135030_);
    private static final EntityDataAccessor<String> DATA_YSM_MODEL_TEXTURE = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135030_);
    private static final EntityDataAccessor<Component> DATA_YSM_MODEL_NAME = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135031_);
    private static final EntityDataAccessor<String> DATA_MODEL_ID = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135030_);
    private static final EntityDataAccessor<String> DATA_SOUND_PACK_ID = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135030_);
    private static final EntityDataAccessor<String> DATA_TASK = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135030_);
    private static final EntityDataAccessor<Boolean> DATA_BEGGING = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    private static final EntityDataAccessor<Boolean> DATA_INVULNERABLE = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    private static final EntityDataAccessor<Integer> DATA_HUNGER = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135028_);
    private static final EntityDataAccessor<Integer> DATA_FAVORABILITY = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135028_);
    private static final EntityDataAccessor<Integer> DATA_EXPERIENCE = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135028_);
    private static final EntityDataAccessor<Boolean> DATA_STRUCK_BY_LIGHTNING = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    private static final EntityDataAccessor<Boolean> DATA_IS_CHARGING_CROSSBOW = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    private static final EntityDataAccessor<Boolean> DATA_ARM_RISE = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    private static final EntityDataAccessor<MaidSchedule> SCHEDULE_MODE = SynchedEntityData.m_135353_(EntityMaid.class, MaidSchedule.DATA);
    private static final EntityDataAccessor<BlockPos> RESTRICT_CENTER = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135038_);
    private static final EntityDataAccessor<Float> RESTRICT_RADIUS = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135029_);
    private static final EntityDataAccessor<ChatBubbleDataCollection> CHAT_BUBBLE = SynchedEntityData.m_135353_(EntityMaid.class, ChatBubbleRegister.INSTANCE);
    private static final EntityDataAccessor<String> BACKPACK_TYPE = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135030_);
    private static final EntityDataAccessor<ItemStack> BACKPACK_ITEM_SHOW = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135033_);
    private static final EntityDataAccessor<String> BACKPACK_FLUID = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135030_);
    private static final EntityDataAccessor<Boolean> DATA_IS_AIMING = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    static final EntityDataAccessor<CompoundTag> GAME_SKILL = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135042_);
    static final EntityDataAccessor<Byte> GAME_STATUE = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135027_);
    static final EntityDataAccessor<Boolean> DATA_PICKUP = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    static final EntityDataAccessor<Boolean> DATA_HOME_MODE = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    static final EntityDataAccessor<Boolean> DATA_RIDEABLE = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    static final EntityDataAccessor<Boolean> BACKPACK_SHOW = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    static final EntityDataAccessor<Boolean> BACK_ITEM_SHOW = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    static final EntityDataAccessor<Boolean> CHATBUBBLE_SHOW = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    static final EntityDataAccessor<Float> SOUND_FREQ = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135029_);
    static final EntityDataAccessor<Integer> PICKUP_TYPE = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135028_);
    static final EntityDataAccessor<Boolean> OPEN_DOOR = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    static final EntityDataAccessor<Boolean> OPEN_FENCE_GATE = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    static final EntityDataAccessor<Boolean> ACTIVE_CLIMBING = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135035_);
    private static final EntityDataAccessor<CompoundTag> TASK_DATA_SYNC = SynchedEntityData.m_135353_(EntityMaid.class, (EntityDataSerializer)EntityDataSerializers.f_135042_);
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
    public final ItemStack[] handItemsForAnimation = new ItemStack[]{ItemStack.f_41583_, ItemStack.f_41583_};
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
    private MaidConfigManager configManager = new MaidConfigManager(this.f_19804_);
    private MaidGameRecordManager gameRecordManager = new MaidGameRecordManager(this);
    private boolean structureSpawn = false;
    private boolean canClimb = false;
    private boolean alreadyDropped = false;
    private int climbFallDelayTicks = 0;

    protected EntityMaid(EntityType<EntityMaid> type, Level world) {
        super(type, world);
        this.favorabilityManager = new FavorabilityManager(this);
        this.aiChatManager = new MaidAIChatManager(this);
        ResourceKey dimension = Objects.requireNonNullElse(world.m_46472_(), Level.f_46428_);
        this.schedulePos = new SchedulePos(BlockPos.f_121853_, dimension.m_135782_());
        this.f_21342_ = new MaidMoveControl(this);
        this.swimManager = new MaidSwimManager(this);
        this.navigationManager = new MaidNavigationManager(this);
        this.cooldowns = new ItemCooldowns();
        this.m_21530_();
    }

    public EntityMaid(Level worldIn) {
        this(TYPE, worldIn);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return LivingEntity.m_21183_().m_22268_(Attributes.f_22277_, 64.0).m_22266_(Attributes.f_22282_).m_22266_(Attributes.f_22281_).m_22266_(Attributes.f_22286_).m_22266_(Attributes.f_22283_).m_22268_((Attribute)ForgeMod.ENTITY_REACH.get(), 2.0).m_22266_((Attribute)InitAttribute.MAID_USE_ITEM_SPEED.get()).m_22266_((Attribute)InitAttribute.MAID_CROSSBOW_ATTACK_SPEED.get()).m_22266_((Attribute)InitAttribute.MAID_GUN_ATTACK_SPEED.get()).m_22266_((Attribute)InitAttribute.MAID_SHOOT_COOLDOWN.get()).m_22266_((Attribute)InitAttribute.MAID_TRIDENT_COOLDOWN.get()).m_22266_((Attribute)InitAttribute.MAID_PICKUP_RANGE.get()).m_22266_((Attribute)InitAttribute.MAID_PASSIVE_USE_SHIELD_TICK.get()).m_22266_((Attribute)InitAttribute.MAID_HUNGER.get());
    }

    public static boolean canInsertItem(ItemStack stack) {
        ResourceLocation key = ForgeRegistries.ITEMS.getKey((Object)stack.m_41720_());
        if (key != null && ((List)MaidConfig.MAID_BACKPACK_BLACKLIST.get()).contains(key.toString())) {
            return false;
        }
        return stack.m_41720_().m_142095_();
    }

    public static EntityDataAccessor<ChatBubbleDataCollection> getChatBubbleKey() {
        return CHAT_BUBBLE;
    }

    protected void m_8097_() {
        super.m_8097_();
        this.f_19804_.m_135372_(DATA_IS_YSM_MODEL, (Object)false);
        this.f_19804_.m_135372_(DATA_YSM_MODEL_ID, (Object)"");
        this.f_19804_.m_135372_(DATA_YSM_MODEL_TEXTURE, (Object)"");
        this.f_19804_.m_135372_(DATA_YSM_MODEL_NAME, (Object)Component.m_237119_());
        this.f_19804_.m_135372_(DATA_MODEL_ID, (Object)DEFAULT_MODEL_ID);
        this.f_19804_.m_135372_(DATA_SOUND_PACK_ID, (Object)DefaultMaidSoundPack.getInitSoundPackId());
        this.f_19804_.m_135372_(DATA_TASK, (Object)TaskIdle.UID.toString());
        this.f_19804_.m_135372_(DATA_BEGGING, (Object)false);
        this.f_19804_.m_135372_(DATA_INVULNERABLE, (Object)false);
        this.f_19804_.m_135372_(DATA_HUNGER, (Object)0);
        this.f_19804_.m_135372_(DATA_FAVORABILITY, (Object)0);
        this.f_19804_.m_135372_(DATA_EXPERIENCE, (Object)0);
        this.f_19804_.m_135372_(DATA_STRUCK_BY_LIGHTNING, (Object)false);
        this.f_19804_.m_135372_(DATA_IS_CHARGING_CROSSBOW, (Object)false);
        this.f_19804_.m_135372_(DATA_ARM_RISE, (Object)false);
        this.f_19804_.m_135372_(SCHEDULE_MODE, (Object)MaidSchedule.DAY);
        this.f_19804_.m_135372_(RESTRICT_CENTER, (Object)BlockPos.f_121853_);
        this.f_19804_.m_135372_(RESTRICT_RADIUS, (Object)Float.valueOf(((Integer)MaidConfig.MAID_NON_HOME_RANGE.get()).floatValue()));
        this.f_19804_.m_135372_(CHAT_BUBBLE, (Object)ChatBubbleDataCollection.getEmptyCollection());
        this.f_19804_.m_135372_(BACKPACK_TYPE, (Object)EmptyBackpack.ID.toString());
        this.f_19804_.m_135372_(BACKPACK_ITEM_SHOW, (Object)ItemStack.f_41583_);
        this.f_19804_.m_135372_(BACKPACK_FLUID, (Object)"");
        this.f_19804_.m_135372_(TASK_DATA_SYNC, (Object)new CompoundTag());
        this.f_19804_.m_135372_(DATA_IS_AIMING, (Object)false);
        if (this.configManager == null) {
            this.configManager = new MaidConfigManager(this.f_19804_);
        }
        this.configManager.defineSynchedData();
        if (this.gameRecordManager == null) {
            this.gameRecordManager = new MaidGameRecordManager(this);
        }
        this.gameRecordManager.defineSynchedData();
    }

    public void m_7350_(EntityDataAccessor<?> key) {
        super.m_7350_(key);
        if (this.f_19853_.f_46443_ && TASK_DATA_SYNC.equals(key)) {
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

    protected PathNavigation m_6037_(Level levelIn) {
        return new MaidPathNavigation((Mob)this, levelIn);
    }

    public Brain<EntityMaid> m_6274_() {
        return super.m_6274_();
    }

    protected Brain.Provider<EntityMaid> m_5490_() {
        return Brain.m_21923_(MaidBrain.getMemoryTypes(), MaidBrain.getSensorTypes());
    }

    protected Brain<?> m_8075_(Dynamic<?> dynamicIn) {
        Brain brain = this.m_5490_().m_22073_(dynamicIn);
        MaidBrain.registerBrainGoals((Brain<EntityMaid>)brain, this);
        return brain;
    }

    public void refreshBrain(ServerLevel serverWorldIn) {
        Brain<EntityMaid> brain = this.m_6274_();
        brain.m_21933_(serverWorldIn, (LivingEntity)this);
        this.f_20939_ = brain.m_21973_();
        MaidBrain.registerBrainGoals(this.m_6274_(), this);
    }

    protected void m_8024_() {
        long timeRecord = Util.m_137569_();
        this.f_19853_.m_46473_().m_6180_("maidBrain");
        if (!this.guiOpening) {
            this.m_6274_().m_21865_((ServerLevel)this.f_19853_, (LivingEntity)this);
        }
        this.f_19853_.m_46473_().m_7238_();
        timeRecord = Util.m_137569_() - timeRecord;
        if (((Boolean)ServerConfig.MAID_AI_TIME_DEBUG.get()).booleanValue() && timeRecord > WARNING_TIME_NANOS) {
            double timeMs = (double)timeRecord / 1000000.0;
            BlockPos blockPos = this.m_20183_();
            String taskId = this.getTask().getUid().toString();
            int searchRange = Math.round(this.m_21535_());
            TouhouLittleMaid.LOGGER.error("Maid's AI taking too long! Time: {} ms, Pos: ({},{},{}), Task ID: {}, Search Range: {}", (Object)timeMs, (Object)blockPos.m_123341_(), (Object)blockPos.m_123342_(), (Object)blockPos.m_123343_(), (Object)taskId, (Object)searchRange);
        }
        super.m_8024_();
    }

    public void m_8119_() {
        Level level;
        if (!MinecraftForge.EVENT_BUS.post((Event)new MaidTickEvent(this))) {
            super.m_8119_();
            this.maidBauble.fireEvent((b, s) -> {
                b.onTick(this, (ItemStack)s);
                return false;
            });
        }
        if (YsmCompat.isInstalled() && this.isYsmModel()) {
            if (this.f_19853_.f_46443_) {
                MinecraftForge.EVENT_BUS.post((Event)new YsmMaidClientTickEvent(this));
            }
            if (!this.f_19853_.f_46443_ && this.rouletteAnimDirty) {
                this.rouletteAnimDirty = false;
                SyncYsmMaidDataMessage message = new SyncYsmMaidDataMessage(this.m_19879_(), this.rouletteAnim, this.rouletteAnimPlaying, this.roamingVars);
                NetworkHandler.sendToTrackingEntity(message, (Entity)this);
            }
        }
        int saveIntervalTick = (Integer)ServerConfig.MAID_BACKUP_INTERVAL_SECONDS.get() * 20;
        int checkTick = Math.abs(this.m_20148_().hashCode()) % saveIntervalTick;
        if (this.f_19853_.m_46467_() % (long)saveIntervalTick == (long)checkTick && (level = this.f_19853_) instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)level;
            MaidBackupsManager.save(serverLevel.m_7654_(), this);
        }
    }

    public void m_6075_() {
        super.m_6075_();
        if (this.backpackDelay > 0) {
            --this.backpackDelay;
        }
        if (this.playerHurtSoundCount > 0) {
            --this.playerHurtSoundCount;
        }
        if (this.climbFallDelayTicks > 0) {
            --this.climbFallDelayTicks;
            this.f_19789_ = 0.0f;
        }
        this.spawnPortalParticle();
        this.randomRestoreHealth();
        this.onMaidSleep();
        this.syncData();
        this.gameRecordManager.tick();
    }

    public void m_6083_() {
        super.m_6083_();
        Entity vehicle = this.m_20202_();
        if (vehicle != null && !vehicle.m_6095_().m_204039_(TagEntity.MAID_VEHICLE_ROTATE_BLOCKLIST)) {
            this.m_5616_(vehicle.m_146908_());
            this.m_5618_(vehicle.m_146908_());
        }
    }

    private void syncData() {
        if (!this.f_19853_.f_46443_ && this.syncTaskDataMaps) {
            this.setSyncTaskData(this.taskDataMaps.getUpdateTag());
            this.syncTaskDataMaps = false;
        }
    }

    private void onMaidSleep() {
        if (this.m_5803_()) {
            this.m_21257_().ifPresent(pos -> this.m_6034_((double)pos.m_123341_() + 0.5, (double)pos.m_123342_() + 0.5625, (double)pos.m_123343_() + 0.5));
            this.m_20256_(Vec3.f_82478_);
            if (!this.m_20067_()) {
                this.m_20225_(true);
            }
        } else if (this.m_20067_()) {
            this.m_20225_(false);
        }
    }

    public void m_8107_() {
        super.m_8107_();
        this.m_21203_();
        this.navigationManager.tick();
        if (!this.f_19853_.f_46443_) {
            this.chatBubbleManager.tick();
            if (this.backpackData != null) {
                this.f_19853_.m_46473_().m_6180_("maidBackpackData");
                this.backpackData.serverTick(this);
                this.f_19853_.m_46473_().m_7238_();
            }
            this.f_19853_.m_46473_().m_6180_("maidFavorability");
            this.favorabilityManager.tick();
            this.f_19853_.m_46473_().m_7238_();
            this.f_19853_.m_46473_().m_6180_("maidSchedulePos");
            this.schedulePos.tick(this);
            this.f_19853_.m_46473_().m_7238_();
            this.f_19853_.m_46473_().m_6180_("maidCooldowns");
            this.cooldowns.m_41518_();
            if (this.passiveUseShieldTick > 0) {
                ItemStack offHandItem = this.m_21120_(InteractionHand.OFF_HAND);
                this.passiveUseShieldTick = offHandItem.canPerformAction(ToolActions.SHIELD_BLOCK) ? --this.passiveUseShieldTick : 1;
                if (this.passiveUseShieldTick == 1 && this.m_6117_() && this.m_7655_() == InteractionHand.OFF_HAND) {
                    this.m_5810_();
                }
            }
            this.f_19853_.m_46473_().m_7238_();
        }
    }

    public InteractionResult m_6071_(Player playerIn, InteractionHand hand) {
        if (playerIn instanceof FakePlayer) {
            return InteractionResult.PASS;
        }
        if (hand == InteractionHand.MAIN_HAND && this.m_21830_((LivingEntity)playerIn)) {
            ItemStack stack = playerIn.m_21205_();
            InteractMaidEvent event = new InteractMaidEvent(playerIn, this, stack);
            if (MinecraftForge.EVENT_BUS.post((Event)event) || stack.m_41647_(playerIn, (LivingEntity)this, hand).m_19077_() || this.openMaidGui(playerIn)) {
                return InteractionResult.SUCCESS;
            }
        } else {
            return this.tameMaid(playerIn.m_21120_(hand), playerIn);
        }
        return InteractionResult.PASS;
    }

    private InteractionResult tameMaid(ItemStack stack, Player player) {
        return player.getCapability(MaidNumCapabilityProvider.MAID_NUM_CAP).map(cap -> {
            if (cap.canAdd() || player.m_7500_()) {
                boolean isNormal = !this.m_21824_() && this.getTamedItem().test(stack);
                boolean isNtr = EntityMaid.getNtrItem().test(stack);
                if (isNormal || isNtr) {
                    if (!player.m_7500_()) {
                        stack.m_41774_(1);
                        cap.add();
                    }
                    this.m_21828_(player);
                    this.f_21344_.m_26573_();
                    this.m_6710_(null);
                    this.f_20939_.m_21936_(MemoryModuleType.f_26372_);
                    this.f_19853_.m_7605_((Entity)this, (byte)7);
                    this.m_5496_((SoundEvent)InitSounds.MAID_TAMED.get(), 1.0f, 1.0f);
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
                MutableComponent msg = Component.m_237110_((String)"message.touhou_little_maid.owner_maid_num.can_not_add", (Object[])new Object[]{cap.get(), cap.getMaxNum()});
                player.m_213846_((Component)msg);
            }
            return InteractionResult.PASS;
        }).orElse(InteractionResult.PASS);
    }

    protected void m_6138_() {
        AttributeInstance attribute;
        AABB pickupBox;
        List entityList;
        super.m_6138_();
        if (this.isPickup() && this.m_21824_() && !(entityList = this.f_19853_.m_6249_((Entity)this, pickupBox = (attribute = this.m_21051_((Attribute)InitAttribute.MAID_PICKUP_RANGE.get())) != null ? this.m_20191_().m_82400_(attribute.m_22135_()) : this.m_20191_().m_82400_(0.5), this::canPickup)).isEmpty() && this.m_6084_()) {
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
        if (!this.f_19853_.f_46443_ && entityItem.m_6084_() && !entityItem.m_32063_()) {
            ItemStack itemstack = entityItem.m_32055_();
            if (!EntityMaid.canInsertItem(itemstack)) {
                return false;
            }
            int count = itemstack.m_41613_();
            if (count == (itemstack = ItemHandlerHelper.insertItemStacked((IItemHandler)this.getAvailableInv(false), (ItemStack)itemstack, (boolean)simulate)).m_41613_()) {
                return false;
            }
            if (!simulate) {
                this.m_7938_((Entity)entityItem, count - itemstack.m_41613_());
                this.tryPlayMaidPickupSound();
                ItemStack copy = new ItemStack((ItemLike)itemstack.m_41720_(), count - itemstack.m_41613_());
                if (itemstack.m_41619_()) {
                    entityItem.m_146870_();
                } else {
                    entityItem.m_32045_(itemstack);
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
        if (!this.f_19853_.f_46443_ && entityXPOrb.m_6084_() && entityXPOrb.f_19797_ > 2) {
            this.m_7938_((Entity)entityXPOrb, 1);
            this.tryPlayMaidPickupSound();
            CombinedInvWrapper allItems = new CombinedInvWrapper(new IItemHandlerModifiable[]{this.armorInvWrapper, this.handsInvWrapper, this.maidBauble});
            ItemStack itemstack = this.getRandomItemWithMendingEnchantments((IItemHandler)allItems);
            if (!itemstack.m_41619_() && itemstack.m_41768_()) {
                int i = Math.min((int)((float)entityXPOrb.f_20770_ * itemstack.getXpRepairRatio()), itemstack.m_41773_());
                entityXPOrb.f_20770_ -= i / 2;
                itemstack.m_41721_(itemstack.m_41773_() - i);
            }
            if (entityXPOrb.f_20770_ > 0) {
                this.setExperience(this.getExperience() + entityXPOrb.f_20770_);
            }
            entityXPOrb.m_146870_();
        }
    }

    public void pickupPowerPoint(EntityPowerPoint powerPoint) {
        MaidPickupEvent.PowerPointResult event = new MaidPickupEvent.PowerPointResult(this, powerPoint, false);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return;
        }
        if (!this.f_19853_.f_46443_ && powerPoint.m_6084_() && powerPoint.throwTime == 0) {
            powerPoint.take((Entity)this, 1);
            this.tryPlayMaidPickupSound();
            LazyOptional allItems = this.getCapability(ForgeCapabilities.ITEM_HANDLER, null);
            ItemStack itemstack = this.getRandomItemWithMendingEnchantments(allItems);
            int xpValue = EntityPowerPoint.transPowerValueToXpValue(powerPoint.getValue());
            if (!itemstack.m_41619_() && itemstack.m_41768_()) {
                int i = Math.min((int)((float)xpValue * itemstack.getXpRepairRatio()), itemstack.m_41773_());
                xpValue -= i / 2;
                itemstack.m_41721_(itemstack.m_41773_() - i);
            }
            if (xpValue > 0) {
                this.setExperience(this.getExperience() + xpValue);
            }
            powerPoint.m_146870_();
        }
    }

    private ItemStack getRandomItemWithMendingEnchantments(LazyOptional<IItemHandler> cap) {
        return cap.map(this::getRandomItemWithMendingEnchantments).orElse(ItemStack.f_41583_);
    }

    private ItemStack getRandomItemWithMendingEnchantments(IItemHandler handler) {
        ArrayList stacks = Lists.newArrayList();
        for (int i = 0; i < handler.getSlots(); ++i) {
            ItemStack stackInSlot = handler.getStackInSlot(i);
            if (stackInSlot.m_41619_() || stackInSlot.getEnchantmentLevel(Enchantments.f_44962_) <= 0 || !stackInSlot.m_41768_() || stackInSlot.m_204117_(TagItem.MAID_MENDING_BLOCKLIST_ITEM)) continue;
            stacks.add(stackInSlot);
        }
        return stacks.isEmpty() ? ItemStack.f_41583_ : (ItemStack)stacks.get(this.m_217043_().m_188503_(stacks.size()));
    }

    public boolean pickupArrow(AbstractArrow arrow, boolean simulate) {
        MaidPickupEvent.ArrowResult event = new MaidPickupEvent.ArrowResult(this, arrow, simulate);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return event.isCanPickup();
        }
        if (!this.f_19853_.f_46443_ && arrow.m_6084_() && arrow.f_36706_ <= 0) {
            if (arrow.f_36705_ != AbstractArrow.Pickup.ALLOWED) {
                return false;
            }
            ItemStack stack = this.getArrowFromEntity(arrow);
            if (stack.m_41619_()) {
                return false;
            }
            if (!ItemHandlerHelper.insertItemStacked((IItemHandler)this.getAvailableInv(false), (ItemStack)stack, (boolean)simulate).m_41619_()) {
                return false;
            }
            if (!simulate) {
                this.m_7938_((Entity)arrow, 1);
                this.tryPlayMaidPickupSound();
                arrow.m_146870_();
            }
            return true;
        }
        return false;
    }

    public void tryPlayMaidPickupSound() {
        if (!MinecraftForge.EVENT_BUS.post((Event)new MaidPlaySoundEvent(this))) {
            --this.pickupSoundCount;
            if (this.pickupSoundCount == 0) {
                this.m_5496_((SoundEvent)InitSounds.MAID_ITEM_GET.get(), 1.0f, 1.0f);
                this.pickupSoundCount = 5;
            }
        }
    }

    private ItemStack getArrowFromEntity(AbstractArrow entity) {
        ArrowAccessor mixinArrow;
        if (entity instanceof ArrowAccessor && ((mixinArrow = (ArrowAccessor)entity).tlmInGround() || entity.m_36797_())) {
            return mixinArrow.getTlmPickupItem();
        }
        return ItemStack.f_41583_;
    }

    public double m_142593_(LivingEntity entity) {
        int attackPlusDistance = this.favorabilityManager.getAttackDistancePlusByPoint(this.getFavorability());
        double attackDistance = this.m_21133_((Attribute)ForgeMod.ENTITY_REACH.get()) + (double)attackPlusDistance;
        return attackDistance * attackDistance;
    }

    public boolean m_7327_(Entity target) {
        IAttackTask attackTask;
        MaidHurtTarget.Pre event = new MaidHurtTarget.Pre(this, target);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return true;
        }
        this.maidBauble.fireEvent((b, s) -> {
            b.onMeleeAttack(this, (ItemStack)s, target);
            return false;
        });
        boolean result = super.m_7327_(target);
        if (result) {
            this.doSweepHurt(target);
            ItemStack mainHandItem = this.m_21205_();
            if (target instanceof LivingEntity) {
                LivingEntity livingEntity = (LivingEntity)target;
                mainHandItem.m_41720_().m_7579_(mainHandItem, livingEntity, (LivingEntity)this);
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
        ItemStack mainhandItem = this.m_21120_(InteractionHand.MAIN_HAND);
        boolean canSweep = mainhandItem.canPerformAction(ToolActions.SWORD_SWEEP);
        float sweepingDamageRatio = EnchantmentHelper.m_44821_((LivingEntity)this);
        if (canSweep && sweepingDamageRatio > 0.0f) {
            float baseDamage = (float)this.m_21133_(Attributes.f_22281_);
            float sweepDamage = 1.0f + sweepingDamageRatio * baseDamage;
            AABB sweepRange = this.getFavorabilityManager().getSweepRange(target, this.getFavorability());
            List hurtEntities = this.f_19853_.m_45976_(LivingEntity.class, sweepRange);
            for (LivingEntity entity : hurtEntities) {
                if (entity == this || entity == target || this.m_7307_((Entity)entity) || !this.m_6779_(entity) || !this.m_6549_(entity.m_6095_())) continue;
                float posX = Mth.m_14031_((float)(this.m_146908_() * ((float)Math.PI / 180)));
                float posY = -Mth.m_14089_((float)(this.m_146908_() * ((float)Math.PI / 180)));
                entity.m_147240_(0.4, (double)posX, (double)posY);
                entity.m_6469_(this.m_269291_().m_269333_((LivingEntity)this), sweepDamage);
            }
            this.f_19853_.m_6263_(null, this.m_20185_(), this.m_20186_(), this.m_20189_(), SoundEvents.f_12317_, this.m_5720_(), 1.0f, 1.0f);
            this.spawnSweepAttackParticle();
        }
    }

    public boolean m_6469_(DamageSource source, float amount) {
        Player player;
        if (MinecraftForge.EVENT_BUS.post((Event)new MaidAttackEvent(this, source, amount))) {
            return false;
        }
        Entity entity = source.m_7639_();
        if (entity instanceof Player && this.m_7307_((Entity)(player = (Player)entity))) {
            amount = Mth.m_14036_((float)(amount / 5.0f), (float)0.0f, (float)2.0f);
            return super.m_6469_(source, amount);
        }
        if (source.m_269533_(DamageTypeTags.f_268524_) && this.canUseShield()) {
            boolean isUsingShield;
            boolean bl = isUsingShield = this.m_6117_() && this.m_7655_() == InteractionHand.OFF_HAND;
            if (!isUsingShield) {
                this.m_6672_(InteractionHand.OFF_HAND);
                AttributeInstance attribute = this.m_21051_((Attribute)InitAttribute.MAID_PASSIVE_USE_SHIELD_TICK.get());
                this.passiveUseShieldTick = attribute != null ? (int)attribute.m_22135_() : 100;
            }
        }
        return super.m_6469_(source, amount);
    }

    @Nullable
    public Entity changeDimension(ServerLevel serverLevel, ITeleporter teleporter) {
        if (this.f_19853_ instanceof ServerLevel && !this.m_213877_()) {
            int MAX_RETRY = 16;
            for (int i = 0; i < 16; ++i) {
                if (!TeleportHelper.teleport(this)) continue;
                this.m_7292_(new MobEffectInstance(MobEffects.f_19619_, 200, 1, true, false));
            }
        }
        return null;
    }

    public void onAddedToWorld() {
        MaidWorldData data;
        super.onAddedToWorld();
        if (this.m_21805_() != null && (data = MaidWorldData.get(this.f_19853_)) != null) {
            data.removeInfo(this);
        }
    }

    public void onRemovedFromWorld() {
        MaidWorldData data;
        super.onRemovedFromWorld();
        if (!this.f_19853_.f_46443_ && this.m_6084_() && this.m_21805_() != null && (data = MaidWorldData.get(this.f_19853_)) != null) {
            data.addInfo(this);
        }
    }

    public void m_6667_(DamageSource cause) {
        boolean baubleCancel = this.maidBauble.fireEvent((b, s) -> b.onDeath(this, (ItemStack)s, cause));
        if (!baubleCancel && !MinecraftForge.EVENT_BUS.post((Event)new MaidDeathEvent(this, cause))) {
            this.m_20095_();
            this.m_146917_(0);
            this.m_146868_(false);
            this.m_21219_();
            super.m_6667_(cause);
            this.sendMaidPos();
        }
    }

    private void sendMaidPos() {
        LivingEntity livingEntity;
        if (this.f_20890_ && !this.f_19853_.f_46443_ && this.f_19853_.m_46469_().m_46207_(GameRules.f_46142_) && (livingEntity = this.m_269323_()) instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer)livingEntity;
            BlockPos blockPos = this.m_20183_();
            String name = new ResourceLocation(this.getModelId()).m_135815_();
            MutableComponent msg = Component.m_237113_((String)"[name:\"%s\", x:%d, y:%d, z:%d, dim:%s]".formatted(name, blockPos.m_123341_(), blockPos.m_123342_(), blockPos.m_123343_(), this.f_19853_.m_46472_().m_135782_().toString()));
            serverPlayer.m_213846_((Component)msg);
        }
    }

    public boolean canPickup(Entity pickupEntity, boolean checkInWater) {
        if (this.isPickup()) {
            if (checkInWater && pickupEntity.m_20069_()) {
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

    public void m_6136_(boolean isCharging) {
        this.f_19804_.m_135381_(DATA_IS_CHARGING_CROSSBOW, (Object)isCharging);
    }

    public void m_5811_(LivingEntity target, ItemStack crossbow, Projectile projectileEntity, float projectileAngle) {
        if (projectileEntity instanceof AbstractArrow) {
            AbstractArrow arrow = (AbstractArrow)projectileEntity;
            AttributeInstance attackDamage = this.m_21051_(Attributes.f_22281_);
            double attackValue = 2.0;
            if (attackDamage != null) {
                attackValue = attackDamage.m_22115_();
            }
            float multiplier = (float)(attackValue / 2.0);
            arrow.m_36781_(arrow.m_36789_() * (double)multiplier);
        }
        this.m_32322_((LivingEntity)this, target, projectileEntity, projectileAngle, 1.6f);
    }

    public void m_32322_(LivingEntity shooter, LivingEntity target, Projectile projectile, float angle, float velocityIn) {
        double x = target.m_20185_() - shooter.m_20185_();
        double y = target.m_20188_() - shooter.m_20188_();
        double z = target.m_20189_() - shooter.m_20189_();
        float distance = shooter.m_20270_((Entity)target);
        float velocity = Mth.m_14036_((float)(distance / 10.0f), (float)velocityIn, (float)3.2f);
        float inaccuracy = 1.0f - Mth.m_14036_((float)(distance / 100.0f), (float)0.0f, (float)0.9f);
        projectile.m_20242_(true);
        projectile.m_6686_(x, y, z, velocity, inaccuracy);
        shooter.m_5496_(SoundEvents.f_11847_, 1.0f, 1.0f / (shooter.m_217043_().m_188501_() * 0.4f + 0.8f));
    }

    public void m_5847_() {
        this.f_20891_ = 0;
    }

    @Nullable
    public LivingEntity m_5448_() {
        return this.f_20939_.m_21952_(MemoryModuleType.f_26372_).orElse(null);
    }

    public ItemStack m_6298_(ItemStack weaponStack) {
        if (this.m_21206_().m_41720_() instanceof FireworkRocketItem) {
            return this.m_21206_();
        }
        Item item = this.m_21205_().m_41720_();
        if (!(item instanceof ProjectileWeaponItem)) {
            return ItemStack.f_41583_;
        }
        ProjectileWeaponItem weaponItem = (ProjectileWeaponItem)item;
        CombinedInvWrapper handler = this.getAvailableInv(true);
        int slot = ItemsUtil.findStackSlot((IItemHandler)handler, weaponItem.m_6437_());
        if (slot < 0) {
            return ItemStack.f_41583_;
        }
        return handler.getStackInSlot(slot);
    }

    public void m_8038_(ServerLevel world, LightningBolt lightning) {
        super.m_8038_(world, lightning);
        if (!this.isStruckByLightning()) {
            double beforeMaxHealth = this.m_21172_(Attributes.f_22276_);
            Objects.requireNonNull(this.m_21051_(Attributes.f_22276_)).m_22100_(beforeMaxHealth + 20.0);
            this.setStruckByLightning(true);
            LivingEntity livingEntity = this.m_269323_();
            if (livingEntity instanceof ServerPlayer) {
                ServerPlayer serverPlayer = (ServerPlayer)livingEntity;
                InitTrigger.MAID_EVENT.trigger(serverPlayer, "lightning_bolt");
                if (this.m_21233_() >= 100.0f) {
                    InitTrigger.MAID_EVENT.trigger(serverPlayer, "maid_100_healthy");
                }
            }
        }
    }

    protected void m_6472_(DamageSource damageSource, float damage) {
        if (damage <= 0.0f) {
            return;
        }
        if ((damage /= 4.0f) < 1.0f) {
            damage = 1.0f;
        }
        for (int i = 0; i < this.armorInvWrapper.getSlots(); ++i) {
            boolean fireResistant;
            ItemStack stack = this.armorInvWrapper.getStackInSlot(i);
            boolean bl = fireResistant = damageSource.m_269533_(DamageTypeTags.f_268745_) && stack.m_41720_().m_41475_();
            if (fireResistant || !(stack.m_41720_() instanceof ArmorItem)) continue;
            int index = i;
            stack.m_41622_((int)damage, (LivingEntity)this, maid -> maid.m_21166_(EquipmentSlot.m_20744_((EquipmentSlot.Type)EquipmentSlot.Type.ARMOR, (int)index)));
        }
    }

    public void m_6504_(LivingEntity target, float distanceFactor) {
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

    public boolean m_6549_(EntityType<?> typeIn) {
        return typeIn != EntityType.f_20529_;
    }

    public boolean m_6779_(LivingEntity target) {
        IMaidTask iMaidTask = this.getTask();
        if (iMaidTask instanceof IAttackTask) {
            IAttackTask attackTask = (IAttackTask)iMaidTask;
            return attackTask.canAttack(this, target);
        }
        return super.m_6779_(target);
    }

    public boolean shouldLeaveMountOrSitForDanger() {
        Entity vehicle = this.m_20202_();
        return vehicle == null || !(vehicle.m_6688_() instanceof Player);
    }

    public void sendItemBreakMessage(ItemStack stack) {
        if (!this.f_19853_.f_46443_) {
            NetworkHandler.sendToNearby((Entity)this, new ItemBreakMessage(this.m_19879_(), stack));
        }
    }

    private void randomRestoreHealth() {
        if (this.m_21223_() < this.m_21233_() && (double)this.f_19796_.m_188501_() < 0.0025) {
            this.m_5634_(1.0f);
            this.spawnRestoreHealthParticle(this.f_19796_.m_188503_(3) + 7);
        }
    }

    private void spawnPortalParticle() {
        if (this.f_19853_.f_46443_ && this.getIsInvulnerable() && ((Boolean)MiscConfig.INVULNERABLE_PARTICLE_EFFECT.get()).booleanValue() && this.m_269323_() != null) {
            this.f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123760_, this.m_20185_() + (this.f_19796_.m_188500_() - 0.5) * (double)this.m_20205_(), this.m_20186_() + this.f_19796_.m_188500_() * (double)this.m_20206_() - 0.25, this.m_20189_() + (this.f_19796_.m_188500_() - 0.5) * (double)this.m_20205_(), (this.f_19796_.m_188500_() - 0.5) * 2.0, -this.f_19796_.m_188500_(), (this.f_19796_.m_188500_() - 0.5) * 2.0);
        }
    }

    public void spawnRestoreHealthParticle(int particleCount) {
        if (this.f_19853_.f_46443_) {
            for (int i = 0; i < particleCount; ++i) {
                double xRandom = this.f_19796_.m_188583_() * 0.02;
                double yRandom = this.f_19796_.m_188583_() * 0.02;
                double zRandom = this.f_19796_.m_188583_() * 0.02;
                this.f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123811_, this.m_20185_() + (double)(this.f_19796_.m_188501_() * this.m_20205_() * 2.0f) - (double)this.m_20205_() - xRandom * 10.0, this.m_20186_() + (double)(this.f_19796_.m_188501_() * this.m_20206_()) - yRandom * 10.0, this.m_20189_() + (double)(this.f_19796_.m_188501_() * this.m_20205_() * 2.0f) - (double)this.m_20205_() - zRandom * 10.0, 0.9, 0.1, 0.1);
            }
        }
    }

    public void spawnExplosionParticle() {
        if (this.f_19853_.f_46443_) {
            for (int i = 0; i < 20; ++i) {
                float mx = (this.f_19796_.m_188501_() - 0.5f) * 0.02f;
                float my = (this.f_19796_.m_188501_() - 0.5f) * 0.02f;
                float mz = (this.f_19796_.m_188501_() - 0.5f) * 0.02f;
                this.f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123796_, this.m_20185_() + (double)this.f_19796_.m_188501_() - 0.5, this.m_20186_() + (double)this.f_19796_.m_188501_() - 0.5, this.m_20189_() + (double)this.f_19796_.m_188501_() - 0.5, (double)mx, (double)my, (double)mz);
            }
        }
    }

    public void spawnBubbleParticle() {
        if (this.f_19853_.f_46443_) {
            for (int i = 0; i < 8; ++i) {
                double offsetX = 2.0 * this.f_19796_.m_188500_() - 1.0;
                double offsetY = this.f_19796_.m_188500_() / 2.0;
                double offsetZ = 2.0 * this.f_19796_.m_188500_() - 1.0;
                this.f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123795_, this.m_20185_() + offsetX, this.m_20186_() + offsetY, this.m_20189_() + offsetZ, 0.0, 0.1, 0.0);
            }
        }
    }

    public void spawnHeartParticle() {
        if (this.f_19853_.f_46443_) {
            for (int i = 0; i < 8; ++i) {
                double offsetX = this.f_19796_.m_188583_() * 0.02;
                double offsetY = this.f_19796_.m_188583_() * 0.02;
                double offsetZ = this.f_19796_.m_188583_() * 0.02;
                this.f_19853_.m_7106_((ParticleOptions)ParticleTypes.f_123750_, this.m_20208_(1.0), this.m_20187_() + 0.5, this.m_20262_(1.0), offsetX, offsetY, offsetZ);
            }
        }
    }

    @OnlyIn(value=Dist.CLIENT)
    public void spawnRankUpParticle() {
        if (this.f_19853_.f_46443_) {
            Minecraft minecraft = Minecraft.m_91087_();
            minecraft.f_91061_.m_107332_((Entity)this, (ParticleOptions)ParticleTypes.f_123767_, 30);
            this.f_19853_.m_7785_(this.m_20185_(), this.m_20186_(), this.m_20189_(), SoundEvents.f_11699_, this.m_5720_(), 1.0f, 1.0f, false);
            minecraft.f_91065_.m_168714_((Component)Component.m_237115_((String)"message.touhou_little_maid.gomoku.rank_up.title"));
            minecraft.f_91065_.m_168711_((Component)Component.m_237115_((String)"message.touhou_little_maid.gomoku.rank_up.subtitle"));
        }
    }

    private void spawnSweepAttackParticle() {
        double xOffset = -Mth.m_14031_((float)(this.m_146908_() * ((float)Math.PI / 180)));
        double zOffset = Mth.m_14089_((float)(this.m_146908_() * ((float)Math.PI / 180)));
        Level level = this.f_19853_;
        if (level instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)level;
            serverLevel.m_8767_((ParticleOptions)ParticleTypes.f_123766_, this.m_20185_() + xOffset, this.m_20227_(0.5), this.m_20189_() + zOffset, 0, xOffset, 0.0, zOffset, 0.0);
        }
    }

    public void m_7380_(CompoundTag compound) {
        super.m_7380_(compound);
        compound.m_128359_(MODEL_ID_TAG, this.getModelId());
        compound.m_128379_(IS_YSM_MODEL_TAG, this.isYsmModel());
        compound.m_128359_(YSM_MODEL_ID_TAG, this.getYsmModelId());
        compound.m_128359_(YSM_MODEL_TEXTURE_TAG, this.getYsmModelTexture());
        compound.m_128359_(YSM_MODEL_NAME_TAG, Component.Serializer.m_130703_((Component)this.getYsmModelName()));
        compound.m_128359_(YSM_ROULETTE_ANIM_TAG, this.rouletteAnim);
        compound.m_128405_(YSM_ROAMING_UPDATE_FLAG_TAG, this.roamingVarsUpdateFlag);
        CompoundTag roamingVarsTag = new CompoundTag();
        this.roamingVars.forEach((arg_0, arg_1) -> ((CompoundTag)roamingVarsTag).m_128350_(arg_0, arg_1));
        compound.m_128365_(YSM_ROAMING_VARS_TAG, (Tag)roamingVarsTag);
        compound.m_128359_(SOUND_PACK_ID_TAG, this.getSoundPackId());
        compound.m_128359_(TASK_TAG, this.getTask().getUid().toString());
        compound.m_128365_(MAID_INVENTORY_TAG, (Tag)this.maidInv.serializeNBT());
        compound.m_128365_(MAID_BAUBLE_INVENTORY_TAG, (Tag)this.maidBauble.serializeNBT());
        compound.m_128365_(MAID_HIDE_INVENTORY_TAG, (Tag)this.hideInv.serializeNBT());
        compound.m_128365_(MAID_TASK_INVENTORY_TAG, (Tag)this.taskInv.serializeNBT());
        compound.m_128379_(STRUCK_BY_LIGHTNING_TAG, this.isStruckByLightning());
        compound.m_128379_(INVULNERABLE_TAG, this.getIsInvulnerable());
        compound.m_128405_(HUNGER_TAG, this.getHunger());
        compound.m_128405_(FAVORABILITY_TAG, this.getFavorability());
        compound.m_128405_(EXPERIENCE_TAG, this.getExperience());
        compound.m_128359_(SCHEDULE_MODE_TAG, this.getSchedule().name());
        compound.m_128359_(MAID_BACKPACK_TYPE, this.getMaidBackpackType().getId().toString());
        compound.m_128379_(STRUCTURE_SPAWN_TAG, this.structureSpawn);
        this.configManager.addAdditionalSaveData(compound);
        this.gameRecordManager.addAdditionalSaveData(compound);
        this.favorabilityManager.addAdditionalSaveData(compound);
        this.schedulePos.save(compound);
        if (this.backpackData != null) {
            CompoundTag tag = new CompoundTag();
            this.backpackData.save(tag, this);
            compound.m_128365_(BACKPACK_DATA_TAG, (Tag)tag);
        } else {
            compound.m_128365_(BACKPACK_DATA_TAG, (Tag)new CompoundTag());
        }
        this.taskDataMaps.writeSaveData(compound);
        this.killRecordManager.addAdditionalSaveData(compound);
        this.aiChatManager.writeToTag(compound);
    }

    public void m_7378_(CompoundTag compound) {
        super.m_7378_(compound);
        this.taskDataMaps.readSaveData(compound);
        this.setSyncTaskData(this.taskDataMaps.getUpdateTag());
        if (compound.m_128425_(MODEL_ID_TAG, 8)) {
            this.setModelId(compound.m_128461_(MODEL_ID_TAG));
        }
        if (compound.m_128425_(IS_YSM_MODEL_TAG, 1)) {
            this.setIsYsmModel(compound.m_128471_(IS_YSM_MODEL_TAG));
        }
        if (compound.m_128425_(YSM_MODEL_ID_TAG, 8)) {
            this.setYsmModelId(compound.m_128461_(YSM_MODEL_ID_TAG));
        }
        if (compound.m_128425_(YSM_MODEL_TEXTURE_TAG, 8)) {
            this.setYsmModelTexture(compound.m_128461_(YSM_MODEL_TEXTURE_TAG));
        }
        if (compound.m_128425_(YSM_MODEL_NAME_TAG, 8)) {
            MutableComponent component = Component.Serializer.m_130701_((String)compound.m_128461_(YSM_MODEL_NAME_TAG));
            this.setYsmModelName((Component)Objects.requireNonNullElse(component, Component.m_237119_()));
        }
        if (compound.m_128425_(YSM_ROULETTE_ANIM_TAG, 8)) {
            this.rouletteAnim = compound.m_128461_(YSM_ROULETTE_ANIM_TAG);
        }
        if (compound.m_128425_(YSM_ROAMING_UPDATE_FLAG_TAG, 3)) {
            this.roamingVarsUpdateFlag = compound.m_128451_(YSM_ROAMING_UPDATE_FLAG_TAG);
        }
        if (compound.m_128425_(YSM_ROAMING_VARS_TAG, 10)) {
            CompoundTag roamingVarsTag = compound.m_128469_(YSM_ROAMING_VARS_TAG);
            roamingVarsTag.m_128431_().forEach(key -> this.roamingVars.put(key, roamingVarsTag.m_128457_(key)));
        }
        if (compound.m_128425_(SOUND_PACK_ID_TAG, 8)) {
            this.setSoundPackId(compound.m_128461_(SOUND_PACK_ID_TAG));
        }
        if (compound.m_128425_(SCHEDULE_MODE_TAG, 8)) {
            this.setSchedule(MaidSchedule.valueOf(compound.m_128461_(SCHEDULE_MODE_TAG)));
        }
        if (compound.m_128425_(TASK_TAG, 8)) {
            ResourceLocation uid = new ResourceLocation(compound.m_128461_(TASK_TAG));
            IMaidTask task = TaskManager.findTask(uid).orElse(TaskManager.getIdleTask());
            this.setTask(task);
        }
        if (compound.m_128425_(BACKPACK_LEVEL_TAG, 3)) {
            int backpackLevel = compound.m_128451_(BACKPACK_LEVEL_TAG);
            if (backpackLevel == 1) {
                BackpackManager.findBackpack(SmallBackpack.ID).ifPresent(this::setMaidBackpackType);
            }
            if (backpackLevel == 2) {
                BackpackManager.findBackpack(MiddleBackpack.ID).ifPresent(this::setMaidBackpackType);
            }
            if (backpackLevel == 3) {
                BackpackManager.findBackpack(BigBackpack.ID).ifPresent(this::setMaidBackpackType);
            }
            compound.m_128473_(BACKPACK_LEVEL_TAG);
        }
        if (compound.m_128425_(MAID_INVENTORY_TAG, 10)) {
            this.maidInv.deserializeNBT(compound.m_128469_(MAID_INVENTORY_TAG));
        }
        if (compound.m_128425_(MAID_BAUBLE_INVENTORY_TAG, 10)) {
            int oldSize;
            CompoundTag baubleTag = compound.m_128469_(MAID_BAUBLE_INVENTORY_TAG);
            if (baubleTag.m_128425_("Size", 3) && (oldSize = baubleTag.m_128451_("Size")) < 30) {
                baubleTag.m_128405_("Size", 30);
            }
            this.maidBauble.deserializeNBT(baubleTag);
        }
        if (compound.m_128425_(MAID_HIDE_INVENTORY_TAG, 10)) {
            this.hideInv.deserializeNBT(compound.m_128469_(MAID_HIDE_INVENTORY_TAG));
        }
        if (compound.m_128425_(MAID_TASK_INVENTORY_TAG, 10)) {
            this.taskInv.deserializeNBT(compound.m_128469_(MAID_TASK_INVENTORY_TAG));
        }
        if (compound.m_128425_(STRUCK_BY_LIGHTNING_TAG, 1)) {
            this.setStruckByLightning(compound.m_128471_(STRUCK_BY_LIGHTNING_TAG));
        }
        if (compound.m_128425_(INVULNERABLE_TAG, 1)) {
            this.setEntityInvulnerable(compound.m_128471_(INVULNERABLE_TAG));
        }
        if (compound.m_128425_(HUNGER_TAG, 3)) {
            this.setHunger(compound.m_128451_(HUNGER_TAG));
        }
        if (compound.m_128425_(FAVORABILITY_TAG, 3)) {
            this.setFavorability(compound.m_128451_(FAVORABILITY_TAG));
        }
        if (compound.m_128425_(EXPERIENCE_TAG, 3)) {
            this.setExperience(compound.m_128451_(EXPERIENCE_TAG));
        }
        if (compound.m_128425_(STRUCTURE_SPAWN_TAG, 1)) {
            this.structureSpawn = compound.m_128471_(STRUCTURE_SPAWN_TAG);
        }
        if (compound.m_128425_(RESTRICT_CENTER_TAG, 10)) {
            BlockPos blockPos = NbtUtils.m_129239_((CompoundTag)compound.m_128469_(RESTRICT_CENTER_TAG));
            this.schedulePos.setHomeModeEnable(this, blockPos);
            compound.m_128473_(RESTRICT_CENTER_TAG);
        }
        if (compound.m_128425_(MAID_BACKPACK_TYPE, 8)) {
            ResourceLocation id = new ResourceLocation(compound.m_128461_(MAID_BACKPACK_TYPE));
            IMaidBackpack backpack = BackpackManager.findBackpack(id).orElse(BackpackManager.getEmptyBackpack());
            this.setMaidBackpackType(backpack);
            if (this.backpackData != null && compound.m_128425_(BACKPACK_DATA_TAG, 10)) {
                this.backpackData.load(compound.m_128469_(BACKPACK_DATA_TAG), this);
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
            if (!this.m_5803_()) {
                this.f_21344_.m_26573_();
                int id = this.m_19879_();
                MenuProvider guiProvider = this.getGuiProvider(tabIndex);
                NetworkHooks.openScreen((ServerPlayer)serverPlayer, (MenuProvider)guiProvider, buffer -> buffer.writeInt(id));
            }
        }
        return true;
    }

    private MenuProvider getGuiProvider(int tabIndex) {
        return switch (tabIndex) {
            case 1 -> this.task.getTaskConfigGuiProvider(this);
            case 2 -> MaidConfigContainer.create(this.m_19879_());
            case 3 -> BaubleContainer.create(this);
            case 4 -> CuriosCompat.create(this);
            default -> this.getMaidBackpackType().getGuiProvider(this.m_19879_());
        };
    }

    public <T> LazyOptional<T> getCapability(Capability<T> capability, @Nullable Direction facing) {
        if (this.m_6084_() && capability == ForgeCapabilities.ITEM_HANDLER) {
            if (facing == null) {
                return LazyOptional.of(() -> new CombinedInvWrapper(new IItemHandlerModifiable[]{this.armorInvWrapper, this.handsInvWrapper, this.maidInv, this.maidBauble})).cast();
            }
            if (facing.m_122434_().m_122478_()) {
                return LazyOptional.of(() -> this.handsInvWrapper).cast();
            }
            if (facing.m_122434_().m_122479_()) {
                return LazyOptional.of(() -> this.armorInvWrapper).cast();
            }
        }
        return super.getCapability(capability, facing);
    }

    protected void m_5907_() {
        if (this.m_21805_() != null && !this.f_19853_.f_46443_ && !PetBedDrop.hasPetBedPos(this)) {
            Vec3 position = Vec3.m_82539_((Vec3i)this.m_20183_());
            if (this.m_20186_() < (double)(this.f_19853_.m_141937_() + 5)) {
                position = new Vec3(position.f_82479_, (double)(this.f_19853_.m_141937_() + 5), position.f_82481_);
            }
            if (this.m_20186_() > (double)this.f_19853_.m_151558_()) {
                position = new Vec3(position.f_82479_, (double)this.f_19853_.m_151558_(), position.f_82481_);
            }
            EntityTombstone tombstone = new EntityTombstone(this.f_19853_, this.m_21805_(), position);
            tombstone.setMaidName(this.m_5446_());
            CombinedInvWrapper invWrapper = new CombinedInvWrapper(new IItemHandlerModifiable[]{this.armorInvWrapper, this.handsInvWrapper, this.maidInv, this.maidBauble, this.hideInv, this.taskInv});
            this.destroyVanishingCursedItems(invWrapper);
            for (int i = 0; i < invWrapper.getSlots(); ++i) {
                int size = invWrapper.getSlotLimit(i);
                tombstone.insertItem(invWrapper.extractItem(i, size, false));
            }
            IMaidBackpack maidBackpack = this.getMaidBackpackType();
            tombstone.insertItem(maidBackpack.getTakeOffItemStack(ItemStack.f_41583_, null, this));
            maidBackpack.onSpawnTombstone(this, tombstone);
            ItemStack filmItem = ItemFilm.maidToFilm(this);
            tombstone.insertItem(filmItem);
            MaidTombstoneEvent tombstoneEvent = new MaidTombstoneEvent(this, tombstone);
            if (MinecraftForge.EVENT_BUS.post((Event)tombstoneEvent)) {
                return;
            }
            MaidWorldData maidWorldData = MaidWorldData.get(this.f_19853_);
            if (maidWorldData != null) {
                maidWorldData.addTombstones(this, tombstone);
            }
            this.alreadyDropped = true;
            this.f_19853_.m_7967_((Entity)tombstone);
        }
    }

    private void destroyVanishingCursedItems(CombinedInvWrapper invWrapper) {
        if (this.f_19853_.m_46469_().m_46207_(GameRules.f_46133_)) {
            return;
        }
        for (int i = 0; i < invWrapper.getSlots(); ++i) {
            ItemStack stack = invWrapper.getStackInSlot(i);
            if (stack.m_41619_() || !EnchantmentHelper.m_44924_((ItemStack)stack) || stack.m_204117_(TagItem.MAID_VANISHING_BLOCKLIST_ITEM)) continue;
            invWrapper.setStackInSlot(i, ItemStack.f_41583_);
        }
    }

    public void m_142687_(Entity.RemovalReason reason) {
        if (reason == Entity.RemovalReason.KILLED && !this.alreadyDropped) {
            this.m_5907_();
        }
        super.m_142687_(reason);
    }

    protected void m_8095_() {
        this.getSwimManager().resetEatBreatheItem();
        super.m_8095_();
        this.backCurrentHandItemStack();
    }

    public void memoryHandItemStack(ItemStack itemStack) {
        ItemStack extractItem;
        ItemStack hideItemStack = this.getHideInv().getStackInSlot(0);
        if (!hideItemStack.m_41619_() && !(extractItem = this.getHideInv().extractItem(0, hideItemStack.m_41613_(), false)).m_41619_()) {
            ItemEntity itemEntity = new ItemEntity(this.m_9236_(), this.m_20185_(), this.m_20186_() + 0.5, this.m_20189_(), extractItem);
            this.f_19853_.m_7967_((Entity)itemEntity);
        }
        ItemHandlerHelper.insertItemStacked((IItemHandler)this.getHideInv(), (ItemStack)itemStack, (boolean)false);
    }

    private void backCurrentHandItemStack() {
        ItemStack stack;
        ItemStack offhandItem = this.m_21120_(InteractionHand.OFF_HAND);
        if (!offhandItem.m_41619_() && !(stack = ItemHandlerHelper.insertItemStacked((IItemHandler)this.getAvailableBackpackInv(), (ItemStack)offhandItem.m_41777_(), (boolean)false)).m_41619_()) {
            ItemEntity itemEntity = new ItemEntity(this.m_9236_(), this.m_20185_(), this.m_20186_() + 0.5, this.m_20189_(), stack);
            this.f_19853_.m_7967_((Entity)itemEntity);
        }
        ItemStack output = this.getHideInv().extractItem(0, this.getHideInv().getStackInSlot(0).m_41613_(), false);
        this.m_21008_(InteractionHand.OFF_HAND, output);
    }

    public ItemStack m_5584_(Level level, ItemStack food) {
        ItemStack foodAfterEat = super.m_5584_(level, food);
        MinecraftForge.EVENT_BUS.post((Event)new MaidAfterEatEvent(this, foodAfterEat));
        return foodAfterEat;
    }

    protected boolean m_6124_() {
        return true;
    }

    public int m_213860_() {
        return this.getExperience();
    }

    protected Component m_5677_() {
        MaidTypeNameEvent typeNameEvent = new MaidTypeNameEvent(this);
        MinecraftForge.EVENT_BUS.post((Event)typeNameEvent);
        if (typeNameEvent.getTypeName() != null) {
            return typeNameEvent.getTypeName();
        }
        if (YsmCompat.isInstalled() && this.isYsmModel()) {
            Component name = this.getYsmModelName();
            if (name.equals(Component.m_237119_())) {
                return Component.m_237113_((String)this.getYsmModelId());
            }
            return name;
        }
        Optional<MaidModelInfo> info = ServerCustomPackLoader.SERVER_MAID_MODELS.getInfo(this.getModelId());
        return (Component)info.map(maidModelInfo -> ParseI18n.parse(maidModelInfo.getName())).orElseGet(() -> Component.m_237113_((String)this.m_6095_().m_20675_()));
    }

    public SpawnGroupData m_6518_(ServerLevelAccessor worldIn, DifficultyInstance difficultyIn, MobSpawnType reason, @Nullable SpawnGroupData spawnDataIn, @Nullable CompoundTag dataTag) {
        int modelSize;
        if (reason == MobSpawnType.STRUCTURE) {
            this.structureSpawn = true;
        }
        if ((modelSize = ServerCustomPackLoader.SERVER_MAID_MODELS.getModelSize()) > 0) {
            int skipRandom = this.f_19796_.m_188503_(modelSize);
            Optional modelId = ServerCustomPackLoader.SERVER_MAID_MODELS.getModelIdSet().stream().skip(skipRandom).findFirst();
            return modelId.map(id -> {
                this.setModelId((String)id);
                return spawnDataIn;
            }).orElse(spawnDataIn);
        }
        return spawnDataIn;
    }

    public void m_8061_(EquipmentSlot slot, ItemStack stack) {
        super.m_8061_(slot, stack);
        if (!this.f_19853_.f_46443_) {
            MinecraftForge.EVENT_BUS.post((Event)new MaidEquipEvent(this, slot, stack));
        }
    }

    public void m_238392_(EquipmentSlot slot, ItemStack oldItem, ItemStack newItem) {
        ServerPlayer serverPlayer;
        super.m_238392_(slot, oldItem, newItem);
        if (newItem.m_41619_() || this.f_19803_ || !slot.m_254934_()) {
            return;
        }
        LivingEntity livingEntity = this.m_269323_();
        if (livingEntity instanceof ServerPlayer) {
            serverPlayer = (ServerPlayer)livingEntity;
            InitTrigger.MAID_EVENT.trigger(serverPlayer, "any_equipment");
        }
        if (this.isNetheriteArmor(newItem)) {
            for (EquipmentSlot slotIn : EquipmentSlot.values()) {
                ItemStack itemBySlot;
                if (!slotIn.m_254934_() || slotIn == slot || this.isNetheriteArmor(itemBySlot = this.m_6844_(slotIn))) continue;
                return;
            }
            LivingEntity livingEntity2 = this.m_269323_();
            if (livingEntity2 instanceof ServerPlayer) {
                serverPlayer = (ServerPlayer)livingEntity2;
                InitTrigger.MAID_EVENT.trigger(serverPlayer, "all_netherite_equipment");
            }
        }
    }

    private boolean isNetheriteArmor(ItemStack stack) {
        Item item = stack.m_41720_();
        if (item instanceof ArmorItem) {
            ArmorItem armorItem = (ArmorItem)item;
            return armorItem.m_40401_() == ArmorMaterials.NETHERITE;
        }
        return false;
    }

    public void m_5496_(SoundEvent soundEvent, float volume, float pitch) {
        if (soundEvent.m_11660_().m_135815_().startsWith("maid") && !this.f_19853_.f_46443_) {
            NetworkHandler.sendToNearby((Entity)this, new PlayMaidSoundMessage(soundEvent.m_11660_(), this.getSoundPackId(), this.m_19879_()), 16);
        } else {
            super.m_5496_(soundEvent, volume, pitch);
        }
    }

    @Nullable
    protected SoundEvent m_7515_() {
        if (MinecraftForge.EVENT_BUS.post((Event)new MaidPlaySoundEvent(this))) {
            return null;
        }
        return this.task.getAmbientSound(this);
    }

    @Nullable
    protected SoundEvent m_7975_(DamageSource damageSourceIn) {
        if (MinecraftForge.EVENT_BUS.post((Event)new MaidPlaySoundEvent(this))) {
            return null;
        }
        if (damageSourceIn.m_269533_(DamageTypeTags.f_268745_)) {
            return (SoundEvent)InitSounds.MAID_HURT_FIRE.get();
        }
        if (damageSourceIn.m_7639_() instanceof Player) {
            if (this.playerHurtSoundCount == 0) {
                this.playerHurtSoundCount = 120;
                return (SoundEvent)InitSounds.MAID_PLAYER.get();
            }
            return null;
        }
        return (SoundEvent)InitSounds.MAID_HURT.get();
    }

    protected SoundEvent m_5592_() {
        if (MinecraftForge.EVENT_BUS.post((Event)new MaidPlaySoundEvent(this))) {
            return null;
        }
        return (SoundEvent)InitSounds.MAID_DEATH.get();
    }

    public float m_6100_() {
        return 1.0f + this.f_19796_.m_188501_() * 0.1f;
    }

    public float m_6431_(Pose poseIn, EntityDimensions sizeIn) {
        return sizeIn.f_20378_ * (this.isMaidInSittingPose() ? 0.65f : 0.85f);
    }

    public boolean m_6162_() {
        return false;
    }

    public AgeableMob m_142606_(ServerLevel serverWorld, AgeableMob ageableEntity) {
        return null;
    }

    public boolean m_6898_(ItemStack stack) {
        return false;
    }

    public boolean m_6573_(Player player) {
        return this.m_21830_((LivingEntity)player) && super.m_6573_(player);
    }

    public boolean canPathReach(BlockPos pos) {
        Path path = this.m_21573_().m_7864_(pos, 0);
        return path != null && path.m_77403_();
    }

    public boolean canPathReach(Entity entity) {
        Path path = this.m_21573_().m_6570_(entity, 0);
        return path != null && path.m_77403_();
    }

    public boolean m_5886_(ProjectileWeaponItem shootableItem) {
        return this.getTask() instanceof IRangedAttackTask;
    }

    public boolean canSee(LivingEntity target) {
        IMaidTask iMaidTask = this.getTask();
        if (iMaidTask instanceof IRangedAttackTask) {
            IRangedAttackTask rangedTask = (IRangedAttackTask)iMaidTask;
            return rangedTask.canSee(this, target);
        }
        return BehaviorUtils.m_22667_((LivingEntity)this, (LivingEntity)target);
    }

    public AABB searchDimension() {
        if (this.getScheduleDetail() == Activity.f_37980_) {
            return this.getTask().searchDimension(this);
        }
        return TaskManager.getIdleTask().searchDimension(this);
    }

    public float searchRadius() {
        return this.getTask().searchRadius(this);
    }

    @OnlyIn(value=Dist.CLIENT)
    public AABB m_6921_() {
        BedrockModel model = CustomPackLoader.MAID_MODELS.getModel(this.getModelId()).orElse(null);
        if (model == null) {
            return super.m_6921_();
        }
        return model.getRenderBoundingBox().m_82383_(this.m_20182_());
    }

    @OnlyIn(value=Dist.CLIENT)
    public Vec3 m_7939_() {
        String modelId = this.getModelId();
        Vec3 pose = this.getLegacyLeashOffset(modelId);
        if (pose != null) {
            return pose;
        }
        return super.m_7939_();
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

    public void m_6674_(InteractionHand pHand) {
        SlashBladeCompat.swingSlashBlade(this, this.m_21120_(pHand));
        super.m_6674_(pHand);
    }

    protected void m_142106_(ItemStack usingItem) {
        AttributeInstance attribute;
        ItemStack currentItem;
        if (this.m_6117_() && ((currentItem = this.m_21211_()).m_41619_() || currentItem.m_41779_() <= 0)) {
            this.m_5810_();
            return;
        }
        if (!usingItem.m_41619_() && (attribute = this.m_21051_((Attribute)InitAttribute.MAID_USE_ITEM_SPEED.get())) != null) {
            this.f_20936_ = this.f_20936_ - (int)attribute.m_22135_() + 1;
        }
        super.m_142106_(usingItem);
    }

    public boolean m_6783_(double distance) {
        double range = 64.0 * EntityMaid.m_20150_();
        return distance < range * range;
    }

    public void m_5802_(BlockPos pPos) {
        super.m_5802_(pPos);
        this.m_21153_(this.m_21233_());
        this.favorabilityManager.apply(Type.SLEEP);
        LivingEntity livingEntity = this.m_269323_();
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
        return (String)this.f_19804_.m_135370_(DATA_MODEL_ID);
    }

    public void setModelId(String modelId) {
        this.f_19804_.m_135381_(DATA_MODEL_ID, (Object)modelId);
    }

    @Override
    public boolean isYsmModel() {
        return (Boolean)this.f_19804_.m_135370_(DATA_IS_YSM_MODEL);
    }

    @Override
    public void setIsYsmModel(boolean isYsmModel) {
        this.f_19804_.m_135381_(DATA_IS_YSM_MODEL, (Object)isYsmModel);
    }

    @Override
    public String getYsmModelId() {
        return (String)this.f_19804_.m_135370_(DATA_YSM_MODEL_ID);
    }

    protected void setYsmModelId(String modelId) {
        this.f_19804_.m_135381_(DATA_YSM_MODEL_ID, (Object)modelId);
    }

    @Override
    public String getYsmModelTexture() {
        return (String)this.f_19804_.m_135370_(DATA_YSM_MODEL_TEXTURE);
    }

    protected void setYsmModelTexture(String texture) {
        this.f_19804_.m_135381_(DATA_YSM_MODEL_TEXTURE, (Object)texture);
    }

    @Override
    public Component getYsmModelName() {
        return (Component)this.f_19804_.m_135370_(DATA_YSM_MODEL_NAME);
    }

    protected void setYsmModelName(Component name) {
        this.f_19804_.m_135381_(DATA_YSM_MODEL_NAME, (Object)name);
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
        return (String)this.f_19804_.m_135370_(DATA_SOUND_PACK_ID);
    }

    public void setSoundPackId(String soundPackId) {
        this.f_19804_.m_135381_(DATA_SOUND_PACK_ID, (Object)soundPackId);
    }

    @Override
    public boolean isMaidInSittingPose() {
        return super.m_21825_();
    }

    @Override
    public boolean isBegging() {
        return (Boolean)this.f_19804_.m_135370_(DATA_BEGGING);
    }

    public void setBegging(boolean begging) {
        this.f_19804_.m_135381_(DATA_BEGGING, (Object)begging);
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

    public boolean m_21533_() {
        return this.m_21444_(this.m_20183_());
    }

    public boolean m_21444_(BlockPos pos) {
        if (this.m_21536_()) {
            return this.m_21534_().m_123331_((Vec3i)pos) < (double)(this.m_21535_() * this.m_21535_());
        }
        return true;
    }

    public void m_21446_(BlockPos pos, int distance) {
        this.f_19804_.m_135381_(RESTRICT_CENTER, (Object)pos);
        this.f_19804_.m_135381_(RESTRICT_RADIUS, (Object)Float.valueOf(distance));
    }

    public BlockPos m_21534_() {
        return (BlockPos)this.f_19804_.m_135370_(RESTRICT_CENTER);
    }

    public float m_21535_() {
        return ((Float)this.f_19804_.m_135370_(RESTRICT_RADIUS)).floatValue();
    }

    public void m_147271_() {
        this.schedulePos.clear(this);
    }

    public boolean m_21536_() {
        return this.isHomeModeEnable();
    }

    public BlockPos getBrainSearchPos() {
        if (this.m_21536_()) {
            return this.m_21534_();
        }
        return this.m_20183_();
    }

    public boolean canBrainMoving() {
        return !this.isMaidInSittingPose() && !this.m_20159_() && !this.m_5803_() && !this.m_21523_();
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
        return (Integer)this.f_19804_.m_135370_(DATA_HUNGER);
    }

    public void setHunger(int hunger) {
        this.f_19804_.m_135381_(DATA_HUNGER, (Object)hunger);
    }

    @Override
    public int getFavorability() {
        return (Integer)this.f_19804_.m_135370_(DATA_FAVORABILITY);
    }

    public void setFavorability(int favorability) {
        this.f_19804_.m_135381_(DATA_FAVORABILITY, (Object)favorability);
    }

    @Override
    public int getExperience() {
        return (Integer)this.f_19804_.m_135370_(DATA_EXPERIENCE);
    }

    public void setExperience(int experience) {
        this.f_19804_.m_135381_(DATA_EXPERIENCE, (Object)experience);
    }

    public boolean isStruckByLightning() {
        return (Boolean)this.f_19804_.m_135370_(DATA_STRUCK_BY_LIGHTNING);
    }

    public void setStruckByLightning(boolean isStruck) {
        this.f_19804_.m_135381_(DATA_STRUCK_BY_LIGHTNING, (Object)isStruck);
    }

    @Override
    public boolean isSwingingArms() {
        return (Boolean)this.f_19804_.m_135370_(DATA_ARM_RISE);
    }

    public void setSwingingArms(boolean swingingArms) {
        this.f_19804_.m_135381_(DATA_ARM_RISE, (Object)swingingArms);
    }

    public String getBackpackFluid() {
        return (String)this.f_19804_.m_135370_(BACKPACK_FLUID);
    }

    public void setBackpackFluid(String fluidName) {
        this.f_19804_.m_135381_(BACKPACK_FLUID, (Object)fluidName);
    }

    public MaidSchedule getSchedule() {
        return (MaidSchedule)((Object)this.f_19804_.m_135370_(SCHEDULE_MODE));
    }

    public Activity getScheduleDetail() {
        MaidSchedule schedule = this.getSchedule();
        int time = (int)(this.f_19853_.m_46468_() % 24000L);
        switch (schedule) {
            case ALL: {
                return Activity.f_37980_;
            }
            case NIGHT: {
                return ((Schedule)InitEntities.MAID_NIGHT_SHIFT_SCHEDULES.get()).m_38019_(time);
            }
        }
        return ((Schedule)InitEntities.MAID_DAY_SHIFT_SCHEDULES.get()).m_38019_(time);
    }

    public SchedulePos getSchedulePos() {
        return this.schedulePos;
    }

    public void setBackpackShowItem(ItemStack stack) {
        this.f_19804_.m_135381_(BACKPACK_ITEM_SHOW, (Object)stack);
    }

    @Override
    public ItemStack getBackpackShowItem() {
        return (ItemStack)this.f_19804_.m_135370_(BACKPACK_ITEM_SHOW);
    }

    public void setMaidBackpackType(IMaidBackpack backpack) {
        if (backpack == this.backpack) {
            return;
        }
        this.backpack = backpack;
        this.backpackData = this.backpack.hasBackpackData() ? this.backpack.getBackpackData(this) : null;
        this.f_19804_.m_135381_(BACKPACK_TYPE, (Object)backpack.getId().toString());
    }

    @Override
    public IMaidBackpack getMaidBackpackType() {
        ResourceLocation id = new ResourceLocation((String)this.f_19804_.m_135370_(BACKPACK_TYPE));
        return BackpackManager.findBackpack(id).orElse(BackpackManager.getEmptyBackpack());
    }

    public IBackpackData getBackpackData() {
        return this.backpackData;
    }

    public void setSchedule(MaidSchedule schedule) {
        this.f_19804_.m_135381_(SCHEDULE_MODE, (Object)schedule);
        if (this.f_19853_ instanceof ServerLevel) {
            this.refreshBrain((ServerLevel)this.f_19853_);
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
        return (Boolean)this.f_19804_.m_135370_(DATA_INVULNERABLE);
    }

    public void setEntityInvulnerable(boolean isInvulnerable) {
        super.m_20331_(isInvulnerable);
        this.f_19804_.m_135381_(DATA_INVULNERABLE, (Object)isInvulnerable);
    }

    @Override
    public IMaidTask getTask() {
        ResourceLocation uid = new ResourceLocation((String)this.f_19804_.m_135370_(DATA_TASK));
        return TaskManager.findTask(uid).orElse(TaskManager.getIdleTask());
    }

    public void setTask(IMaidTask task) {
        if (task == this.task) {
            return;
        }
        this.task = task;
        this.f_19804_.m_135381_(DATA_TASK, (Object)task.getUid().toString());
        if (this.f_19853_ instanceof ServerLevel) {
            this.refreshBrain((ServerLevel)this.f_19853_);
        }
    }

    public void m_21837_(boolean inSittingPose) {
        super.m_21837_(inSittingPose);
        this.m_21839_(inSittingPose);
    }

    public MaidGameRecordManager getGameRecordManager() {
        return this.gameRecordManager;
    }

    private CompoundTag getSyncTaskData() {
        return (CompoundTag)this.f_19804_.m_135370_(TASK_DATA_SYNC);
    }

    private void setSyncTaskData(CompoundTag compoundTag) {
        this.f_19804_.m_276349_(TASK_DATA_SYNC, (Object)compoundTag, true);
    }

    public float getLuck() {
        return (float)this.m_21133_(Attributes.f_22286_);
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
        BlockState state = this.f_19853_.m_8055_(pos);
        return state.m_60734_().canEntityDestroy(state, (BlockGetter)this.f_19853_, pos, (Entity)this) && ForgeEventFactory.onEntityDestroyBlock((LivingEntity)this, (BlockPos)pos, (BlockState)state);
    }

    public boolean canPlaceBlock(BlockPos pos) {
        BlockState oldState = this.f_19853_.m_8055_(pos);
        return oldState.m_247087_();
    }

    public boolean destroyBlock(BlockPos pos) {
        return this.destroyBlock(pos, true);
    }

    public boolean destroyBlock(BlockPos pos, boolean dropBlock) {
        return this.canDestroyBlock(pos) && this.destroyBlock(this.f_19853_, pos, dropBlock, (Entity)this);
    }

    public boolean destroyBlock(Level level, BlockPos blockPos, boolean dropBlock, @Nullable Entity entity) {
        boolean setResult;
        BlockState blockState = level.m_8055_(blockPos);
        if (blockState.m_60795_()) {
            return false;
        }
        FluidState fluidState = level.m_6425_(blockPos);
        if (!(blockState.m_60734_() instanceof BaseFireBlock)) {
            level.m_46796_(2001, blockPos, Block.m_49956_((BlockState)blockState));
        }
        if (dropBlock) {
            BlockEntity blockEntity = blockState.m_155947_() ? level.m_7702_(blockPos) : null;
            this.dropResourcesToMaidInv(blockState, level, blockPos, blockEntity, this, ItemStack.f_41583_);
        }
        if (setResult = level.m_7731_(blockPos, fluidState.m_76188_(), 3)) {
            level.m_220407_(GameEvent.f_157794_, blockPos, GameEvent.Context.m_223719_((Entity)entity, (BlockState)blockState));
        }
        return setResult;
    }

    public void dropResourcesToMaidInv(BlockState state, Level level, BlockPos pos, @Nullable BlockEntity blockEntity, EntityMaid maid, ItemStack tool) {
        if (level instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)level;
            CombinedInvWrapper availableInv = this.getAvailableInv(false);
            Block.m_49874_((BlockState)state, (ServerLevel)serverLevel, (BlockPos)pos, (BlockEntity)blockEntity, (Entity)maid, (ItemStack)tool).forEach(stack -> {
                ItemStack remindItemStack = ItemHandlerHelper.insertItemStacked((IItemHandler)availableInv, (ItemStack)stack, (boolean)false);
                if (!remindItemStack.m_41619_()) {
                    Block.m_49840_((Level)level, (BlockPos)pos, (ItemStack)remindItemStack);
                }
            });
            state.m_222967_(serverLevel, pos, tool, true);
        }
    }

    public boolean placeItemBlock(InteractionHand hand, BlockPos placePos, Direction direction, ItemStack stack) {
        if (stack.m_41720_() instanceof BlockItem) {
            return ((BlockItem)stack.m_41720_()).m_40576_(new BlockPlaceContext(this.f_19853_, null, hand, stack, this.getBlockRayTraceResult(placePos, direction))).m_19077_();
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
        return new BlockHitResult(new Vec3((double)pos.m_123341_() + 0.5 + (double)direction.m_122429_() * 0.5, (double)pos.m_123342_() + 0.5 + (double)direction.m_122430_() * 0.5, (double)pos.m_123343_() + 0.5 + (double)direction.m_122431_() * 0.5), direction, pos, false);
    }

    public FavorabilityManager getFavorabilityManager() {
        return this.favorabilityManager;
    }

    public Ingredient getTamedItem() {
        Ingredient configIngredient = EntityMaid.getConfigIngredient((String)MaidConfig.MAID_TAMED_ITEM.get(), Items.f_42502_);
        Ingredient tagIngredient = Ingredient.m_204132_(TagItem.MAID_TAMED_ITEM);
        return Ingredient.merge((Collection)Lists.newArrayList((Object[])new Ingredient[]{configIngredient, tagIngredient}));
    }

    public Ingredient getTemptationItem() {
        return EntityMaid.getConfigIngredient((String)MaidConfig.MAID_TEMPTATION_ITEM.get(), Items.f_42502_);
    }

    public static Ingredient getNtrItem() {
        return Ingredient.m_43929_((ItemLike[])new ItemLike[]{(ItemLike)InitItems.OWNER_CONVERSION_TOOL.get()});
    }

    private static Ingredient getConfigIngredient(String config, Item defaultItem) {
        if (config.startsWith("#")) {
            ITagManager tags = ForgeRegistries.ITEMS.tags();
            if (tags != null) {
                ResourceLocation key = new ResourceLocation(config.substring(1));
                TagKey tagKey = TagKey.m_203882_((ResourceKey)ForgeRegistries.ITEMS.getRegistryKey(), (ResourceLocation)key);
                if (tags.isKnownTagName(tagKey)) {
                    return Ingredient.m_204132_((TagKey)tagKey);
                }
            }
        } else {
            ResourceLocation key = new ResourceLocation(config);
            if (ForgeRegistries.ITEMS.containsKey(key)) {
                return Ingredient.m_43929_((ItemLike[])new ItemLike[]{(ItemLike)ForgeRegistries.ITEMS.getValue(key)});
            }
        }
        return Ingredient.m_43929_((ItemLike[])new ItemLike[]{defaultItem});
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

    public Vec3 m_21297_(Vec3 deltaMovement) {
        Vec3 oriDelta = super.m_21297_(deltaMovement);
        if (this.isCanClimb()) {
            Vec3 vec3 = this.m_20182_();
            if (vec3.m_7096_() % 1.0 != 0.5 || vec3.m_7094_() % 1.0 != 0.5) {
                BlockPos.MutableBlockPos currentPosition = this.m_20183_().m_122032_();
                Vec3 centerPos = Vec3.m_82539_((Vec3i)currentPosition);
                this.m_6027_(centerPos.f_82479_, vec3.m_7098_(), centerPos.f_82481_);
            }
            oriDelta = new Vec3(0.0, oriDelta.f_82480_, 0.0);
        }
        return oriDelta;
    }

    @Override
    public boolean m_6147_() {
        Optional ladderPos;
        boolean result = false;
        Path path = this.f_21344_.m_26570_();
        if (path != null && !path.m_77392_()) {
            for (int i = Math.max(0, path.m_77399_() - 3); i < Math.min(path.m_77398_(), path.m_77399_() + 3) - 1; ++i) {
                BlockPos pos1 = path.m_77396_(i);
                BlockPos pos2 = path.m_77396_(i + 1);
                if (pos1.m_123341_() != pos2.m_123341_() || pos1.m_123343_() != pos2.m_123343_()) continue;
                result = true;
                break;
            }
        }
        if (result && !(result = super.m_6147_()) && !this.m_5833_() && (ladderPos = ForgeHooks.isLivingOnLadder((BlockState)this.f_19853_.m_8055_(this.m_20183_().m_7495_()), (Level)this.m_9236_(), (BlockPos)this.m_20183_().m_7495_(), (LivingEntity)this)).isPresent()) {
            result = true;
        }
        if (result) {
            this.climbFallDelayTicks = 30;
            this.m_21227_().ifPresent(climbablePos -> {
                BlockState blockState = this.f_19853_.m_8055_(climbablePos);
                blockState.m_61145_((Property)HorizontalDirectionalBlock.f_54117_).ifPresent(direction -> {
                    int yRot = direction.m_122424_().m_122416_() * 90;
                    this.m_146922_(yRot);
                    this.m_5616_(yRot);
                });
            });
        }
        return result;
    }

    public Vec3 m_21074_(Vec3 deltaMovement, float friction) {
        this.m_19920_(this.m_21330_(friction), deltaMovement);
        this.m_20256_(this.m_21297_(this.m_20184_()));
        this.m_6478_(MoverType.SELF, this.m_20184_());
        return this.m_20184_();
    }

    public boolean isCanClimb() {
        return this.canClimb;
    }

    public void setCanClimb(boolean canClimb) {
        this.canClimb = canClimb;
    }

    public void setNavigation(PathNavigation navigation) {
        this.f_21344_ = navigation;
    }

    public MaidSwimManager getSwimManager() {
        return this.swimManager;
    }

    public boolean m_6063_() {
        return !this.getSwimManager().wantToSwim();
    }

    public void m_7023_(Vec3 travelVector) {
        if (this.m_6109_() && this.m_20069_()) {
            if (this.getSwimManager().wantToSwim()) {
                this.m_19920_(0.01f, travelVector);
                this.m_6478_(MoverType.SELF, this.m_20184_());
                this.m_20256_(this.m_20184_().m_82490_(0.9));
            } else if (this.getSwimManager().isReadyToLand() || this.m_5842_()) {
                super.m_7023_(travelVector.m_82490_(1.2).m_82520_(0.0, 0.5, 0.0));
            } else {
                super.m_7023_(travelVector.m_82490_(1.2).m_82520_(0.0, 0.05, 0.0));
            }
        } else {
            super.m_7023_(travelVector);
        }
    }

    public EntityDimensions m_6972_(Pose pose) {
        return pose == Pose.SWIMMING ? this.getSwimManager().getSwimmingDimensions() : super.m_6972_(pose);
    }

    public void m_5844_() {
        this.getSwimManager().updateSwimming();
    }

    public boolean m_6067_() {
        return this.m_6069_();
    }

    public boolean canUseShield() {
        ItemStack offhandItem = this.m_21206_();
        return offhandItem.canPerformAction(ToolActions.SHIELD_BLOCK) && !this.getCooldowns().m_41519_(offhandItem.m_41720_());
    }

    public boolean m_21254_() {
        return this.m_6117_() && !this.f_20935_.m_41619_() && this.f_20935_.canPerformAction(ToolActions.SHIELD_BLOCK);
    }

    protected void m_6728_(LivingEntity attacker) {
        super.m_6728_(attacker);
        if (attacker.m_21205_().canDisableShield(this.f_20935_, (LivingEntity)this, attacker)) {
            this.getCooldowns().m_41524_(this.m_21211_().m_41720_(), 100);
            this.m_5810_();
            this.f_19853_.m_7605_((Entity)this, (byte)30);
        }
    }

    protected void m_7909_(float damage) {
        if (this.f_20935_.canPerformAction(ToolActions.SHIELD_BLOCK) && damage >= 3.0f) {
            int damageAmount = 1 + Mth.m_14143_((float)damage);
            InteractionHand interactionhand = this.m_7655_();
            this.f_20935_.m_41622_(damageAmount, (LivingEntity)this, maid -> {
                maid.m_21190_(interactionhand);
                maid.m_5810_();
            });
            if (this.f_20935_.m_41619_()) {
                if (interactionhand == InteractionHand.MAIN_HAND) {
                    this.m_8061_(EquipmentSlot.MAINHAND, ItemStack.f_41583_);
                } else {
                    this.m_8061_(EquipmentSlot.OFFHAND, ItemStack.f_41583_);
                }
                this.f_20935_ = ItemStack.f_41583_;
                this.m_5496_(SoundEvents.f_12347_, 0.8f, 0.8f + this.f_19853_.f_46441_.m_188501_() * 0.4f);
            } else {
                this.m_5496_(SoundEvents.f_12346_, 1.0f, 1.0f);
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
    public LivingEntity m_269323_() {
        UUID uuid = this.m_21805_();
        if (uuid == null) {
            return null;
        }
        MinecraftServer server = this.m_9236_().m_7654_();
        if (server == null) {
            return this.m_9236_().m_46003_(uuid);
        }
        return server.m_6846_().m_11259_(uuid);
    }

    public boolean teleportToOwner(LivingEntity owner) {
        BlockPos blockPos = owner.m_20183_();
        for (int i = 0; i < 10; ++i) {
            int x = this.randomIntInclusive(this.m_217043_(), -3, 3);
            int y = this.randomIntInclusive(this.m_217043_(), -1, 1);
            int z = this.randomIntInclusive(this.m_217043_(), -3, 3);
            if (!this.maybeTeleportTo(owner, blockPos.m_123341_() + x, blockPos.m_123342_() + y, blockPos.m_123343_() + z)) continue;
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
        this.m_7678_((double)x + 0.5, y, (double)z + 0.5, this.m_146908_(), this.m_146909_());
        this.m_21573_().m_26573_();
        this.m_6274_().m_21936_(MemoryModuleType.f_26370_);
        this.m_6274_().m_21936_(MemoryModuleType.f_26371_);
        this.m_6274_().m_21936_(MemoryModuleType.f_26372_);
        this.m_6274_().m_21936_(MemoryModuleType.f_26377_);
        return true;
    }

    private boolean teleportTooClosed(LivingEntity owner, int x, int z) {
        return Math.abs((double)x - owner.m_20185_()) < 2.0 && Math.abs((double)z - owner.m_20189_()) < 2.0;
    }

    private boolean canTeleportTo(BlockPos pos) {
        BlockState blockState = this.m_9236_().m_8055_(pos.m_7495_());
        if (blockState.m_204336_(TagBlock.MAID_AVOID_BLOCK)) {
            return false;
        }
        BlockPathTypes pathNodeType = WalkNodeEvaluator.m_77604_((BlockGetter)this.m_9236_(), (BlockPos.MutableBlockPos)pos.m_122032_());
        if (pathNodeType == BlockPathTypes.WALKABLE || pathNodeType == BlockPathTypes.WATER) {
            BlockPos blockPos = pos.m_121996_((Vec3i)this.m_20183_());
            return this.m_9236_().m_45756_((Entity)this, this.m_20191_().m_82338_(blockPos));
        }
        return false;
    }

    private int randomIntInclusive(RandomSource random, int min, int max) {
        return random.m_188503_(max - min + 1) + min;
    }

    public ChatBubbleManager getChatBubbleManager() {
        return this.chatBubbleManager;
    }

    public boolean isAiming() {
        return (Boolean)this.f_19804_.m_135370_(DATA_IS_AIMING);
    }

    public void setAiming(boolean aiming) {
        this.f_19804_.m_135381_(DATA_IS_AIMING, (Object)aiming);
    }

    public void m_21060_(ItemStack stack, int amount) {
        for (int i = 0; i < amount; ++i) {
            Vec3 speed = new Vec3(((double)this.f_19796_.m_188501_() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
            speed = speed.m_82496_(-this.m_146909_() * ((float)Math.PI / 180));
            speed = speed.m_82524_(-this.m_146908_() * ((float)Math.PI / 180));
            double yOffset = (double)(-this.f_19796_.m_188501_()) * 0.6 - 0.3;
            Vec3 pos = new Vec3(((double)this.f_19796_.m_188501_() - 0.5) * 0.3, yOffset, 0.6);
            pos = pos.m_82496_(-this.m_146909_() * ((float)Math.PI / 180));
            pos = pos.m_82524_(-this.m_146908_() * ((float)Math.PI / 180));
            pos = pos.m_82520_(this.m_20185_(), this.m_20188_(), this.m_20189_());
            ItemParticleOption option = new ItemParticleOption(ParticleTypes.f_123752_, stack);
            Level level = this.f_19853_;
            if (level instanceof ServerLevel) {
                ServerLevel serverLevel = (ServerLevel)level;
                serverLevel.m_8767_((ParticleOptions)option, pos.f_82479_, pos.f_82480_, pos.f_82481_, 1, speed.f_82479_, speed.f_82480_ + 0.05, speed.f_82481_, 0.0);
                continue;
            }
            this.f_19853_.m_7106_((ParticleOptions)option, pos.f_82479_, pos.f_82480_, pos.f_82481_, speed.f_82479_, speed.f_82480_ + 0.05, speed.f_82481_);
        }
    }

    public int hashCode() {
        return super.hashCode();
    }

    public boolean equals(Object pObject) {
        return super.equals(pObject);
    }
}

