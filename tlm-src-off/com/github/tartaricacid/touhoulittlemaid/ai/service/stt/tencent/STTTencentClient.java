/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.net.MediaType
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.stt.tencent;

import com.github.tartaricacid.touhoulittlemaid.ai.service.Client;
import com.github.tartaricacid.touhoulittlemaid.ai.service.ResponseCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTClient;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.STTConfig;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.tencent.RequestMessage;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.tencent.ResponseMessage;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.tencent.STTTencentSite;
import com.github.tartaricacid.touhoulittlemaid.ai.service.stt.tencent.TencentSign;
import com.github.tartaricacid.touhoulittlemaid.client.sound.record.MicrophoneManager;
import com.google.common.net.MediaType;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.Mixer;

public class STTTencentClient
implements STTClient {
    private static final AudioFormat FORMAT = new AudioFormat(16000.0f, 16, 1, true, false);
    private static final Duration MAX_TIMEOUT = Duration.ofSeconds(15L);
    private static final String ACTION_KEY = "X-TC-Action";
    private static final String ACTION_VALUE = "SentenceRecognition";
    private static final String VERSION_KEY = "X-TC-Version";
    private static final String VERSION_VALUE = "2019-06-14";
    private static final String TIMESTAMP_KEY = "X-TC-Timestamp";
    private final HttpClient httpClient;
    private final STTTencentSite site;

    public STTTencentClient(HttpClient httpClient, STTTencentSite site) {
        this.httpClient = httpClient;
        this.site = site;
    }

    @Override
    public void startRecord(STTConfig config, ResponseCallback<String> callback) {
        Mixer.Info info = MicrophoneManager.getMicrophoneInfo(FORMAT);
        if (info == null) {
            callback.onFailure(null, new Throwable("No suitable microphone found"), 5);
            return;
        }
        URI uri = URI.create(this.site.url());
        MicrophoneManager.startRecord(info.getName(), FORMAT, data -> {
            long timestamp = System.currentTimeMillis() / 1000L;
            String requestMsg = Client.GSON.toJson((Object)RequestMessage.createWav(this.site, data));
            String authorization = TencentSign.authorization(this.site, timestamp, requestMsg);
            HttpRequest request = HttpRequest.newBuilder().uri(uri).header("Content-Type", MediaType.JSON_UTF_8.toString()).header(ACTION_KEY, ACTION_VALUE).header(VERSION_KEY, VERSION_VALUE).header(TIMESTAMP_KEY, String.valueOf(timestamp)).header("Authorization", authorization).POST(HttpRequest.BodyPublishers.ofString(requestMsg)).timeout(MAX_TIMEOUT).build();
            this.httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString()).whenComplete((response, throwable) -> this.handle(callback, (HttpResponse<String>)response, (Throwable)throwable, request));
        });
    }

    private void handle(ResponseCallback<String> callback, HttpResponse<String> response, Throwable throwable, HttpRequest request) {
        this.handleResponse(callback, response, throwable, request, message -> {
            ResponseMessage.Response msg = message.response();
            ResponseMessage.Error error = msg.error();
            if (error == null) {
                callback.onSuccess(msg.result());
            } else {
                Throwable errMsg = new Throwable("Error Code: %s, Error Message: %s".formatted(error.code(), error.message()));
                callback.onFailure(request, errMsg, 1);
            }
        }, (Type)((Object)ResponseMessage.class));
    }

    @Override
    public void stopRecord(STTConfig config, ResponseCallback<String> callback) {
        MicrophoneManager.stopRecord();
    }
}

