/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.gui.components.Button
 *  net.minecraft.client.gui.components.Button$OnPress
 *  net.minecraft.network.chat.Component
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button;

import com.github.tartaricacid.touhoulittlemaid.client.download.pojo.DownloadInfo;
import com.github.tartaricacid.touhoulittlemaid.client.download.pojo.DownloadStatus;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class GuiDownloadButton
extends Button {
    private final DownloadInfo info;

    public GuiDownloadButton(int pX, int pY, int pWidth, int pHeight, DownloadInfo info, Button.OnPress pOnPress) {
        super(pX, pY, pWidth, pHeight, (Component)Component.empty(), pOnPress, Button.DEFAULT_NARRATION);
        this.info = info;
        if (!DownloadStatus.canDownload(info.getStatus())) {
            this.active = false;
        }
    }

    public Component getMessage() {
        if (this.info == null) {
            return Component.translatable((String)"selectWorld.futureworld.error.title");
        }
        return switch (this.info.getStatus()) {
            case DownloadStatus.DOWNLOADED -> Component.translatable((String)"gui.touhou_little_maid.resources_download.downloaded");
            case DownloadStatus.DOWNLOADING -> Component.translatable((String)"gui.touhou_little_maid.resources_download.downloading");
            case DownloadStatus.NEED_UPDATE -> Component.translatable((String)"gui.touhou_little_maid.resources_download.need_update");
            default -> Component.translatable((String)"gui.touhou_little_maid.resources_download.not_download");
        };
    }
}

