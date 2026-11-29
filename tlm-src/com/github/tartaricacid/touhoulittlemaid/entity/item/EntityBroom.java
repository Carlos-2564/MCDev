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
    public static final EntityType<EntityBroom> TYPE = EntityType.Builder.m_20704_(EntityBroom::new, (MobCategory)MobCategory.MISC).m_20699_(1.375f, 0.5625f).m_20702_(10).m_20712_("broom");
    private static final EntityDataAccessor<Optional<UUID>> OWNER_ID = SynchedEntityData.m_135353_(EntityBroom.class, (EntityDataSerializer)EntityDataSerializers.f_135041_);
    private static final String OWNER_UUID_TAG = "OwnerUUID";
    private final List<IBroomControl> broomControls;
    public boolean inPhysicalCheck = false;
    private AABB physicalBoundingBox = new AABB(Vec3.f_82478_, Vec3.f_82478_);

    public EntityBroom(EntityType<EntityBroom> entityType, Level worldIn) {
        super(entityType, worldIn);
        this.m_20242_(true);
        this.broomControls = BroomControlManager.onBroomInit(this);
    }

    public EntityBroom(Level worldIn) {
        this(TYPE, worldIn);
    }

    protected void m_8097_() {
        super.m_8097_();
        this.f_19804_.m_135372_(OWNER_ID, Optional.empty());
    }

    public void m_7378_(CompoundTag compound) {
        super.m_7378_(compound);
        if (compound.m_128441_(OWNER_UUID_TAG)) {
            this.setOwnerUUID(NbtUtils.m_129233_((Tag)Objects.requireNonNull(compound.m_128423_(OWNER_UUID_TAG))));
        }
    }

    public void m_7380_(CompoundTag compound) {
        super.m_7380_(compound);
        ((Optional)this.f_19804_.m_135370_(OWNER_ID)).ifPresent(uuid -> compound.m_128362_(OWNER_UUID_TAG, uuid));
    }

    protected AABB m_142242_() {
        AABB aabb = super.m_142242_();
        this.physicalBoundingBox = this.m_20197_().size() > 1 ? new AABB(aabb.f_82288_, aabb.f_82289_, aabb.f_82290_, aabb.f_82291_, aabb.f_82292_ + 1.0, aabb.f_82293_) : aabb;
        return aabb;
    }

    public void m_7023_(Vec3 vec3) {
        Entity secondPassenger;
        LivingEntity entity = this.m_6688_();
        Entity entity2 = secondPassenger = this.m_20197_().size() >= 2 ? (Entity)this.m_20197_().get(1) : null;
        if (entity instanceof Player) {
            Player player = (Player)entity;
            if (secondPassenger instanceof EntityMaid) {
                EntityMaid maid = (EntityMaid)secondPassenger;
                for (IBroomControl broomControl : this.broomControls) {
                    if (!broomControl.inControl(player, maid)) continue;
                    broomControl.travel(player, maid);
                    break;
                }
                this.m_6478_(MoverType.SELF, this.m_20184_());
                return;
            }
        }
        if (!this.m_20096_()) {
            super.m_7023_(new Vec3(0.0, (double)-0.3f, 0.0));
            return;
        }
        super.m_7023_(vec3);
    }

    public float m_245547_(Player player) {
        return (float)player.m_21133_(Attributes.f_22279_);
    }

    protected void m_6138_() {
        if (this.m_20197_().size() >= 2) {
            return;
        }
        if (!this.m_20197_().isEmpty() && !(this.m_6688_() instanceof Player)) {
            return;
        }
        if (!this.f_19853_.f_46443_) {
            List list = this.f_19853_.m_6443_(EntityMaid.class, this.m_20191_().m_82363_(0.5, 0.1, 0.5), this::canMaidRide);
            list.stream().findFirst().ifPresent(entity -> entity.m_20329_((Entity)this));
        }
    }

    private boolean canMaidRide(EntityMaid maid) {
        if (maid.canBrainMoving() && !maid.m_20160_() && EntitySelector.m_20421_((Entity)this).test(maid)) {
            UUID maidOwnerUUID = maid.m_21805_();
            UUID broomOwnerUUID = this.m_21805_();
            if (maidOwnerUUID == null || broomOwnerUUID == null) {
                return false;
            }
            return maidOwnerUUID.equals(broomOwnerUUID);
        }
        return false;
    }

    protected void m_274498_(Player player, Vec3 travelVector) {
        Entity secondPassenger;
        this.f_19789_ = 0.0f;
        if (!this.m_20096_()) {
            this.m_246865_(new Vec3(0.0, 0.003 * Math.sin((double)this.f_19797_ * Math.PI / 18.0), 0.0));
        }
        Entity entity = secondPassenger = this.m_20197_().size() >= 2 ? (Entity)this.m_20197_().get(1) : null;
        if (secondPassenger instanceof EntityMaid) {
            EntityMaid maid = (EntityMaid)secondPassenger;
            for (IBroomControl broomControl : this.broomControls) {
                if (!broomControl.inControl(player, maid)) continue;
                broomControl.tickRot(player, maid);
                break;
            }
        } else {
            this.f_20883_ = this.f_20885_ = this.m_146908_();
            this.f_19859_ = this.f_20885_;
            this.m_19915_(player.m_146908_(), player.m_146909_());
        }
        super.m_274498_(player, travelVector);
    }

    public void m_19915_(float pYRot, float pXRot) {
        super.m_19915_(pYRot, pXRot);
    }

    protected void m_19956_(Entity passenger, Entity.MoveFunction moveFunction) {
        if (this.m_20363_(passenger)) {
            double yOffset;
            double xOffset = passenger instanceof EntityMaid ? -0.5 : 0.0;
            double d = yOffset = this.m_213877_() ? 0.01 : this.m_6048_() + passenger.m_6049_();
            if (this.m_20197_().size() > 1) {
                int passengerIndex = this.m_20197_().indexOf(passenger);
                xOffset = passengerIndex == 0 ? 0.35 : -0.35;
            }
            Vec3 offset = new Vec3(xOffset, yOffset, 0.0).m_82524_((float)((double)(-this.m_146908_()) * Math.PI / 180.0 - 1.5707963267948966));
            moveFunction.m_20372_(passenger, this.m_20185_() + offset.f_82479_, this.m_20186_() + offset.f_82480_, this.m_20189_() + offset.f_82481_);
        }
    }

    public InteractionResult m_6096_(Player player, InteractionHand hand) {
        if (!(player.m_20163_() || this.m_20159_() || this.m_6688_() instanceof Player)) {
            if (this.m_20197_().size() > 1) {
                return InteractionResult.m_19078_((boolean)this.f_19853_.f_46443_);
            }
            if (!this.f_19853_.f_46443_) {
                player.m_20329_((Entity)this);
            }
            return InteractionResult.m_19078_((boolean)this.f_19853_.f_46443_);
        }
        return super.m_6096_(player, hand);
    }

    @Nullable
    public LivingEntity m_6688_() {
        Entity entity = this.m_146895_();
        if (entity instanceof Player) {
            Player player = (Player)entity;
            return player;
        }
        return null;
    }

    public void m_213583_(Player player) {
        if (!(player instanceof ServerPlayer)) {
            return;
        }
        ServerPlayer serverPlayer = (ServerPlayer)player;
        List passengers = this.m_20197_();
        boolean hasPlayer = false;
        EntityMaid maidOpen = null;
        for (int i = 0; i < Math.min(passengers.size(), 2); ++i) {
            EntityMaid maid;
            Entity entity = (Entity)passengers.get(i);
            if (entity.equals((Object)player)) {
                hasPlayer = true;
            }
            if (!(entity instanceof EntityMaid) || !(maid = (EntityMaid)entity).m_21830_((LivingEntity)player)) continue;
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

    public boolean m_5829_() {
        return this.m_6084_();
    }

    public boolean m_6087_() {
        boolean hasPlayer = this.m_20197_().stream().anyMatch(e -> e instanceof Player);
        return hasPlayer ? false : super.m_6087_();
    }

    protected boolean m_7310_(Entity entity) {
        return this.m_20197_().size() < 2;
    }

    public double m_6048_() {
        return 0.0;
    }

    @Override
    protected boolean canKillEntity(Player player) {
        return true;
    }

    @Override
    protected SoundEvent getHitSound() {
        return SoundEvents.f_12639_;
    }

    @Override
    protected Item getWithItem() {
        return (Item)InitItems.BROOM.get();
    }

    @Override
    protected ItemStack getKilledStack() {
        return new ItemStack((ItemLike)this.getWithItem());
    }

    public boolean m_142535_(float pFallDistance, float pMultiplier, DamageSource pSource) {
        return false;
    }

    protected void m_7840_(double pY, boolean pOnGround, BlockState pState, BlockPos pPos) {
        this.m_183634_();
    }

    @Nullable
    public UUID m_21805_() {
        return ((Optional)this.f_19804_.m_135370_(OWNER_ID)).orElse(null);
    }

    public void setOwnerUUID(@Nullable UUID uuid) {
        this.f_19804_.m_135381_(OWNER_ID, Optional.ofNullable(uuid));
    }

    public AABB getPhysicalBoundingBox() {
        return this.physicalBoundingBox;
    }
}

