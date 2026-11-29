/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  javax.annotation.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service;

import com.github.tartaricacid.touhoulittlemaid.entity.passive.EntityMaid;
import com.google.gson.Gson;
import java.net.http.HttpResponse;
import javax.annotation.Nullable;

public interface Client {
    public static final Gson GSON = new Gson();

    default public boolean isSuccessful(HttpResponse<?> response) {
        int statusCode = response.statusCode();
        return 200 <= statusCode && statusCode < 300;
    }

    default public boolean shouldStopChat(@Nullable EntityMaid maid) {
        return maid == null || !maid.isAlive();
    }
}

