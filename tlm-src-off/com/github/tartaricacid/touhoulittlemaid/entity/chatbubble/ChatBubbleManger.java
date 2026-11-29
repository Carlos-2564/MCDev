/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.entity.chatbubble;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;

@Deprecated
public class ChatBubbleManger {
    @Deprecated
    public static void addInnerChatText(EntityMaid maid, String key) {
        maid.getChatBubbleManager().addTextChatBubble(key);
    }

    @Deprecated
    public static void addAiChatTextSync(EntityMaid maid, String message) {
    }

    @Deprecated
    public static void addAiChatText(EntityMaid maid, String message) {
    }
}

