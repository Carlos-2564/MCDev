/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.TTSCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.service.Client;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSConfig;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import javax.annotation.Nullable;

public interface TTSClient
extends Client {
    public void play(String var1, TTSConfig var2, TTSCallback var3);

    default public void handleResponse(TTSCallback callback, HttpResponse<byte[]> response, @Nullable Throwable throwable, HttpRequest request) {
        EntityMaid maid = callback.getMaid();
        if (this.shouldStopChat(maid)) {
            return;
        }
        if (throwable != null) {
            callback.onFailure(request, throwable, 0);
            return;
        }
        if (this.isSuccessful(response)) {
            callback.onSuccess(response.body());
        } else {
            String errorMsg = new String(response.body(), StandardCharsets.UTF_8);
            String message = "HTTP Error Code: %d, Response %s".formatted(response.statusCode(), errorMsg);
            callback.onFailure(request, new Throwable(message), 1);
        }
    }
}

