/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.ChatFormatting
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 *  net.minecraft.server.MinecraftServer
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  org.apache.commons.lang3.StringUtils
 */
package com.github.tartaricacid.touhoulittlemaid.ai.manager.entity;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.LLMCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.MaidAIChatManager;
import com.github.tartaricacid.touhoulittlemaid.ai.manager.response.ResponseChat;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.LLMMessage;
import com.github.tartaricacid.touhoulittlemaid.ai.service.llm.openai.response.Message;
import com.github.tartaricacid.touhoulittlemaid.entity.chatbubble.IChatBubbleData;
import com.github.tartaricacid.touhoulittlemaid.entity.chatbubble.implement.TextChatBubbleData;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.apache.commons.lang3.StringUtils;

public class AutoGenSettingCallback
extends LLMCallback {
    public AutoGenSettingCallback(MaidAIChatManager chatManager, List<LLMMessage> messages) {
        super(chatManager, messages, true);
        this.needAddTools = false;
        MutableComponent component = Component.translatable((String)"ai.touhou_little_maid.chat.llm.role_no_setting_and_gen_setting");
        TextChatBubbleData bubbleData = TextChatBubbleData.create(600, (Component)component, IChatBubbleData.TYPE_2, 0);
        this.waitingChatBubbleId = this.getMaid().getChatBubbleManager().addChatBubble(bubbleData);
    }

    @Override
    public void onSuccess(ResponseChat responseChat) {
        Level level;
        LivingEntity owner;
        String result = responseChat.getChatText();
        if (StringUtils.isBlank((CharSequence)result)) {
            this.onFailure(null, new Throwable("Error in Response Chat: %s".formatted(responseChat)), 4);
            return;
        }
        this.chatManager.customSetting = result.replaceAll("\n+", "\n\n");
        if (this.chatManager.customSetting.length() > 4000) {
            this.chatManager.customSetting = this.chatManager.customSetting.substring(0, 4000);
        }
        if ((owner = this.maid.getOwner()) instanceof Player) {
            Player player = (Player)owner;
            player.sendSystemMessage((Component)Component.translatable((String)"ai.touhou_little_maid.chat.llm.auto_gen_setting").withStyle(ChatFormatting.GRAY));
        }
        if ((level = this.maid.level) instanceof ServerLevel) {
            ServerLevel serverLevel = (ServerLevel)level;
            MinecraftServer server = serverLevel.getServer();
            server.submit(() -> {
                this.maid.getChatBubbleManager().removeChatBubble(this.waitingChatBubbleId);
                this.maid.getChatBubbleManager().addTextChatBubble("ai.touhou_little_maid.chat.llm.auto_gen_setting");
            });
        }
    }

    @Override
    public void onFunctionCall(Message choice, LLMClient client) {
    }
}

