/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.stt.tencent;

import com.google.gson.annotations.SerializedName;

public record ResponseMessage(@SerializedName(value="Response") Response response) {

    public record Response(@SerializedName(value="Result") String result, @SerializedName(value="Error") Error error) {
    }

    public record Error(@SerializedName(value="Code") String code, @SerializedName(value="Message") String message) {
    }
}

