/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nonnull
 *  javax.annotation.Nullable
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.util.Mth
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityType$Builder
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.MobCategory
 *  net.minecraft.world.entity.TamableAnimal
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.phys.AABB
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.api.distmarker.OnlyIn
 *  net.minecraftforge.fml.util.thread.EffectiveSide
 */
package com.github.tartaricacid.touhoulittlemaid.entity.item;

import com.github.tartaricacid.touhoulittlemaid.client.entity.GeckoChairEntity;
import com.github.tartaricacid.touhoulittlemaid.client.model.bedrock.BedrockModel;
import com.github.tartaricacid.touhoulittlemaid.client.resource.CustomPackLoader;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.ChairConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.item.AbstractEntityFromItem;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.item.ItemChair;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.OpenChairGuiMessage;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.fml.util.thread.EffectiveSide;

public class EntityChair
extends AbstractEntityFromItem {
    public static final EntityType<EntityChair> TYPE = EntityType.Builder.of(EntityChair::new, (MobCategory)MobCategory.MISC).sized(0.875f, 0.5f).clientTrackingRange(10).build("chair");
    private static final EntityDataAccessor<String> MODEL_ID = SynchedEntityData.defineId(EntityChair.class, (EntityDataSerializer)EntityDataSerializers.STRING);
    private static final EntityDataAccessor<Float> MOUNTED_HEIGHT = SynchedEntityData.defineId(EntityChair.class, (EntityDataSerializer)EntityDataSerializers.FLOAT);
    private static final EntityDataAccessor<Boolean> TAMEABLE_CAN_RIDE = SynchedEntityData.defineId(EntityChair.class, (EntityDataSerializer)EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Optional<UUID>> OWNER_UUID = SynchedEntityData.defineId(EntityChair.class, (EntityDataSerializer)EntityDataSerializers.OPTIONAL_UUID);
    private static final String MODEL_ID_TAG = "ModelId";
    private static final String MOUNTED_HEIGHT_TAG = "MountedHeight";
    private static final String TAMEABLE_CAN_RIDE_TAG = "TameableCanRide";
    private static final String OWNER_UUID_TAG = "OwnerUUID";
    private static final String DEFAULT_MODEL_ID = "touhou_little_maid:cushion";
    @OnlyIn(value=Dist.CLIENT)
    private GeckoChairEntity animatable;

    protected EntityChair(EntityType<EntityChair> type, Level worldIn) {
        super(type, worldIn);
        if (worldIn.isClientSide()) {
            this.animatable = new GeckoChairEntity(this);
        }
    }

    public EntityChair(Level worldIn) {
        this(TYPE, worldIn);
    }

    public EntityChair(Level worldIn, double x, double y, double z, float yaw) {
        this(TYPE, worldIn);
        this.setPos(x, y, z);
        this.setRot(yaw, 0.0f);
    }

    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(MODEL_ID, (Object)DEFAULT_MODEL_ID);
        this.entityData.define(MOUNTED_HEIGHT, (Object)Float.valueOf(0.0f));
        this.entityData.define(TAMEABLE_CAN_RIDE, (Object)true);
        this.entityData.define(OWNER_UUID, Optional.empty());
    }

    protected void pushEntities() {
        if (!this.isTameableCanRide()) {
            return;
        }
        if (!this.level.isClientSide) {
            List list = this.level.getEntitiesOfClass(TamableAnimal.class, this.getBoundingBox().expandTowards(0.0, 0.5, 0.0), e -> !e.isInSittingPose() && !e.isPassenger() && e.getPassengers().isEmpty());
            list.stream().findFirst().ifPresent(entity -> entity.startRiding((Entity)this));
        }
    }

    public boolean isPickable() {
        return !EffectiveSide.get().isServer();
    }

    public InteractionResult interact(Player player, InteractionHand hand) {
        if (player.isShiftKeyDown()) {
            if (player.getItemInHand(hand).interactLivingEntity(player, (LivingEntity)this, hand).consumesAction()) {
                return InteractionResult.SUCCESS;
            }
            if (!this.level.isClientSide) {
                NetworkHandler.sendToClientPlayer(new OpenChairGuiMessage(this.getId()), player);
            }
        } else if (!this.level.isClientSide && this.getPassengers().isEmpty() && !player.isPassenger()) {
            player.startRiding((Entity)this);
        }
        return InteractionResult.SUCCESS;
    }

    @Nonnull
    @OnlyIn(value=Dist.CLIENT)
    public AABB getBoundingBoxForCulling() {
        BedrockModel model = CustomPackLoader.CHAIR_MODELS.getModel(this.getModelId()).orElse(null);
        if (model == null) {
            return super.getBoundingBoxForCulling();
        }
        return model.getRenderBoundingBox().move(this.position());
    }

    public double getPassengersRidingOffset() {
        return this.getMountedHeight();
    }

    @Override
    protected boolean canKillEntity(Player player) {
        if (((Boolean)ChairConfig.CHAIR_CAN_DESTROYED_BY_ANYONE.get()).booleanValue()) {
            return true;
        }
        return this.getOwnerUUID().map(uuid -> player.getUUID().equals(uuid)).orElse(true);
    }

    @Override
    protected SoundEvent getHitSound() {
        return SoundEvents.WOOL_BREAK;
    }

    @Override
    protected Item getWithItem() {
        return (Item)InitItems.CHAIR.get();
    }

    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains(MODEL_ID_TAG, 8)) {
            this.setModelId(compound.getString(MODEL_ID_TAG));
        }
        if (compound.contains(MOUNTED_HEIGHT_TAG, 5)) {
            this.setMountedHeight(compound.getFloat(MOUNTED_HEIGHT_TAG));
        }
        if (compound.contains(TAMEABLE_CAN_RIDE_TAG, 1)) {
            this.setTameableCanRide(compound.getBoolean(TAMEABLE_CAN_RIDE_TAG));
        }
        if (compound.contains(OWNER_UUID_TAG)) {
            this.setOwnerUUID(NbtUtils.loadUUID((Tag)Objects.requireNonNull(compound.get(OWNER_UUID_TAG))));
        }
    }

    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putString(MODEL_ID_TAG, this.getModelId());
        compound.putFloat(MOUNTED_HEIGHT_TAG, this.getMountedHeight());
        compound.putBoolean(TAMEABLE_CAN_RIDE_TAG, this.isTameableCanRide());
        this.getOwnerUUID().ifPresent(uuid -> compound.putUUID(OWNER_UUID_TAG, uuid));
    }

    @Nullable
    public LivingEntity getControllingPassenger() {
        Entity firstPassenger = this.getFirstPassenger();
        if (firstPassenger instanceof LivingEntity) {
            LivingEntity livingEntity = (LivingEntity)firstPassenger;
            return livingEntity;
        }
        return super.getControllingPassenger();
    }

    public String getModelId() {
        return (String)this.entityData.get(MODEL_ID);
    }

    public void setModelId(String modelId) {
        this.entityData.set(MODEL_ID, (Object)modelId);
    }

    public float getMountedHeight() {
        return ((Float)this.entityData.get(MOUNTED_HEIGHT)).floatValue();
    }

    public void setMountedHeight(float height) {
        height = Mth.clamp((float)height, (float)-0.5f, (float)2.5f);
        this.entityData.set(MOUNTED_HEIGHT, (Object)Float.valueOf(height));
    }

    public boolean isTameableCanRide() {
        return (Boolean)this.entityData.get(TAMEABLE_CAN_RIDE);
    }

    public void setTameableCanRide(boolean canRide) {
        this.entityData.set(TAMEABLE_CAN_RIDE, (Object)canRide);
    }

    public Optional<UUID> getOwnerUUID() {
        return (Optional)this.entityData.get(OWNER_UUID);
    }

    public void setOwnerUUID(@Nullable UUID uuid) {
        this.entityData.set(OWNER_UUID, Optional.ofNullable(uuid));
    }

    public void setOwner(@Nullable Player player) {
        if (player != null) {
            this.setOwnerUUID(player.getUUID());
        }
    }

    public boolean hasPassenger() {
        return !this.getPassengers().isEmpty();
    }

    public float getPassengerYaw() {
        if (!this.getPassengers().isEmpty()) {
            return ((Entity)this.getPassengers().get(0)).getYRot();
        }
        return 0.0f;
    }

    public float getYaw() {
        return this.getYRot();
    }

    public float getPassengerPitch() {
        if (!this.getPassengers().isEmpty()) {
            return ((Entity)this.getPassengers().get(0)).getXRot();
        }
        return 0.0f;
    }

    @Deprecated
    public int getDim() {
        ResourceKey dim = this.level.dimension();
        if (dim.equals((Object)Level.OVERWORLD)) {
            return 0;
        }
        if (dim.equals((Object)Level.NETHER)) {
            return -1;
        }
        if (dim.equals((Object)Level.END)) {
            return 1;
        }
        return 0;
    }

    @Override
    protected ItemStack getKilledStack() {
        return ItemChair.setData(((Item)InitItems.CHAIR.get()).getDefaultInstance(), new ItemChair.Data(this.getModelId(), this.getMountedHeight(), this.isTameableCanRide(), this.isNoGravity()));
    }

    @OnlyIn(value=Dist.CLIENT)
    public GeckoChairEntity getAnimatableEntity() {
        return this.animatable;
    }
}

