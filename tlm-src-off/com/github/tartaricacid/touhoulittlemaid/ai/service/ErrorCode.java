/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.network.chat.Component
 *  net.minecraft.network.chat.MutableComponent
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service;

import com.github.tartaricacid.touhoulittlemaid.ai.service.ServiceType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public final class ErrorCode {
    public static final int REQUEST_SENDING_ERROR = 0;
    public static final int REQUEST_RECEIVED_ERROR = 1;
    public static final int JSON_DECODE_ERROR = 2;
    public static final int CHAT_CHOICE_IS_EMPTY = 3;
    public static final int CHAT_TEXT_IS_EMPTY = 4;
    public static final int MICROPHONE_NOT_FOUND = 5;
    public static final int CHAT_TOKEN_LIMIT_EXCEEDED = 6;

    public static MutableComponent getErrorMessage(ServiceType serviceType, int errorCode, String message) {
        if (serviceType == ServiceType.LLM) {
            switch (errorCode) {
                case 0: {
                    return Component.translatable((String)"ai.touhou_little_maid.chat.llm.request_sending_error", (Object[])new Object[]{message});
                }
                case 1: {
                    return Component.translatable((String)"ai.touhou_little_maid.chat.llm.request_received_error", (Object[])new Object[]{message});
                }
                case 2: {
                    return Component.translatable((String)"ai.touhou_little_maid.chat.llm.json_decode_error", (Object[])new Object[]{message});
                }
                case 3: {
                    return Component.translatable((String)"ai.touhou_little_maid.chat.llm.chat_choice_is_empty", (Object[])new Object[]{message});
                }
                case 4: {
                    return Component.translatable((String)"ai.touhou_little_maid.chat.llm.chat_text_is_empty", (Object[])new Object[]{message});
                }
                case 6: {
                    return Component.translatable((String)"message.touhou_little_maid.ai_chat.max_tokens_limit");
                }
            }
        }
        if (serviceType == ServiceType.TTS) {
            switch (errorCode) {
                case 0: {
                    return Component.translatable((String)"ai.touhou_little_maid.chat.tts.request_sending_error", (Object[])new Object[]{message});
                }
                case 1: {
                    return Component.translatable((String)"ai.touhou_little_maid.chat.tts.request_received_error", (Object[])new Object[]{message});
                }
            }
        }
        if (serviceType == ServiceType.STT) {
            switch (errorCode) {
                case 0: {
                    return Component.translatable((String)"ai.touhou_little_maid.chat.stt.request_sending_error", (Object[])new Object[]{message});
                }
                case 1: {
                    return Component.translatable((String)"ai.touhou_little_maid.chat.stt.request_received_error", (Object[])new Object[]{message});
                }
                case 2: {
                    return Component.translatable((String)"ai.touhou_little_maid.chat.stt.json_decode_error", (Object[])new Object[]{message});
                }
                case 5: {
                    return Component.translatable((String)"ai.touhou_little_maid.chat.stt.no_microphone");
                }
            }
        }
        return Component.empty();
    }
}

