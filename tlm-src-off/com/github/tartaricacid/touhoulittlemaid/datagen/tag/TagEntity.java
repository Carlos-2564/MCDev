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
        return TagKey.create((ResourceKey)Registries.ENTITY_TYPE, (ResourceLocation)new ResourceLocation("touhou_little_maid", name));
    }

    private static TagKey<EntityType<?>> createTagKey(ResourceLocation id) {
        return TagKey.create((ResourceKey)Registries.ENTITY_TYPE, (ResourceLocation)id);
    }

    public void addTags(HolderLookup.Provider lookupProvider) {
        this.tag(EntityTypeTags.IMPACT_PROJECTILES).add((Object)((EntityType)InitEntities.DANMAKU.get()));
        this.tag(EntityTypeTags.POWDER_SNOW_WALKABLE_MOBS).add((Object)((EntityType)InitEntities.FAIRY.get()));
        this.tag(EntityTypeTags.FREEZE_IMMUNE_ENTITY_TYPES).add((Object)((EntityType)InitEntities.FAIRY.get()));
        this.tag(EntityTypeTags.FALL_DAMAGE_IMMUNE).add((Object)((EntityType)InitEntities.FAIRY.get()));
        this.tag(MAID_FAIRY_ATTACK_GOAL).add((Object)EntityType.IRON_GOLEM).addOptional(this.id("guardvillagers:guard")).addOptional(this.id("earthtojavamobs:furnace_golem")).addOptional(this.id("earthmobsmod:furnace_golem")).addOptional(this.id("mutantmonsters:mutant_snow_golem")).addOptional(this.id("alexscaves:gingerbread_man")).addOptional(this.id("alexsmobs:bunfungus"));
        this.tag(MAID_VEHICLE_ROTATE_BLOCKLIST).addOptional(this.id("create:carriage_contraption")).addOptional(this.id("create:seat"));
        this.tag(MOB_IMPRISONMENT_TOOL_BLACKLIST).add((Object)((EntityType)InitEntities.MAID.get()));
        this.tag(IMMUNE_TO_GORGON_STONE).add((Object)((EntityType)InitEntities.MAID.get()));
    }

    private ResourceLocation id(String name) {
        return new ResourceLocation(name);
    }
}

