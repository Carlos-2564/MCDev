/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.HolderLookup$Provider
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.data.PackOutput
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.EntityTypeTags
 *  net.minecraft.tags.TagKey
 *  net.minecraft.world.entity.EntityType
 *  net.minecraftforge.common.data.ExistingFileHelper
 *  net.minecraftforge.common.data.ForgeEntityTypeTagsProvider
 */
package com.github.tartaricacid.touhoulittlemaid.datagen.tag;

import com.github.tartaricacid.touhoulittlemaid.init.InitEntities;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ForgeEntityTypeTagsProvider;

public class TagEntity
extends ForgeEntityTypeTagsProvider {
    public static TagKey<EntityType<?>> MAID_FAIRY_ATTACK_GOAL = TagEntity.createTagKey("maid_fairy_attack_goal");
    public static TagKey<EntityType<?>> MAID_VEHICLE_ROTATE_BLOCKLIST = TagEntity.createTagKey("maid_vehicle_rotate_blocklist");
    public static final TagKey<EntityType<?>> MOB_IMPRISONMENT_TOOL_BLACKLIST = TagEntity.createTagKey(new ResourceLocation("industrialforegoing:mob_imprisonment_tool_blacklist"));
    public static final TagKey<EntityType<?>> IMMUNE_TO_GORGON_STONE = TagEntity.createTagKey(new ResourceLocation("iceandfire:immune_to_gorgon_stone"));

    public TagEntity(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, existingFileHelper);
    }

    private static TagKey<EntityType<?>> createTagKey(String name) {
        return TagKey.m_203882_((ResourceKey)Registries.f_256939_, (ResourceLocation)new ResourceLocation("touhou_little_maid", name));
    }

    private static TagKey<EntityType<?>> createTagKey(ResourceLocation id) {
        return TagKey.m_203882_((ResourceKey)Registries.f_256939_, (ResourceLocation)id);
    }

    public void m_6577_(HolderLookup.Provider lookupProvider) {
        this.m_206424_(EntityTypeTags.f_13124_).m_255245_((Object)((EntityType)InitEntities.DANMAKU.get()));
        this.m_206424_(EntityTypeTags.f_144291_).m_255245_((Object)((EntityType)InitEntities.FAIRY.get()));
        this.m_206424_(EntityTypeTags.f_144294_).m_255245_((Object)((EntityType)InitEntities.FAIRY.get()));
        this.m_206424_(EntityTypeTags.f_273841_).m_255245_((Object)((EntityType)InitEntities.FAIRY.get()));
        this.m_206424_(MAID_FAIRY_ATTACK_GOAL).m_255245_((Object)EntityType.f_20460_).m_176839_(this.id("guardvillagers:guard")).m_176839_(this.id("earthtojavamobs:furnace_golem")).m_176839_(this.id("earthmobsmod:furnace_golem")).m_176839_(this.id("mutantmonsters:mutant_snow_golem")).m_176839_(this.id("alexscaves:gingerbread_man")).m_176839_(this.id("alexsmobs:bunfungus"));
        this.m_206424_(MAID_VEHICLE_ROTATE_BLOCKLIST).m_176839_(this.id("create:carriage_contraption")).m_176839_(this.id("create:seat"));
        this.m_206424_(MOB_IMPRISONMENT_TOOL_BLACKLIST).m_255245_((Object)((EntityType)InitEntities.MAID.get()));
        this.m_206424_(IMMUNE_TO_GORGON_STONE).m_255245_((Object)((EntityType)InitEntities.MAID.get()));
    }

    private ResourceLocation id(String name) {
        return new ResourceLocation(name);
    }
}

