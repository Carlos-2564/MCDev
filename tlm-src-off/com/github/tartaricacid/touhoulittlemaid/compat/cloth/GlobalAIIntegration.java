/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  me.shedaniel.clothconfig2.api.AbstractConfigListEntry
 *  me.shedaniel.clothconfig2.api.ConfigBuilder
 *  me.shedaniel.clothconfig2.api.ConfigCategory
 *  me.shedaniel.clothconfig2.api.ConfigEntryBuilder
 *  me.shedaniel.clothconfig2.gui.entries.DropdownBoxEntry$DefaultSelectionCellCreator
 *  me.shedaniel.clothconfig2.gui.entries.DropdownBoxEntry$SelectionCellCreator
 *  me.shedaniel.clothconfig2.impl.builders.SubCategoryBuilder
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.resources.language.LanguageInfo
 *  net.minecraft.network.chat.Component
 *  net.minecraftforge.common.ForgeConfigSpec$BooleanValue
 *  net.minecraftforge.common.ForgeConfigSpec$IntValue
 */
package com.github.tartaricacid.touhoulittlemaid.compat.cloth;

import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTApiType;
import com.github.tartaricacid.touhoulittlemaid.client.sound.record.MicrophoneManager;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.AIConfig;
import java.util.SortedMap;
import me.shedaniel.clothconfig2.api.AbstractConfigListEntry;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import me.shedaniel.clothconfig2.gui.entries.DropdownBoxEntry;
import me.shedaniel.clothconfig2.impl.builders.SubCategoryBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.language.LanguageInfo;
import net.minecraft.network.chat.Component;
import net.minecraftforge.common.ForgeConfigSpec;

public class GlobalAIIntegration {
    public static void aiChat(ConfigBuilder root, ConfigEntryBuilder entryBuilder) {
        ConfigCategory aiChat = root.getOrCreateCategory((Component)Component.translatable((String)"config.touhou_little_maid.global_ai"));
        GlobalAIIntegration.llmConfig(entryBuilder, aiChat);
        GlobalAIIntegration.ttsConfig(entryBuilder, aiChat);
        GlobalAIIntegration.sttConfig(entryBuilder, aiChat);
    }

