/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraftforge.registries.DeferredRegister
 *  net.minecraftforge.registries.ForgeRegistries
 *  net.minecraftforge.registries.IForgeRegistry
 *  net.minecraftforge.registries.RegistryObject
 */
package com.github.tartaricacid.touhoulittlemaid.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.RegistryObject;

public final class InitSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create((IForgeRegistry)ForgeRegistries.SOUND_EVENTS, (String)"touhou_little_maid");
    public static final RegistryObject<SoundEvent> MAID_IDLE = InitSounds.registerSound("maid.mode.idle");
    public static final RegistryObject<SoundEvent> MAID_ATTACK = InitSounds.registerSound("maid.mode.attack");
    public static final RegistryObject<SoundEvent> MAID_RANGE_ATTACK = InitSounds.registerSound("maid.mode.range_attack");
    public static final RegistryObject<SoundEvent> MAID_DANMAKU_ATTACK = InitSounds.registerSound("maid.mode.danmaku_attack");
    public static final RegistryObject<SoundEvent> MAID_FARM = InitSounds.registerSound("maid.mode.farm");
    public static final RegistryObject<SoundEvent> MAID_FEED = InitSounds.registerSound("maid.mode.feed");
    public static final RegistryObject<SoundEvent> MAID_SHEARS = InitSounds.registerSound("maid.mode.shears");
    public static final RegistryObject<SoundEvent> MAID_MILK = InitSounds.registerSound("maid.mode.milk");
    public static final RegistryObject<SoundEvent> MAID_REMOVE_SNOW = InitSounds.registerSound("maid.mode.snow");
    public static final RegistryObject<SoundEvent> MAID_TORCH = InitSounds.registerSound("maid.mode.torch");
    public static final RegistryObject<SoundEvent> MAID_FEED_ANIMAL = InitSounds.registerSound("maid.mode.feed_animal");
    public static final RegistryObject<SoundEvent> MAID_EXTINGUISHING = InitSounds.registerSound("maid.mode.extinguishing");
    public static final RegistryObject<SoundEvent> MAID_BREAK = InitSounds.registerSound("maid.mode.break");
    public static final RegistryObject<SoundEvent> MAID_FURNACE = InitSounds.registerSound("maid.mode.furnace");
    public static final RegistryObject<SoundEvent> MAID_BREWING = InitSounds.registerSound("maid.mode.brewing");
    public static final RegistryObject<SoundEvent> MAID_FIND_TARGET = InitSounds.registerSound("maid.ai.find_target");
    public static final RegistryObject<SoundEvent> MAID_HURT = InitSounds.registerSound("maid.ai.hurt");
    public static final RegistryObject<SoundEvent> MAID_HURT_FIRE = InitSounds.registerSound("maid.ai.hurt_fire");
    public static final RegistryObject<SoundEvent> MAID_PLAYER = InitSounds.registerSound("maid.ai.hurt_player");
    public static final RegistryObject<SoundEvent> MAID_TAMED = InitSounds.registerSound("maid.ai.tamed");
    public static final RegistryObject<SoundEvent> MAID_ITEM_GET = InitSounds.registerSound("maid.ai.item_get");
    public static final RegistryObject<SoundEvent> MAID_DEATH = InitSounds.registerSound("maid.ai.death");
    public static final RegistryObject<SoundEvent> GAME_WIN = InitSounds.registerSound("maid.ai.game_win");
    public static final RegistryObject<SoundEvent> GAME_LOST = InitSounds.registerSound("maid.ai.game_lost");
    public static final RegistryObject<SoundEvent> MAID_HOT = InitSounds.registerSound("maid.environment.hot");
    public static final RegistryObject<SoundEvent> MAID_COLD = InitSounds.registerSound("maid.environment.cold");
    public static final RegistryObject<SoundEvent> MAID_RAIN = InitSounds.registerSound("maid.environment.rain");
    public static final RegistryObject<SoundEvent> MAID_SNOW = InitSounds.registerSound("maid.environment.snow");
    public static final RegistryObject<SoundEvent> MAID_MORNING = InitSounds.registerSound("maid.environment.morning");
    public static final RegistryObject<SoundEvent> MAID_NIGHT = InitSounds.registerSound("maid.environment.night");
    public static final RegistryObject<SoundEvent> MAID_CREDIT = InitSounds.registerSound("maid.credit");
    public static final RegistryObject<SoundEvent> MAID_AI_CHAT = InitSounds.registerSound("maid.ai_chat");
    public static final RegistryObject<SoundEvent> CAMERA_USE = InitSounds.registerSound("item.camera_use");
    public static final RegistryObject<SoundEvent> ALTAR_CRAFT = InitSounds.registerSound("block.altar_craft");
    public static final RegistryObject<SoundEvent> GOMOKU = InitSounds.registerSound("block.gomoku");
    public static final RegistryObject<SoundEvent> GOMOKU_RESET = InitSounds.registerSound("block.gomoku_reset");
    public static final RegistryObject<SoundEvent> BOX_OPEN = InitSounds.registerSound("entity.box");
    public static final RegistryObject<SoundEvent> COMPASS_POINT = InitSounds.registerSound("item.compass");
    public static final RegistryObject<SoundEvent> FAIRY_AMBIENT = InitSounds.registerSound("entity.fairy.ambient");
    public static final RegistryObject<SoundEvent> FAIRY_DEATH = InitSounds.registerSound("entity.fairy.death");
    public static final RegistryObject<SoundEvent> FAIRY_HURT = InitSounds.registerSound("entity.fairy.hurt");
    public static final RegistryObject<SoundEvent> RECORDING_START = InitSounds.registerSound("ui.recording_start");
    public static final RegistryObject<SoundEvent> RECORDING_END = InitSounds.registerSound("ui.recording_end");

    private static RegistryObject<SoundEvent> registerSound(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createFixedRangeEvent((ResourceLocation)new ResourceLocation("touhou_little_maid", name), (float)16.0f));
    }
}

