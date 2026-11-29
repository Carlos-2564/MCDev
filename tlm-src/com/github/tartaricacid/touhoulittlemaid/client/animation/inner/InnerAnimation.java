/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  net.minecraft.resources.ResourceLocation
 */
package com.github.tartaricacid.touhoulittlemaid.client.animation.inner;

import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.ChairBaseAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.EntityBaseAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.FestivalAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.IAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.MaidArmorAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.MaidBaseAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.MaidExtraAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.MaidTaskAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.PlayerMaidAnimation;
import com.github.tartaricacid.touhoulittlemaid.client.animation.inner.SpecialAnimation;
import com.google.common.collect.Maps;
import java.util.HashMap;
import net.minecraft.resources.ResourceLocation;

public final class InnerAnimation {
    static final HashMap<ResourceLocation, IAnimation<?>> INNER_ANIMATION = Maps.newHashMap();

    public static boolean containsKey(ResourceLocation resourceLocation) {
        return INNER_ANIMATION.containsKey(resourceLocation);
    }

    public static IAnimation<?> get(ResourceLocation resourceLocation) {
        return INNER_ANIMATION.get(resourceLocation);
    }

    public static void init() {
        INNER_ANIMATION.clear();
        MaidBaseAnimation.init();
        MaidExtraAnimation.init();
        MaidArmorAnimation.init();
        MaidTaskAnimation.init();
        ChairBaseAnimation.init();
        EntityBaseAnimation.init();
        PlayerMaidAnimation.init();
        SpecialAnimation.init();
        FestivalAnimation.init();
    }
}

