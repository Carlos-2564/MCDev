/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.nbt.CompoundTag
 *  net.minecraft.nbt.NbtUtils
 *  net.minecraft.nbt.Tag
 *  net.minecraft.network.syncher.EntityDataAccessor
 *  net.minecraft.network.syncher.EntityDataSerializer
 *  net.minecraft.network.syncher.EntityDataSerializers
 *  net.minecraft.network.syncher.SynchedEntityData
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundEvents
 *  net.minecraft.world.InteractionHand
 *  net.minecraft.world.InteractionResult
 *  net.minecraft.world.damagesource.DamageSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.Entity$MoveFunction
 *  net.minecraft.world.entity.EntitySelector
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.EntityType$Builder
 *  net.minecraft.world.entity.HasCustomInventoryScreen
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.MobCategory
 *  net.minecraft.world.entity.MoverType
 *  net.minecraft.world.entity.OwnableEntity
 *  net.minecraft.world.entity.ai.attributes.Attributes
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 */
package com.github.tartaricacid.touhoulittlemaid.entity.item;

import com.github.tartaricacid.touhoulittlemaid.api.entity.IBroomControl;
import com.github.tartaricacid.touhoulittlemaid.entity.item.AbstractEntityFromItem;
import com.github.tartaricacid.touhoulittlemaid.entity.item.control.BroomControlManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.init.InitItems;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.OpenPlayerInventoryMessage;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.HasCustomInventoryScreen;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class EntityBroom
extends AbstractEntityFromItem
implements OwnableEntity,
HasCustomInventoryScreen {
    public static final EntityType<EntityBroom> TYPE = EntityType.Builder.of(EntityBroom::new, (MobCategory)MobCategory.MISC).sized(1.375f, 0.5625f).clientTrackingRange(10).build("broom");
    private static final EntityDataAccessor<Optional<UUID>> OWNER_ID = SynchedEntityData.defineId(EntityBroom.class, (EntityDataSerializer)EntityDataSerializers.OPTIONAL_UUID);
    private static final String OWNER_UUID_TAG = "OwnerUUID";
    private final List<IBroomControl> broomControls;
    public boolean inPhysicalCheck = false;
    private AABB physicalBoundingBox = new AABB(Vec3.ZERO, Vec3.ZERO);

    public EntityBroom(EntityType<EntityBroom> entityType, Level worldIn) {
        super(entityType, worldIn);
        this.setNoGravity(true);
        this.broomControls = BroomControlManager.onBroomInit(this);
    }

    public EntityBroom(Level worldIn) {
        this(TYPE, worldIn);
    }

    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(OWNER_ID, Optional.empty());
    }

    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains(OWNER_UUID_TAG)) {
            this.setOwnerUUID(NbtUtils.loadUUID((Tag)Objects.requireNonNull(compound.get(OWNER_UUID_TAG))));
        }
    }

    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        ((Optional)this.entityData.get(OWNER_ID)).ifPresent(uuid -> compound.putUUID(OWNER_UUID_TAG, uuid));
    }

    protected AABB makeBoundingBox() {
        AABB aabb = super.makeBoundingBox();
        this.physicalBoundingBox = this.getPassengers().size() > 1 ? new AABB(aabb.minX, aabb.minY, aabb.minZ, aabb.maxX, aabb.maxY + 1.0, aabb.maxZ) : aabb;
        return aabb;
    }

    public void travel(Vec3 vec3) {
        Entity secondPassenger;
        LivingEntity entity = this.getControllingPassenger();
        Entity entity2 = secondPassenger = this.getPassengers().size() >= 2 ? (Entity)this.getPassengers().get(1) : null;
        if (entity instanceof Player) {
            Player player = (Player)entity;
            if (secondPassenger instanceof EntityMaid) {
                EntityMaid maid = (EntityMaid)secondPassenger;
                for (IBroomControl broomControl : this.broomControls) {
                    if (!broomControl.inControl(player, maid)) continue;
                    broomControl.travel(player, maid);
                    break;
                }
                this.move(MoverType.SELF, this.getDeltaMovement());
                return;
            }
        }
        if (!this.onGround()) {
            super.travel(new Vec3(0.0, (double)-0.3f, 0.0));
            return;
        }
        super.travel(vec3);
    }

    public float getRiddenSpeed(Player player) {
        return (float)player.getAttributeValue(Attributes.MOVEMENT_SPEED);
    }

    protected void pushEntities() {
        if (this.getPassengers().size() >= 2) {
            return;
        }
        if (!this.getPassengers().isEmpty() && !(this.getControllingPassenger() instanceof Player)) {
            return;
        }
        if (!this.level.isClientSide) {
            List list = this.level.getEntitiesOfClass(EntityMaid.class, this.getBoundingBox().expandTowards(0.5, 0.1, 0.5), this::canMaidRide);
            list.stream().findFirst().ifPresent(entity -> entity.startRiding((Entity)this));
        }
    }

    private boolean canMaidRide(EntityMaid maid) {
        if (maid.canBrainMoving() && !maid.isVehicle() && EntitySelector.pushableBy((Entity)this).test(maid)) {
            UUID maidOwnerUUID = maid.getOwnerUUID();
            UUID broomOwnerUUID = this.getOwnerUUID();
            if (maidOwnerUUID == null || broomOwnerUUID == null) {
                return false;
            }
            return maidOwnerUUID.equals(broomOwnerUUID);
        }
        return false;
    }

    protected void tickRidden(Player player, Vec3 travelVector) {
        Entity secondPassenger;
        this.fallDistance = 0.0f;
        if (!this.onGround()) {
            this.addDeltaMovement(new Vec3(0.0, 0.003 * Math.sin((double)this.tickCount * Math.PI / 18.0), 0.0));
        }
        Entity entity = secondPassenger = this.getPassengers().size() >= 2 ? (Entity)this.getPassengers().get(1) : null;
        if (secondPassenger instanceof EntityMaid) {
            EntityMaid maid = (EntityMaid)secondPassenger;
            for (IBroomControl broomControl : this.broomControls) {
                if (!broomControl.inControl(player, maid)) continue;
                broomControl.tickRot(player, maid);
                break;
            }
        } else {
            this.yBodyRot = this.yHeadRot = this.getYRot();
            this.yRotO = this.yHeadRot;
            this.setRot(player.getYRot(), player.getXRot());
        }
        super.tickRidden(player, travelVector);
    }

    public void setRot(float pYRot, float pXRot) {
        super.setRot(pYRot, pXRot);
    }

    protected void positionRider(Entity passenger, Entity.MoveFunction moveFunction) {
        if (this.hasPassenger(passenger)) {
            double yOffset;
            double xOffset = passenger instanceof EntityMaid ? -0.5 : 0.0;
            double d = yOffset = this.isRemoved() ? 0.01 : this.getPassengersRidingOffset() + passenger.getMyRidingOffset();
            if (this.getPassengers().size() > 1) {
                int passengerIndex = this.getPassengers().indexOf(passenger);
                xOffset = passengerIndex == 0 ? 0.35 : -0.35;
            }
            Vec3 offset = new Vec3(xOffset, yOffset, 0.0).yRot((float)((double)(-this.getYRot()) * Math.PI / 180.0 - 1.5707963267948966));
            moveFunction.accept(passenger, this.getX() + offset.x, this.getY() + offset.y, this.getZ() + offset.z);
        }
    }

    public InteractionResult interact(Player player, InteractionHand hand) {
        if (!(player.isDiscrete() || this.isPassenger() || this.getControllingPassenger() instanceof Player)) {
            if (this.getPassengers().size() > 1) {
                return InteractionResult.sidedSuccess((boolean)this.level.isClientSide);
            }
            if (!this.level.isClientSide) {
                player.startRiding((Entity)this);
            }
            return InteractionResult.sidedSuccess((boolean)this.level.isClientSide);
        }
        return super.interact(player, hand);
    }

    @Nullable
    public LivingEntity getControllingPassenger() {
        Entity entity = this.getFirstPassenger();
        if (entity instanceof Player) {
            Player player = (Player)entity;
            return player;
        }
        return null;
    }

    public void openCustomInventoryScreen(Player player) {
        if (!(player instanceof ServerPlayer)) {
            return;
        }
        ServerPlayer serverPlayer = (ServerPlayer)player;
        List passengers = this.getPassengers();
        boolean hasPlayer = false;
        EntityMaid maidOpen = null;
        for (int i = 0; i < Math.min(passengers.size(), 2); ++i) {
            EntityMaid maid;
            Entity entity = (Entity)passengers.get(i);
            if (entity.equals((Object)player)) {
                hasPlayer = true;
            }
            if (!(entity instanceof EntityMaid) || !(maid = (EntityMaid)entity).isOwnedBy((LivingEntity)player)) continue;
            maidOpen = maid;
        }
        if (hasPlayer) {
            if (maidOpen == null) {
                NetworkHandler.sendToClientPlayer(new OpenPlayerInventoryMessage(0), (Player)serverPlayer);
            } else {
                maidOpen.openMaidGui((Player)serverPlayer);
            }
        }
    }

    public boolean canBeCollidedWith() {
        return this.isAlive();
    }

    public boolean isPickable() {
        boolean hasPlayer = this.getPassengers().stream().anyMatch(e -> e instanceof Player);
        return hasPlayer ? false : super.isPickable();
    }

    protected boolean canAddPassenger(Entity entity) {
        return this.getPassengers().size() < 2;
    }

    public double getPassengersRidingOffset() {
        return 0.0;
    }

    @Override
    protected boolean canKillEntity(Player player) {
        return true;
    }

    @Override
    protected SoundEvent getHitSound() {
        return SoundEvents.WOOL_BREAK;
    }

    @Override
    protected Item getWithItem() {
        return (Item)InitItems.BROOM.get();
    }

    @Override
    protected ItemStack getKilledStack() {
        return new ItemStack((ItemLike)this.getWithItem());
    }

    public boolean causeFallDamage(float pFallDistance, float pMultiplier, DamageSource pSource) {
        return false;
    }

    protected void checkFallDamage(double pY, boolean pOnGround, BlockState pState, BlockPos pPos) {
        this.resetFallDistance();
    }

    @Nullable
    public UUID getOwnerUUID() {
        return ((Optional)this.entityData.get(OWNER_ID)).orElse(null);
    }

    public void setOwnerUUID(@Nullable UUID uuid) {
        this.entityData.set(OWNER_ID, Optional.ofNullable(uuid));
    }

    public AABB getPhysicalBoundingBox() {
        return this.physicalBoundingBox;
    }
}

