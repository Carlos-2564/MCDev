/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.network.FriendlyByteBuf
 *  net.minecraftforge.api.distmarker.Dist
 *  org.apache.commons.lang3.tuple.Pair
 */
package com.github.tartaricacid.touhoulittlemaid.ai.service.tts;

import com.github.tartaricacid.touhoulittlemaid.ai.manager.entity.TTSCallback;
import com.github.tartaricacid.touhoulittlemaid.ai.service.SystemServices;
import com.github.tartaricacid.touhoulittlemaid.ai.service.tts.TTSConfig;
import javax.annotation.Nullable;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import org.apache.commons.lang3.tuple.Pair;

public interface TTSSystemServices
extends SystemServices {
    public void play(String var1, TTSConfig var2, @Nullable TTSCallback var3);

    default public boolean isClient() {
        return Dist.CLIENT.isClient();
    }

    default public void writeToNetwork(String message, TTSConfig config, FriendlyByteBuf buffer) {
        buffer.m_130070_(message);
        buffer.m_130070_(config.model());
        buffer.m_130070_(config.language());
    }

    default public Pair<String, TTSConfig> readFromNetwork(FriendlyByteBuf buffer) {
        String message = buffer.m_130277_();
        String model = buffer.m_130277_();
        String language = buffer.m_130277_();
        return Pair.of((Object)message, (Object)new TTSConfig(model, language));
    }
}

