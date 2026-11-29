/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  net.minecraft.ChatFormatting
 *  net.minecraft.Util
 *  net.minecraft.network.chat.ClickEvent
 *  net.minecraft.network.chat.ClickEvent$Action
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.HoverEvent
 *  net.minecraft.network.chat.HoverEvent$Action
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.server.level.ServerPlayer
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.core.lookup.StrSubstitutor
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.entity;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.AutoGenSettingCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.ChatClientInfo;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.HistoryMessagesCheck;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.LLMCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.MaidAIChatData;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.TTSCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.UserPromptContexts;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.summary.HistorySummaryManager;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.setting.papi.PapiReplacer;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.DefaultLLMSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMMessage;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.LLMOpenAISite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSConfig;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSSystemServices;
import com.github.tartaricacid.touhoulittlemaid.capability.ChatTokensCapabilityProvider;
import com.github.tartaricacid.touhoulittlemaid.config.subconfig.AIConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.chatbubble.ChatBubbleManager;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ai.TTSSystemAudioToClientMessage;
import com.github.tartaricacid.touhoulittlemaid.util.CappedQueue;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.network.chat.ClickEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.HoverEvent;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.core.lookup.StrSubstitutor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MaidAIChatManager
extends MaidAIChatData {
    private static final String DEEPSEEK_PLATFORM_URL = "https://platform.deepseek.com/";
    private final HistorySummaryManager historySummaryManager = new HistorySummaryManager(this);

    public MaidAIChatManager(EntityMaid maid) {
        super(maid);
    }

    public void chat(String message, ChatClientInfo clientInfo, ServerPlayer sender) {
        if (!((Boolean)AIConfig.LLM_ENABLED.get()).booleanValue()) {
            sender.sendSystemMessage((Component)Component.translatable((String)"ai.touhou_little_maid.chat.disable").withStyle(ChatFormatting.RED));
            return;
        }
        sender.getCapability(ChatTokensCapabilityProvider.CHAT_TOKENS_CAP).ifPresent(chatTokens -> {
            if (chatTokens.getCount() >= (Integer)AIConfig.MAX_TOKENS_PER_PLAYER.get()) {
                sender.sendSystemMessage((Component)Component.translatable((String)"message.touhou_little_maid.ai_chat.max_tokens_limit").withStyle(ChatFormatting.RED));
                return;
            }
            @Nullable LLMSite site = this.getLLMSite();
            if (site == null || !site.enabled()) {
                sender.sendSystemMessage((Component)Component.translatable((String)"ai.touhou_little_maid.chat.llm.empty").withStyle(ChatFormatting.RED));
                return;
            }
            if (this.isDeepSeekSecretKeyMissing(site)) {
                this.sendDeepSeekTip((Player)sender);
                return;
            }
            if (this.historySummaryManager.tryCompressBeforeChat(() -> this.tryToChat(message, clientInfo, site))) {
                return;
            }
            this.tryToChat(message, clientInfo, site);
        });
    }

    private void sendDeepSeekTip(Player player) {
        MutableComponent tip = Component.translatable((String)"ai.touhou_little_maid.chat.llm.deepseek_secret_key_missing").withStyle(ChatFormatting.RED);
        MutableComponent url = Component.literal((String)DEEPSEEK_PLATFORM_URL);
        ClickEvent clickEvent = new ClickEvent(ClickEvent.Action.OPEN_URL, DEEPSEEK_PLATFORM_URL);
        HoverEvent hoverEvent = new HoverEvent(HoverEvent.Action.SHOW_TEXT, (Object)Component.translatable((String)"chat.link.open"));
        url.withStyle(style -> style.withHoverEvent(hoverEvent).withClickEvent(clickEvent).withUnderlined(Boolean.valueOf(true)).withColor(ChatFormatting.BLUE));
        player.sendSystemMessage((Component)tip);
        player.sendSystemMessage((Component)Component.translatable((String)"ai.touhou_little_maid.chat.download_url").append((Component)url));
    }

    private boolean isDeepSeekSecretKeyMissing(LLMSite site) {
        LLMOpenAISite openAISite;
        return site.id().equals(DefaultLLMSite.DEEPSEEK.id()) && site instanceof LLMOpenAISite && StringUtils.isBlank((CharSequence)(openAISite = (LLMOpenAISite)site).secretKey());
    }

    private void tryToChat(String message, ChatClientInfo clientInfo, @NotNull LLMSite site) {
        this.chatLanguage = clientInfo.language();
        LLMClient chatClient = site.client();
        List<LLMMessage> messages = this.getMessages(this, clientInfo.language());
        if (messages.isEmpty()) {
            this.onSettingIsEmpty(clientInfo, chatClient);
        } else {
            HistoryMessagesCheck.checkMessages(messages);
            this.normalChat(message, messages, chatClient);
        }
    }

    private void normalChat(String message, List<LLMMessage> messages, LLMClient chatClient) {
        String messageWithContext = UserPromptContexts.addContext(this.maid, message);
        messages.add(LLMMessage.userChat(this.maid, messageWithContext));
        this.maid.getAiChatManager().addUserHistory(message);
        LLMCallback callback = new LLMCallback(this, messages);
        chatClient.chat(callback);
    }

    private void onSettingIsEmpty(ChatClientInfo clientInfo, LLMClient chatClient) {
        ChatBubbleManager bubbleManager = this.maid.getChatBubbleManager();
        if (((Boolean)AIConfig.AUTO_GEN_SETTING_ENABLED.get()).booleanValue()) {
            List<LLMMessage> messages = this.autoGenSetting(this.maid, clientInfo);
            AutoGenSettingCallback callback = new AutoGenSettingCallback(this, messages);
            chatClient.chat(callback);
        } else {
            bubbleManager.addTextChatBubble("ai.touhou_little_maid.chat.llm.role_no_setting");
        }
    }

    public void tts(TTSSite site, String chatText, String ttsText, long waitingChatBubbleId) {
        TTSClient ttsClient = site.client();
        String ttsModel = this.getTTSModel();
        String ttsLang = "en";
        String[] split = this.getTTSLanguage().split("_");
        if (split.length >= 2) {
            ttsLang = split[0];
        }
        TTSConfig config = new TTSConfig(ttsModel, ttsLang);
        if (ttsClient instanceof TTSSystemServices) {
            TTSSystemServices services = (TTSSystemServices)((Object)ttsClient);
            this.onPlaySoundLocal(site.id(), chatText, ttsText, config, services, waitingChatBubbleId);
        } else {
            TTSCallback callback = new TTSCallback(this.maid, chatText, waitingChatBubbleId);
            ttsClient.play(ttsText, config, callback);
        }
    }

    private List<LLMMessage> getMessages(MaidAIChatManager chatManager, String language) {
        if (StringUtils.isNotBlank((CharSequence)chatManager.customSetting)) {
            EntityMaid maid = chatManager.getMaid();
            String setting = PapiReplacer.replaceSetting(chatManager.customSetting, maid, language);
            return this.buildMessage(setting, maid, chatManager.getHistory());
        }
        return chatManager.getSetting().map(s -> {
            EntityMaid maid = chatManager.getMaid();
            String setting = s.getSetting(maid, language);
            return this.buildMessage(setting, maid, chatManager.getHistory());
        }).orElse(Lists.newArrayList());
    }

    private List<LLMMessage> buildMessage(String setting, EntityMaid maid, CappedQueue<LLMMessage> history) {
        ArrayList chatList = Lists.newArrayList();
        chatList.add(LLMMessage.systemChat(maid, setting));
        this.historySummaryManager.appendSummaryMessage(chatList);
        history.getDeque().descendingIterator().forEachRemaining(chatList::add);
        return chatList;
    }

    private List<LLMMessage> autoGenSetting(EntityMaid maid, ChatClientInfo clientInfo) {
        Map valueMap = (Map)Util.make((Object)Maps.newHashMap(), map -> {
            map.put("model_name", clientInfo.name());
            map.put("chat_language", clientInfo.language());
        });
        Object setting = new StrSubstitutor(valueMap).replace("Generate a character profile for a Minecraft maid companion based on the given name. Include:\n- Character setting and role\n- Personality traits\n- Language style and speech patterns\n- Background story\n- Appearance features\n\n## Notes\n- The profile must fit the Minecraft game world.\n- If the name comes from a game, anime, or manga character, follow the original source material as closely as possible.\n\n## Output Format\n- About 300 words\n- Divide into paragraphs separated by blank lines\n- Write in ${chat_language}\n\nCharacter: ${model_name}\n");
        if (!clientInfo.description().isEmpty()) {
            String join = StringUtils.join(clientInfo.description(), (String)"\n");
            valueMap.put("model_desc", join);
            String desc = new StrSubstitutor(valueMap).replace("Character Description Section: ${model_desc}\n");
            setting = (String)setting + desc;
        }
        return Lists.newArrayList((Object[])new LLMMessage[]{LLMMessage.userChat(maid, (String)setting)});
    }

    private void onPlaySoundLocal(String name, String chatText, String ttsText, TTSConfig config, TTSSystemServices services, long waitingChatBubbleId) {
        Level level = this.maid.level;
        if (!(level instanceof ServerLevel)) {
            return;
        }
        ServerLevel serverLevel = (ServerLevel)level;
        MinecraftServer server = serverLevel.getServer();
        server.submit(() -> {
            LivingEntity patt10210$temp = this.maid.getOwner();
            if (patt10210$temp instanceof ServerPlayer) {
                ServerPlayer player = (ServerPlayer)patt10210$temp;
                TTSSystemAudioToClientMessage message = new TTSSystemAudioToClientMessage(name, ttsText, config, services);
                NetworkHandler.sendToClientPlayer(message, (Player)player);
            }
            this.maid.getChatBubbleManager().addLLMChatText(chatText, waitingChatBubbleId);
        });
    }

    public HistorySummaryManager getHistorySummaryManager() {
        return this.historySummaryManager;
    }
}

