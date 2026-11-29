/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  dev.latvian.mods.kubejs.typings.Info
 *  dev.latvian.mods.rhino.util.HideFromJS
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.register.builder;

import com.github.tartaricacid.touhoulittlemaid.client.overlay.MaidTipsOverlay;
import com.google.common.collect.Lists;
import dev.latvian.mods.kubejs.typings.Info;
import dev.latvian.mods.rhino.util.HideFromJS;
import java.util.List;
import java.util.function.Consumer;

public class MaidTipsBuilder {
    private final List<Consumer<MaidTipsOverlay>> tips = Lists.newArrayList();

    @Info(value="Register text prompts, which will be displayed when the player points at a maid with the corresponding item in hand. <br>\n\u6ce8\u518c\u63d0\u793a\u6587\u672c\uff0c\u5f53\u73a9\u5bb6\u624b\u6301\u5bf9\u5e94\u7269\u54c1\u6307\u5411\u5973\u4ec6\u65f6\u4f1a\u663e\u793a\u5bf9\u5e94\u7684\u63d0\u793a\u6587\u672c\n")
    public MaidTipsBuilder tips(Consumer<MaidTipsOverlay> consumer) {
        this.tips.add(consumer);
        return this;
    }

    @HideFromJS
    public void register(MaidTipsOverlay overlay) {
        this.tips.forEach(consumer -> consumer.accept(overlay));
        this.tips.clear();
    }
}

