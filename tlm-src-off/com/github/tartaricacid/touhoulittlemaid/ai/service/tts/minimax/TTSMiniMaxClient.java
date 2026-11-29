/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.net.MediaType
 *  org.jetbrains.annotations.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.minimax;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.TTSCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSConfig;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.minimax.TTSMiniMaxSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.minimax.request.TTSMiniMaxRequest;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.minimax.response.AudioResponse;
import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.common.net.MediaType;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HexFormat;
import org.jetbrains.annotations.Nullable;

public class TTSMiniMaxClient
implements TTSClient {
    private static final Duration MAX_TIMEOUT = Duration.ofSeconds(20L);
    private final HttpClient httpClient;
    private final TTSMiniMaxSite site;

    public TTSMiniMaxClient(HttpClient httpClient, TTSMiniMaxSite site) {
        this.httpClient = httpClient;
        this.site = site;
    }

    @Override
    public void play(String message, TTSConfig config, TTSCallback callback) {
        URI url = URI.create(this.site.url());
        String apiKey = this.site.secretKey();
        String voiceId = config.model();
        String siteModel = this.site.siteModel();
        TTSMiniMaxRequest request = TTSMiniMaxRequest.create().setSiteModel(siteModel).setVoiceId(voiceId).setText(message);
        HttpRequest.Builder builder = HttpRequest.newBuilder().header("Content-Type", MediaType.JSON_UTF_8.toString()).header("Authorization", "Bearer " + apiKey).POST(HttpRequest.BodyPublishers.ofString(GSON.toJson((Object)request))).timeout(MAX_TIMEOUT).uri(url);
        this.site.headers().forEach(builder::header);
        HttpRequest httpRequest = builder.build();
        this.httpClient.sendAsync(httpRequest, HttpResponse.BodyHandlers.ofByteArray()).whenComplete((response, throwable) -> this.handleResponse(callback, (HttpResponse<byte[]>)response, (Throwable)throwable, httpRequest));
    }

    @Override
    public void handleResponse(TTSCallback callback, HttpResponse<byte[]> response, @Nullable Throwable throwable, HttpRequest request) {
        block7: {
            EntityMaid maid = callback.getMaid();
            if (this.shouldStopChat(maid)) {
                return;
            }
            if (throwable != null) {
                callback.onFailure(request, throwable, 0);
                return;
            }
            if (this.isSuccessful(response)) {
                try {
                    AudioResponse audioResponse = (AudioResponse)GSON.fromJson(new String(response.body(), StandardCharsets.UTF_8), AudioResponse.class);
                    AudioResponse.BaseResponse baseResponse = audioResponse.response();
                    int code = baseResponse.statusCode();
                    if (code == 0) {
                        callback.onSuccess(HexFormat.of().parseHex(audioResponse.data().audio()));
                        break block7;
                    }
                    String message = "API Error Code: %d, Message: %s".formatted(code, baseResponse.statusMsg());
                    callback.onFailure(request, new Throwable(message), 1);
                }
                catch (Exception e) {
                    callback.onFailure(request, e, 1);
                }
            } else {
                String message = "HTTP Error Code: %d, Response %s".formatted(response.statusCode(), response);
                callback.onFailure(request, new Throwable(message), 1);
            }
        }
    }
}