    private static void sttConfig(ConfigEntryBuilder entryBuilder, ConfigCategory aiChat) {
        SubCategoryBuilder builder = entryBuilder.startSubCategory((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.stt"));
        builder.setExpanded(true);
        builder.add((AbstractConfigListEntry)entryBuilder.startBooleanToggle((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.stt_enable"), ((Boolean)AIConfig.STT_ENABLED.get()).booleanValue()).setDefaultValue(true).setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.stt_enable.tooltip")}).setSaveConsumer(arg_0 -> ((ForgeConfigSpec.BooleanValue)AIConfig.STT_ENABLED).set(arg_0)).build());
        builder.add((AbstractConfigListEntry)entryBuilder.startEnumSelector((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.stt_type"), STTApiType.class, (Enum)((STTApiType)((Object)AIConfig.STT_TYPE.get()))).setDefaultValue((Enum)STTApiType.PLAYER2).setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.stt_type.tooltip")}).setSaveConsumer(arg_0 -> AIConfig.STT_TYPE.set(arg_0)).build());
        builder.add((AbstractConfigListEntry)entryBuilder.startSelector((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.stt_microphone"), (Object[])MicrophoneManager.getAllMicrophoneName(), (Object)((String)AIConfig.STT_MICROPHONE.get())).setDefaultValue((Object)"").setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.stt_microphone.tooltip")}).setSaveConsumer(arg_0 -> AIConfig.STT_MICROPHONE.set(arg_0)).build());
        builder.add((AbstractConfigListEntry)entryBuilder.startIntSlider((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.maid_can_chat_distance"), ((Integer)AIConfig.MAID_CAN_CHAT_DISTANCE.get()).intValue(), 1, 256).setDefaultValue(12).setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.maid_can_chat_distance.tooltip")}).setSaveConsumer(arg_0 -> ((ForgeConfigSpec.IntValue)AIConfig.MAID_CAN_CHAT_DISTANCE).set(arg_0)).build());
        builder.add((AbstractConfigListEntry)entryBuilder.startStrField((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.stt_proxy_address"), (String)AIConfig.STT_PROXY_ADDRESS.get()).setDefaultValue("").setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.stt_proxy_address.tooltip")}).setSaveConsumer(arg_0 -> AIConfig.STT_PROXY_ADDRESS.set(arg_0)).build());
        aiChat.addEntry((AbstractConfigListEntry)builder.build());
    }

    private static void ttsConfig(ConfigEntryBuilder entryBuilder, ConfigCategory aiChat) {
        SubCategoryBuilder builder = entryBuilder.startSubCategory((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.tts"));
        builder.setExpanded(true);
        builder.add((AbstractConfigListEntry)entryBuilder.startBooleanToggle((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.tts_enable"), ((Boolean)AIConfig.TTS_ENABLED.get()).booleanValue()).setDefaultValue(true).setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.tts_enable.tooltip")}).setSaveConsumer(arg_0 -> ((ForgeConfigSpec.BooleanValue)AIConfig.TTS_ENABLED).set(arg_0)).build());
        builder.add((AbstractConfigListEntry)entryBuilder.startStrField((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.tts_proxy_address"), (String)AIConfig.TTS_PROXY_ADDRESS.get()).setDefaultValue("").setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.tts_proxy_address.tooltip")}).setSaveConsumer(arg_0 -> AIConfig.TTS_PROXY_ADDRESS.set(arg_0)).build());
        SortedMap languages = Minecraft.getInstance().getLanguageManager().getLanguages();
        builder.add((AbstractConfigListEntry)entryBuilder.startStringDropdownMenu((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.tts_language"), (String)AIConfig.TTS_LANGUAGE.get(), Component::literal, GlobalAIIntegration.cell(languages)).setSelections(languages.keySet()).setDefaultValue((Object)"en_us").setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.tts_language.tooltip")}).setSaveConsumer(info -> AIConfig.TTS_LANGUAGE.set(info)).build());
        aiChat.addEntry((AbstractConfigListEntry)builder.build());
    }

    private static void llmConfig(ConfigEntryBuilder entryBuilder, ConfigCategory aiChat) {
        SubCategoryBuilder builder = entryBuilder.startSubCategory((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.llm"));
        builder.setExpanded(true);
        builder.add((AbstractConfigListEntry)entryBuilder.startBooleanToggle((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.llm_enable"), ((Boolean)AIConfig.LLM_ENABLED.get()).booleanValue()).setDefaultValue(true).setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.llm_enable.tooltip")}).setSaveConsumer(arg_0 -> ((ForgeConfigSpec.BooleanValue)AIConfig.LLM_ENABLED).set(arg_0)).build());
        builder.add((AbstractConfigListEntry)entryBuilder.startBooleanToggle((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.auto_gen_setting_enabled"), ((Boolean)AIConfig.AUTO_GEN_SETTING_ENABLED.get()).booleanValue()).setDefaultValue(true).setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.auto_gen_setting_enabled.tooltip")}).setSaveConsumer(arg_0 -> ((ForgeConfigSpec.BooleanValue)AIConfig.AUTO_GEN_SETTING_ENABLED).set(arg_0)).build());
        builder.add((AbstractConfigListEntry)entryBuilder.startStrField((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.llm_proxy_address"), (String)AIConfig.LLM_PROXY_ADDRESS.get()).setDefaultValue("").setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.llm_proxy_address.tooltip")}).setSaveConsumer(arg_0 -> AIConfig.LLM_PROXY_ADDRESS.set(arg_0)).build());
        builder.add((AbstractConfigListEntry)entryBuilder.startIntField((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.maid_history_compress_token_limit"), ((Integer)AIConfig.MAID_HISTORY_COMPRESS_TOKEN_LIMIT.get()).intValue()).setDefaultValue(48).setMin(8).setMax(1024).setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.maid_history_compress_token_limit.tooltip")}).setSaveConsumer(arg_0 -> ((ForgeConfigSpec.IntValue)AIConfig.MAID_HISTORY_COMPRESS_TOKEN_LIMIT).set(arg_0)).build());
        builder.add((AbstractConfigListEntry)entryBuilder.startIntField((Component)Component.translatable((String)"config.touhou_little_maid.global_ai.max_tokens_per_player"), ((Integer)AIConfig.MAX_TOKENS_PER_PLAYER.get()).intValue()).setDefaultValue(Integer.MAX_VALUE).setTooltip(new Component[]{Component.translatable((String)"config.touhou_little_maid.global_ai.max_tokens_per_player.tooltip")}).setSaveConsumer(arg_0 -> ((ForgeConfigSpec.IntValue)AIConfig.MAX_TOKENS_PER_PLAYER).set(arg_0)).build());
        aiChat.addEntry((AbstractConfigListEntry)builder.build());
    }

    private static DropdownBoxEntry.SelectionCellCreator<String> cell(SortedMap<String, LanguageInfo> languages) {
        LanguageInfo defaultLanguage = (LanguageInfo)languages.get("en_us");
        return new DropdownBoxEntry.DefaultSelectionCellCreator(i -> languages.getOrDefault(i, defaultLanguage).toComponent());
    }
}

