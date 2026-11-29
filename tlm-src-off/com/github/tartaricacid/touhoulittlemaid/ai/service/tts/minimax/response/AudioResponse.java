/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts.minimax.response;

import com.google.gson.annotations.SerializedName;

public record AudioResponse(@SerializedName(value="data") Data data, @SerializedName(value="base_resp") BaseResponse response) {

    public record Data(@SerializedName(value="audio") String audio) {
    }

    public record BaseResponse(@SerializedName(value="status_code") int statusCode, @SerializedName(value="status_msg") String statusMsg) {
    }
}

