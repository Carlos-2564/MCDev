/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service;

import java.net.http.HttpRequest;
import javax.annotation.Nullable;

public interface ResponseCallback<T> {
    public void onFailure(@Nullable HttpRequest var1, Throwable var2, int var3);

    public void onSuccess(T var1);
}

