/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dev.latvian.mods.kubejs.typings.Info
 */
package com.github.tartaricacid.touhoulittlemaid.compat.kubejs.register;

import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.register.builder.MaidBaubleBuilder;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.register.builder.MaidTaskBuilder;
import com.github.tartaricacid.touhoulittlemaid.compat.kubejs.register.builder.MaidTipsBuilder;
import dev.latvian.mods.kubejs.typings.Info;

public class MaidRegisterJS {
    @Info(value="Register text prompts, which will be displayed when the player points at a maid with the corresponding item in hand. <br>\n\u6ce8\u518c\u63d0\u793a\u6587\u672c\uff0c\u5f53\u73a9\u5bb6\u624b\u6301\u5bf9\u5e94\u7269\u54c1\u6307\u5411\u5973\u4ec6\u65f6\u4f1a\u663e\u793a\u5bf9\u5e94\u7684\u63d0\u793a\u6587\u672c\n")
    public static final MaidTipsBuilder TIPS = new MaidTipsBuilder();
    @Info(value="Register baubles, which can be equipped by maids. <br>\n\u6ce8\u518c\u5973\u4ec6\u9970\u54c1\uff0c\u5973\u4ec6\u53ef\u4ee5\u88c5\u5907\u7684\u9970\u54c1\n")
    public static final MaidBaubleBuilder BAUBLE = new MaidBaubleBuilder();
    @Info(value="Register maid's work tasks <br>\n\u6ce8\u518c\u5973\u4ec6\u5de5\u4f5c\u4efb\u52a1\n")
    public static final MaidTaskBuilder TASK = new MaidTaskBuilder();
}

