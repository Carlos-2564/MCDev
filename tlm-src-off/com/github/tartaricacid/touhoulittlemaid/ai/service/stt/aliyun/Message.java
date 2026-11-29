/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.stt.aliyun;

import com.google.gson.annotations.SerializedName;

public class Message {
    @SerializedName(value="task_id")
    private String taskId;
    @SerializedName(value="result")
    private String result;
    @SerializedName(value="status")
    private int status;
    @SerializedName(value="message")
    private String message;

    public String getTaskId() {
        return this.taskId;
    }

    public String getResult() {
        return this.result;
    }

    public int getStatus() {
        return this.status;
    }

    public String getMessage() {
        return this.message;
    }
}

