/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.client.download.pojo;

public enum DownloadStatus {
    NOT_DOWNLOAD,
    DOWNLOADED,
    DOWNLOADING,
    NEED_UPDATE;


    public static boolean canDownload(DownloadStatus status) {
        return status == NOT_DOWNLOAD || status == NEED_UPDATE;
    }
}

