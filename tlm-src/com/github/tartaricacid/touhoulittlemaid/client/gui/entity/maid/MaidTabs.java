/*
 * Decompiled with CFR 0.152.
 */
package com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid;

import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.AbstractMaidContainerGui;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.backpack.IBackpackContainerScreen;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.config.MaidConfigContainerGui;
import com.github.tartaricacid.touhoulittlemaid.client.gui.entity.maid.task.MaidTaskConfigGui;
import com.github.tartaricacid.touhoulittlemaid.client.gui.widget.button.MaidTabButton;
import com.github.tartaricacid.touhoulittlemaid.inventory.container.AbstractMaidContainer;
import com.github.tartaricacid.touhoulittlemaid.network.NetworkHandler;
import com.github.tartaricacid.touhoulittlemaid.network.message.ToggleTabMessage;

public class MaidTabs<T extends AbstractMaidContainer> {
    private final int entityId;
    private final int leftPos;
    private final int topPos;

    public MaidTabs(int entityId, int leftPos, int topPos) {
        this.entityId = entityId;
        this.leftPos = leftPos;
        this.topPos = topPos;
    }

    public MaidTabButton[] getTabs(AbstractMaidContainerGui<T> screen) {
        MaidTabButton main = new MaidTabButton(this.leftPos + 94, this.topPos + 5, 107, "main", b -> NetworkHandler.CHANNEL.sendToServer((Object)new ToggleTabMessage(this.entityId, 0)));
        if (screen instanceof IBackpackContainerScreen) {
            main.f_93623_ = false;
        }
        MaidTabButton taskConfig = new MaidTabButton(this.leftPos + 119, this.topPos + 5, 132, "task_config", b -> NetworkHandler.CHANNEL.sendToServer((Object)new ToggleTabMessage(this.entityId, 1)));
        if (screen instanceof MaidTaskConfigGui) {
            taskConfig.f_93623_ = false;
        }
        MaidTabButton maidConfig = new MaidTabButton(this.leftPos + 144, this.topPos + 5, 157, "maid_config", b -> NetworkHandler.CHANNEL.sendToServer((Object)new ToggleTabMessage(this.entityId, 2)));
        if (screen instanceof MaidConfigContainerGui) {
            maidConfig.f_93623_ = false;
        }
        return new MaidTabButton[]{main, taskConfig, maidConfig};
    }
}

