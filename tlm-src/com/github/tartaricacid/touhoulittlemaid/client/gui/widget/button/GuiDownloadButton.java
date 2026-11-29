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
        super(pX, pY, pWidth, pHeight, (Component)Component.m_237119_(), pOnPress, Button.f_252438_);
        this.info = info;
        if (!DownloadStatus.canDownload(info.getStatus())) {
            this.f_93623_ = false;
        }
    }

    public Component m_6035_() {
        if (this.info == null) {
            return Component.m_237115_((String)"selectWorld.futureworld.error.title");
        }
        return switch (this.info.getStatus()) {
            case DownloadStatus.DOWNLOADED -> Component.m_237115_((String)"gui.touhou_little_maid.resources_download.downloaded");
            case DownloadStatus.DOWNLOADING -> Component.m_237115_((String)"gui.touhou_little_maid.resources_download.downloading");
            case DownloadStatus.NEED_UPDATE -> Component.m_237115_((String)"gui.touhou_little_maid.resources_download.need_update");
            default -> Component.m_237115_((String)"gui.touhou_little_maid.resources_download.not_download");
        };
    }
}

